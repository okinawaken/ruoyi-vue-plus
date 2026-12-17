package org.dromara.study.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.json.utils.JsonUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.study.constant.StudyRoomCacheConstants;
import org.dromara.study.domain.StudyRoomVenueDO;
import org.dromara.study.mapper.StudyRoomVenueMapper;
import org.dromara.study.model.dto.StudyRoomVenueBatchReqDTO;
import org.dromara.study.model.dto.StudyRoomVenueInfoDTO;
import org.dromara.study.model.dto.StudyRoomVenueMapDTO;
import org.dromara.study.model.dto.client.StudyRoomVenueClientRespDTO;
import org.dromara.study.model.query.StudyRoomVenueQuery;
import org.dromara.study.service.StudyRoomVenueService;
import org.dromara.study.service.client.StudyRoomVenueV2ClientService;
import com.baomidou.lock.LockInfo;
import com.baomidou.lock.LockTemplate;
import jakarta.annotation.Resource;
import org.springframework.core.task.TaskExecutor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Slf4j
@Service
@RequiredArgsConstructor
public class StudyRoomVenueServiceImpl implements StudyRoomVenueService {

    @Resource(name = "applicationTaskExecutor")
    private TaskExecutor taskExecutor;
    private final StudyRoomVenueMapper venueMapper;
    private final StudyRoomVenueV2ClientService venueV2ClientService;
    private final LockTemplate lockTemplate;

    @Override
    public TableDataInfo<StudyRoomVenueInfoDTO> page(PageQuery pageQuery, StudyRoomVenueQuery query) {
        LambdaQueryWrapper<StudyRoomVenueDO> wrapper = Wrappers.<StudyRoomVenueDO>lambdaQuery()
                .eq(Objects.nonNull(query.getVenueId()), StudyRoomVenueDO::getVenueId, query.getVenueId())
                .like(StrUtil.isNotEmpty(query.getVenueName()), StudyRoomVenueDO::getVenueName, query.getVenueName())
                .like(StrUtil.isNotEmpty(query.getVenueAddress()), StudyRoomVenueDO::getVenueAddress, query.getVenueAddress())
                .orderByDesc(StudyRoomVenueDO::getVenueId);
        Page<StudyRoomVenueInfoDTO> venuePage = venueMapper.selectVoPage(pageQuery.build(), wrapper, StudyRoomVenueInfoDTO.class);
        return TableDataInfo.build(venuePage);
    }

    @Override
    public List<StudyRoomVenueMapDTO> listAll() {
        return venueMapper.selectVoList(Wrappers.<StudyRoomVenueDO>lambdaQuery(), StudyRoomVenueMapDTO.class);
    }

    @Override
    public void batch(Long sysUserId, StudyRoomVenueBatchReqDTO req) {
        String tenantId = TenantHelper.getTenantId();
        taskExecutor.execute(() -> TenantHelper.dynamic(tenantId, () -> {
            String lockKey = StudyRoomCacheConstants.Lock.VENUE_BATCH_GENERATE;
            LockInfo lockInfo = lockTemplate.lock(lockKey, -1L, 5000L);
            if (Objects.isNull(lockInfo)) {
                log.error("门店批量生成任务正在执行中，本次触发已忽略，sysUserId={}，req={}", sysUserId, JsonUtils.toJsonString(req));
                return;
            }
            try {
                for (long venueId = req.getStartVenueId(); venueId <= req.getEndVenueId(); venueId++) {
                    this.doExecute(sysUserId, venueId);
                }
            } catch (Exception e) {
                log.error("门店批量生成任务执行失败，sysUserId={}，req={}", sysUserId, JsonUtils.toJsonString(req), e);
            } finally {
                lockTemplate.releaseLock(lockInfo);
            }
        }));
    }

    @Override
    public void sync(Long sysUserId) {
        String tenantId = TenantHelper.getTenantId();
        taskExecutor.execute(() -> TenantHelper.dynamic(tenantId, () -> {
            String lockKey = StudyRoomCacheConstants.Lock.VENUE_BATCH_GENERATE;
            LockInfo lockInfo = lockTemplate.lock(lockKey, -1L, 5000L);
            if (Objects.isNull(lockInfo)) {
                log.error("门店每日同步任务正在执行中，本次触发已忽略，sysUserId={}", sysUserId);
                return;
            }
            try {
                StudyRoomVenueDO lastVenue = venueMapper.selectOne(Wrappers.<StudyRoomVenueDO>lambdaQuery()
                        .orderByDesc(StudyRoomVenueDO::getVenueId)
                        .last("LIMIT 1"));
                Long maxVenueId = Objects.isNull(lastVenue) ? null : lastVenue.getVenueId();
                long currentVenueId = Objects.isNull(maxVenueId) ? 1L : maxVenueId + 1;
                while (true) {
                    this.doExecute(sysUserId, currentVenueId);
                    StudyRoomVenueDO existVenueDO = this.findByVenueId(currentVenueId);
                    if (Objects.isNull(existVenueDO)) {
                        break;
                    }
                    currentVenueId++;
                }
            } catch (Exception e) {
                log.error("门店每日同步任务执行失败，sysUserId={}", sysUserId, e);
            } finally {
                lockTemplate.releaseLock(lockInfo);
            }
        }));
    }

    private void doExecute(Long sysUserId, Long venueId) {
        try {
            StudyRoomVenueClientRespDTO venueDTO = venueV2ClientService.reserveVenueDetail(sysUserId, venueId);
            StudyRoomVenueDO existVenueDO = this.findByVenueId(venueId);

            StudyRoomVenueDO venueDO = Objects.nonNull(existVenueDO) ? existVenueDO : new StudyRoomVenueDO();
            venueDO.setVenueId(venueId);
            venueDO.setVenueName(venueDTO.getVenueName());
            venueDO.setVenueAddress(venueDTO.getVenueAddress());
            venueDO.setVenueLat(venueDTO.getVenueLat());
            venueDO.setVenueLng(venueDTO.getVenueLng());
            if (Objects.isNull(venueDO.getId())) {
                venueMapper.insert(venueDO);
            } else {
                venueMapper.updateById(venueDO);
            }
            log.info("门店记录生成成功，sysUserId={}，venueId={}", sysUserId, venueId);
        } catch (Exception e) {
            log.error("门店记录生成失败，sysUserId={}，venueId={}", sysUserId, venueId, e);
        }
    }

    private StudyRoomVenueDO findByVenueId(Long venueId) {
        return venueMapper.selectOne(Wrappers.<StudyRoomVenueDO>lambdaQuery()
                .eq(StudyRoomVenueDO::getVenueId, venueId));
    }
}
