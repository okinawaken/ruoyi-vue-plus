package org.dromara.study.service.client;

import org.dromara.study.model.dto.client.StudyRoomReserveCheckClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveConfirmClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveDateClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSeatMapClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSeatQueryClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserReserveListClientRespDTO;

/**
 * 预约域（显式用户上下文）：基于 v2 客户端，用户 ID 由调用方传入，供定时任务等无登录上下文的线程使用。
 */
public interface StudyRoomReserveV2ClientService {

    /**
     * 预约资格校验（指定用户）。
     */
    StudyRoomReserveCheckClientRespDTO reserveCheck(Long sysUserId);

    /**
     * 可预约日期列表（指定用户）。
     */
    StudyRoomReserveDateClientRespDTO reserveDateList(Long sysUserId, Long venueId);

    /**
     * 座位图（v2，指定用户）。
     */
    StudyRoomSeatMapClientRespDTO reserveV2SeatList(Long sysUserId, StudyRoomSeatQueryClientReqDTO form);

    /**
     * 提交预约（v2，指定用户）。
     */
    StudyRoomReserveConfirmClientRespDTO reserveV2SeatConfirm(Long sysUserId, StudyRoomReserveConfirmClientReqDTO form);

    /**
     * 我的预约列表（指定用户）。
     */
    StudyRoomUserReserveListClientRespDTO userReserveList(Long sysUserId);
}
