package org.dromara.study.service.client;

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

/**
 * 预约域透传服务：直接转发到预约客户端。
 */
public interface StudyRoomReserveClientService {

    /**
     * 预约资格校验。
     */
    StudyRoomReserveCheckClientRespDTO reserveCheck();

    /**
     * 预约首页。
     */
    StudyRoomReserveIndexClientRespDTO reserveIndex(StudyRoomReserveIndexQuery query);

    /**
     * 区域列表。
     */
    StudyRoomAreaSelectClientRespDTO reserveAreaSelect();

    /**
     * 可预约日期列表。
     */
    StudyRoomReserveDateClientRespDTO reserveDateList(Long venueId);

    /**
     * 座位图（v2）。
     */
    StudyRoomSeatMapClientRespDTO reserveV2SeatList(StudyRoomSeatQueryClientReqDTO form);

    /**
     * 提交预约（v2）。
     */
    StudyRoomReserveConfirmClientRespDTO reserveV2SeatConfirm(StudyRoomReserveConfirmClientReqDTO form);

    /**
     * 座位图（v1）。
     */
    StudyRoomSeatMapClientRespDTO reserveSeatList(StudyRoomSeatQueryV1ClientReqDTO form);

    /**
     * 提交预约（v1）。
     */
    StudyRoomReserveConfirmClientRespDTO reserveSeatConfirm(StudyRoomReserveConfirmV1ClientReqDTO form);

    /**
     * 是否还能再预约一个座位。
     */
    StudyRoomReserveAnotherCheckClientRespDTO reserveAnotherCheck(Long userReserveId);

    /**
     * 取消预约前的提示。
     */
    StudyRoomUserReserveCancelTipClientRespDTO userReserveCancelTip(Long userReserveId);

    /**
     * 取消预约。
     */
    Integer userReserveCancel(StudyRoomUserReserveCancelClientReqDTO form);

    /**
     * 我的预约列表，返回全部记录，由页面按状态枚举自行筛选。
     */
    StudyRoomUserReserveListClientRespDTO userReserveList();
}
