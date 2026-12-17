package org.dromara.study.service.client.impl;

import org.dromara.study.client.StudyRoomReserveV2Client;
import org.dromara.study.model.dto.client.StudyRoomReserveCheckClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveConfirmClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveDateClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSeatMapClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSeatQueryClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserReserveListClientRespDTO;
import org.dromara.study.service.client.StudyRoomReserveV2ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 预约域（显式用户上下文）实现：仅依赖 v2 客户端。
 */
@Service
@RequiredArgsConstructor
public class StudyRoomReserveV2ClientServiceImpl implements StudyRoomReserveV2ClientService {

    private final StudyRoomReserveV2Client reserveV2Client;

    @Override
    public StudyRoomReserveCheckClientRespDTO reserveCheck(Long sysUserId) {
        return reserveV2Client.reserveCheck(sysUserId).getData();
    }

    @Override
    public StudyRoomReserveDateClientRespDTO reserveDateList(Long sysUserId, Long venueId) {
        return reserveV2Client.reserveDateList(venueId, sysUserId).getData();
    }

    @Override
    public StudyRoomSeatMapClientRespDTO reserveV2SeatList(Long sysUserId, StudyRoomSeatQueryClientReqDTO form) {
        return reserveV2Client.reserveV2SeatList(form, sysUserId).getData();
    }

    @Override
    public StudyRoomReserveConfirmClientRespDTO reserveV2SeatConfirm(Long sysUserId, StudyRoomReserveConfirmClientReqDTO form) {
        return reserveV2Client.reserveV2SeatConfirm(form, sysUserId).getData();
    }

    @Override
    public StudyRoomUserReserveListClientRespDTO userReserveList(Long sysUserId) {
        return reserveV2Client.userReserveList(sysUserId).getData();
    }
}
