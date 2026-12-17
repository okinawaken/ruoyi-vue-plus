package org.dromara.study.service.client.impl;

import org.dromara.study.client.StudyRoomReserveClient;
import org.dromara.study.model.dto.client.StudyRoomAreaSelectClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveAnotherCheckClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveCheckClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveConfirmClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveConfirmV1ClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveDateClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveIndexClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSeatMapClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSeatQueryClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomSeatQueryV1ClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserReserveCancelClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserReserveCancelTipClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserReserveListClientRespDTO;
import org.dromara.study.model.query.StudyRoomReserveIndexQuery;
import org.dromara.study.service.client.StudyRoomReserveClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 预约域透传服务实现：仅依赖预约客户端。
 */
@Service
@RequiredArgsConstructor
public class StudyRoomReserveClientServiceImpl implements StudyRoomReserveClientService {

    private final StudyRoomReserveClient reserveClient;

    @Override
    public StudyRoomReserveCheckClientRespDTO reserveCheck() {
        return reserveClient.reserveCheck().getData();
    }

    @Override
    public StudyRoomReserveIndexClientRespDTO reserveIndex(StudyRoomReserveIndexQuery query) {
        return reserveClient.reserveIndex(query.getCurrentLng(), query.getCurrentLat(), query.getVenueName(), query.getChannelBili(), query.getAreaId()).getData();
    }

    @Override
    public StudyRoomAreaSelectClientRespDTO reserveAreaSelect() {
        return reserveClient.reserveAreaSelect().getData();
    }

    @Override
    public StudyRoomReserveDateClientRespDTO reserveDateList(Long venueId) {
        return reserveClient.reserveDateList(venueId).getData();
    }

    @Override
    public StudyRoomSeatMapClientRespDTO reserveV2SeatList(StudyRoomSeatQueryClientReqDTO form) {
        return reserveClient.reserveV2SeatList(form).getData();
    }

    @Override
    public StudyRoomReserveConfirmClientRespDTO reserveV2SeatConfirm(StudyRoomReserveConfirmClientReqDTO form) {
        return reserveClient.reserveV2SeatConfirm(form).getData();
    }

    @Override
    public StudyRoomSeatMapClientRespDTO reserveSeatList(StudyRoomSeatQueryV1ClientReqDTO form) {
        return reserveClient.reserveSeatList(form).getData();
    }

    @Override
    public StudyRoomReserveConfirmClientRespDTO reserveSeatConfirm(StudyRoomReserveConfirmV1ClientReqDTO form) {
        return reserveClient.reserveSeatConfirm(form).getData();
    }

    @Override
    public StudyRoomReserveAnotherCheckClientRespDTO reserveAnotherCheck(Long userReserveId) {
        return reserveClient.reserveAnotherCheck(userReserveId).getData();
    }

    @Override
    public StudyRoomUserReserveCancelTipClientRespDTO userReserveCancelTip(Long userReserveId) {
        return reserveClient.userReserveCancelTip(userReserveId).getData();
    }

    @Override
    public Integer userReserveCancel(StudyRoomUserReserveCancelClientReqDTO form) {
        return reserveClient.userReserveCancel(form).getData();
    }

    @Override
    public StudyRoomUserReserveListClientRespDTO userReserveList() {
        return reserveClient.userReserveList().getData();
    }
}
