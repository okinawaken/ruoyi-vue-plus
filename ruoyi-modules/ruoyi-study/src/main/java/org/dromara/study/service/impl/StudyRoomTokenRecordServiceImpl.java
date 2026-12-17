package org.dromara.study.service.impl;

import org.dromara.common.core.exception.ServiceException;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.json.utils.JsonUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.study.constant.StudyRoomCacheConstants;
import org.dromara.study.domain.StudyRoomTokenRecordDO;
import org.dromara.study.mapper.StudyRoomTokenRecordMapper;
import org.dromara.study.model.dto.client.StudyRoomBindMobileClientRespDTO;
import org.dromara.study.model.dto.StudyRoomTokenRecordBatchReqDTO;
import org.dromara.study.model.dto.StudyRoomTokenRecordBindReqDTO;
import org.dromara.study.model.dto.StudyRoomTokenRecordInfoDTO;
import org.dromara.study.model.dto.client.StudyRoomUserDetailClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserOrderClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserOrderListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserPackageItemClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserPackageListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserReserveClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserReserveListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserSignClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserSignListClientRespDTO;
import org.dromara.study.model.query.StudyRoomTokenRecordQuery;
import org.dromara.study.service.StudyRoomTokenGenerateService;
import org.dromara.study.service.StudyRoomTokenRecordService;
import org.dromara.study.service.StudyRoomUserSettingService;
import org.dromara.study.service.client.StudyRoomPackageV3ClientService;
import org.dromara.study.service.client.StudyRoomReserveV3ClientService;
import org.dromara.study.service.client.StudyRoomUserV3ClientService;
import com.baomidou.lock.LockInfo;
import com.baomidou.lock.LockTemplate;
import org.dromara.common.redis.utils.RedisUtils;
import jakarta.annotation.Resource;
import org.springframework.core.task.TaskExecutor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.stream.LongStream;

@Slf4j
@Service
@RequiredArgsConstructor
public class StudyRoomTokenRecordServiceImpl implements StudyRoomTokenRecordService {

    private final StudyRoomTokenRecordMapper tokenRecordMapper;
    private final StudyRoomUserV3ClientService userV3ClientService;
    private final StudyRoomPackageV3ClientService packageV3ClientService;
    private final StudyRoomReserveV3ClientService reserveV3ClientService;
    private final StudyRoomTokenGenerateService tokenService;
    private final StudyRoomUserSettingService userSettingService;
    private final LockTemplate lockTemplate;
    @Resource(name = "applicationTaskExecutor")
    private TaskExecutor taskExecutor;

    @Override
    public TableDataInfo<StudyRoomTokenRecordInfoDTO> page(PageQuery pageQuery, StudyRoomTokenRecordQuery query) {
        LambdaQueryWrapper<StudyRoomTokenRecordDO> wrapper = Wrappers.<StudyRoomTokenRecordDO>lambdaQuery()
                .eq(Objects.nonNull(query.getStudyUserId()), StudyRoomTokenRecordDO::getStudyUserId, query.getStudyUserId())
                .like(StrUtil.isNotEmpty(query.getStudyUserName()), StudyRoomTokenRecordDO::getStudyUserName, query.getStudyUserName())
                .like(StrUtil.isNotEmpty(query.getStudyNickName()), StudyRoomTokenRecordDO::getStudyNickName, query.getStudyNickName())
                .likeRight(StrUtil.isNotEmpty(query.getStudyMobile()), StudyRoomTokenRecordDO::getStudyMobile, query.getStudyMobile())
                .orderByDesc(StudyRoomTokenRecordDO::getStudyUserId);
        Page<StudyRoomTokenRecordInfoDTO> recordPage = tokenRecordMapper.selectVoPage(pageQuery.build(), wrapper, StudyRoomTokenRecordInfoDTO.class);
        return TableDataInfo.build(recordPage);
    }

    @Override
    public StudyRoomTokenRecordInfoDTO get(Long id) {
        StudyRoomTokenRecordInfoDTO recordInfoDTO = tokenRecordMapper.selectVoById(id, StudyRoomTokenRecordInfoDTO.class);
        if (recordInfoDTO == null) {
            throw new ServiceException("Token 记录不存在");
        }
        return recordInfoDTO;
    }

    @Override
    public StudyRoomTokenRecordInfoDTO getByStudyUserId(Long studyUserId) {
        StudyRoomTokenRecordInfoDTO recordInfoDTO = tokenRecordMapper.selectVoOne(Wrappers.<StudyRoomTokenRecordDO>lambdaQuery()
                .eq(StudyRoomTokenRecordDO::getStudyUserId, studyUserId), StudyRoomTokenRecordInfoDTO.class);
        if (recordInfoDTO == null) {
            throw new ServiceException("Token 记录不存在");
        }
        return recordInfoDTO;
    }

    @Override
    public List<StudyRoomUserPackageItemClientRespDTO> listPackages(String token) {
        StudyRoomUserPackageListClientRespDTO packageListDTO = packageV3ClientService.userPackageList(token);
        return packageListDTO.getList();
    }

    @Override
    public List<StudyRoomUserSignClientRespDTO> listSigns(String token) {
        StudyRoomUserSignListClientRespDTO signListDTO = userV3ClientService.userSignList(0L, token);
        return signListDTO.getList();
    }

    @Override
    public List<StudyRoomUserOrderClientRespDTO> listOrders(String token) {
        StudyRoomUserOrderListClientRespDTO orderListDTO = packageV3ClientService.userOrderList(token);
        return CollUtil.emptyIfNull(orderListDTO.getList());
    }

    @Override
    public List<StudyRoomUserReserveClientRespDTO> listReserves(String token) {
        StudyRoomUserReserveListClientRespDTO reserveListDTO = reserveV3ClientService.userReserveList(token);
        return CollUtil.emptyIfNull(reserveListDTO.getList());
    }

    @Override
    public void batchGenerate(StudyRoomTokenRecordBatchReqDTO req) {
        String tenantId = TenantHelper.getTenantId();
        taskExecutor.execute(() -> TenantHelper.dynamic(tenantId, () -> {
            String lockKey = StudyRoomCacheConstants.Lock.TOKEN_RECORD_BATCH_GENERATE;
            LockInfo lockInfo = lockTemplate.lock(lockKey, -1L, 5000L);
            if (Objects.isNull(lockInfo)) {
                log.error("Token 批量生成任务正在执行中，本次触发已忽略，req={}", JsonUtils.toJsonString(req));
                return;
            }
            try {
                List<Long> studyUserIdList = LongStream.rangeClosed(req.getStartStudyUserId(), req.getEndStudyUserId())
                        .boxed()
                        .toList();
                CompletableFuture<?>[] futureList = ListUtil.split(studyUserIdList, 1000).stream()
                        .map(subStudyUserIdList -> CompletableFuture.runAsync(() -> TenantHelper.dynamic(tenantId, () -> subStudyUserIdList.forEach(this::doExecute)), taskExecutor))
                        .toArray(CompletableFuture[]::new);
                CompletableFuture.allOf(futureList).join();
            } catch (Exception e) {
                log.error("Token 批量生成任务执行失败，req={}", JsonUtils.toJsonString(req), e);
            } finally {
                lockTemplate.releaseLock(lockInfo);
            }
        }));
    }

    @Override
    public void syncNewUsers() {
        String tenantId = TenantHelper.getTenantId();
        taskExecutor.execute(() -> TenantHelper.dynamic(tenantId, () -> {
            String lockKey = StudyRoomCacheConstants.Lock.TOKEN_RECORD_BATCH_GENERATE;
            LockInfo lockInfo = lockTemplate.lock(lockKey, -1L, 5000L);
            if (Objects.isNull(lockInfo)) {
                log.error("Token 每日同步任务正在执行中，本次触发已忽略");
                return;
            }
            try {
                StudyRoomTokenRecordDO lastRecord = tokenRecordMapper.selectOne(Wrappers.<StudyRoomTokenRecordDO>lambdaQuery()
                        .orderByDesc(StudyRoomTokenRecordDO::getStudyUserId)
                        .last("LIMIT 1"));
                Long maxStudyUserId = Objects.isNull(lastRecord) ? null : lastRecord.getStudyUserId();
                long currentStudyUserId = Objects.isNull(maxStudyUserId) ? 1L : maxStudyUserId + 1;
                while (true) {
                    this.doExecute(currentStudyUserId);
                    StudyRoomTokenRecordDO existTokenRecordDO = this.findByStudyUserId(currentStudyUserId);
                    if (Objects.isNull(existTokenRecordDO)) {
                        break;
                    }
                    currentStudyUserId++;
                }
            } catch (Exception e) {
                log.error("Token 每日同步任务执行失败", e);
            } finally {
                lockTemplate.releaseLock(lockInfo);
            }
        }));
    }

    @Override
    public void applyBindMobileToken(Long sysUserId, Long id, StudyRoomTokenRecordBindReqDTO req) {
        StudyRoomTokenRecordDO recordDO = tokenRecordMapper.selectById(id);
        if (recordDO == null) { throw new ServiceException("Token 记录不存在"); }
        StudyRoomUserDetailClientRespDTO userDetail = userV3ClientService.userDetail(recordDO.getStudyToken());

        userSettingService.updateStudyTokenAndStudyAppid(sysUserId, recordDO.getStudyToken(), req.getAppid());

        StudyRoomBindMobileClientRespDTO respDTO = new StudyRoomBindMobileClientRespDTO();
        respDTO.setToken(recordDO.getStudyToken());
        respDTO.setTrueName(userDetail.getUserName());
        respDTO.setMobile(userDetail.getMobile());
        RedisUtils.setCacheObject(StudyRoomCacheConstants.Cache.BIND_MOBILE_SELECTED_TOKEN, respDTO);
    }

    private StudyRoomTokenRecordDO findByStudyUserId(Long studyUserId) {
        return tokenRecordMapper.selectOne(Wrappers.<StudyRoomTokenRecordDO>lambdaQuery()
                .eq(StudyRoomTokenRecordDO::getStudyUserId, studyUserId));
    }

    private void doExecute(Long studyUserId) {
        try {
            String token = tokenService.generate(studyUserId);
            StudyRoomUserDetailClientRespDTO userDetailClientRespDTO = userV3ClientService.userDetail(token);

            StudyRoomTokenRecordDO existRecordDO = this.findByStudyUserId(studyUserId);
            StudyRoomTokenRecordDO recordDO = Objects.nonNull(existRecordDO) ? existRecordDO : new StudyRoomTokenRecordDO();
            recordDO.setStudyUserId(studyUserId);
            recordDO.setStudyUserName(userDetailClientRespDTO.getUserName());
            recordDO.setStudyNickName(userDetailClientRespDTO.getNickName());
            recordDO.setStudyMobile(userDetailClientRespDTO.getMobile());
            recordDO.setStudyToken(token);
            if (Objects.isNull(recordDO.getId())) {
                tokenRecordMapper.insert(recordDO);
            } else {
                tokenRecordMapper.updateById(recordDO);
            }
            log.info("Token 生成任务执行成功，studyUserId={}", studyUserId);
        } catch (Exception e) {
            log.error("Token 生成任务执行失败，studyUserId={}", studyUserId, e);
        }
    }
}
