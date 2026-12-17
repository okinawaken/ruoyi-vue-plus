package org.dromara.study.service.impl;

import org.dromara.common.core.exception.ServiceException;
import cn.hutool.core.util.StrUtil;
import org.dromara.study.constant.StudyRoomCacheConstants;
import org.dromara.study.filter.FilterResultDTO;
import org.dromara.study.filter.autosign.StudyRoomAutoSignFilterChain;
import org.dromara.study.model.context.StudyRoomAutoSignContext;
import org.dromara.study.model.dto.client.StudyRoomSignSeatListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSignSeatQueryClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserPackageClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserReserveClientRespDTO;
import org.dromara.study.service.StudyRoomAutoSignExecutorService;
import org.dromara.study.service.client.StudyRoomSignV2ClientService;
import org.dromara.common.json.utils.JsonUtils;
import com.baomidou.lock.LockInfo;
import com.baomidou.lock.LockTemplate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Slf4j
@Service
@RequiredArgsConstructor
public class StudyRoomAutoSignExecutorServiceImpl implements StudyRoomAutoSignExecutorService {

    private final StudyRoomSignV2ClientService signV2ClientService;
    private final StudyRoomAutoSignFilterChain filterChain;
    private final LockTemplate lockTemplate;

    @Override
    public void execute(Long sysUserId) {
        String lockKey = StudyRoomCacheConstants.Lock.autoSignExecute(sysUserId);
        LockInfo lockInfo = lockTemplate.lock(lockKey, -1L, 5000L);
        if (Objects.isNull(lockInfo)) {
            log.error("自动签到正在执行中，加锁失败，忽略，sysUserId={}", sysUserId);
            return;
        }

        StudyRoomAutoSignContext context = new StudyRoomAutoSignContext(sysUserId);

        try {
            FilterResultDTO<?> filterResultDTO = filterChain.doFilter(context);
            if (!filterResultDTO.isSuccess()) {
                log.info("自动签到执行被过滤，sysUserId={}，context={}，过滤原因={}", sysUserId, JsonUtils.toJsonString(context), filterResultDTO.getErrorMsg());
                return;
            }

            StudyRoomUserReserveClientRespDTO reserveRespDTO = context.getReserveClientRespDTO();
            StudyRoomUserPackageClientRespDTO userPackageRespDTO = context.getUserPackageClientRespDTO();

            StudyRoomSignSeatQueryClientReqDTO reqDTO = new StudyRoomSignSeatQueryClientReqDTO();
            reqDTO.setQrCode(StrUtil.EMPTY);
            reqDTO.setVenueId(reserveRespDTO.getVenueId());
            reqDTO.setSignInUserPackageId(userPackageRespDTO.getSignInUserPackageId());
            reqDTO.setSignAnotherFlag(0);
            StudyRoomSignSeatListClientRespDTO seatListRespDTO = signV2ClientService.studySeatList(sysUserId, reqDTO);
            if (Objects.isNull(seatListRespDTO) || !seatListRespDTO.isSignInSuccess()) { throw new ServiceException("上游未完成签到"); }
        } catch (Exception e) {
            log.error("自动签到执行失败，sysUserId={}，context={}", sysUserId, JsonUtils.toJsonString(context), e);
        } finally {
            lockTemplate.releaseLock(lockInfo);
        }
    }
}
