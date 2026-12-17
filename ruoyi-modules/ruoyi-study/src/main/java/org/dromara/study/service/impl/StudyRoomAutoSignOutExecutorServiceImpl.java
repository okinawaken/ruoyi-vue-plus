package org.dromara.study.service.impl;

import org.dromara.study.constant.StudyRoomCacheConstants;
import org.dromara.study.filter.FilterResultDTO;
import org.dromara.study.filter.autosignout.StudyRoomAutoSignOutFilterChain;
import org.dromara.study.model.context.StudyRoomAutoSignOutContext;
import org.dromara.study.model.dto.client.StudyRoomIndexClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSignOutClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomVenueClientRespDTO;
import org.dromara.study.service.StudyRoomAutoSignOutExecutorService;
import org.dromara.study.service.client.StudyRoomSignV2ClientService;
import org.dromara.common.json.utils.JsonUtils;
import com.baomidou.lock.LockInfo;
import com.baomidou.lock.LockTemplate;
import lombok.RequiredArgsConstructor;

import java.util.Objects;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 按过滤器链给出的会话逐条签退；单条失败不影响其余记录。
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class StudyRoomAutoSignOutExecutorServiceImpl implements StudyRoomAutoSignOutExecutorService {

    private final StudyRoomSignV2ClientService signV2ClientService;
    private final StudyRoomAutoSignOutFilterChain filterChain;
    private final LockTemplate lockTemplate;

    @Override
    public void execute(Long sysUserId) {
        String lockKey = StudyRoomCacheConstants.Lock.autoSignOutExecute(sysUserId);
        LockInfo lockInfo = lockTemplate.lock(lockKey, -1L, 5000L);
        if (Objects.isNull(lockInfo)) {
            log.error("自动签退正在执行中，加锁失败，忽略，sysUserId={}", sysUserId);
            return;
        }

        StudyRoomAutoSignOutContext context = new StudyRoomAutoSignOutContext(sysUserId);

        try {
            FilterResultDTO<?> filterResultDTO = filterChain.doFilter(context);
            if (!filterResultDTO.isSuccess()) {
                log.info("自动签退执行被过滤，sysUserId={}，context={}，过滤原因={}", sysUserId, JsonUtils.toJsonString(context), filterResultDTO.getErrorMsg());
                return;
            }

            StudyRoomVenueClientRespDTO venueClientRespDTO = context.getVenueClientRespDTO();
            StudyRoomIndexClientRespDTO indexClientRespDTO = context.getIndexClientRespDTO();

            StudyRoomSignOutClientReqDTO reqDTO = new StudyRoomSignOutClientReqDTO();
            reqDTO.setQrCode("签到专用码");
            reqDTO.setCurrentLng(venueClientRespDTO.getVenueLng());
            reqDTO.setCurrentLat(venueClientRespDTO.getVenueLat());
            reqDTO.setSettleUserPackageId(indexClientRespDTO.getSignInUserPackage().getSignInUserPackageId());
            reqDTO.setUserSignId(indexClientRespDTO.getUserSignId());
            signV2ClientService.studySignOut(sysUserId, reqDTO);
        } catch (Exception e) {
            log.error("自动签退执行失败，sysUserId={}，context={}", sysUserId, JsonUtils.toJsonString(context), e);
        } finally {
            lockTemplate.releaseLock(lockInfo);
        }
    }
}
