package org.dromara.study.service.client;

import org.dromara.study.model.dto.client.StudyRoomUserLeaveCancelClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserLeaveConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserLeaveEnterClientRespDTO;

public interface StudyRoomLeaveClientService {

    /**
     * 进入请假页。
     */
    StudyRoomUserLeaveEnterClientRespDTO userLeaveEnter(Long userPackageId);

    /**
     * 确认请假。
     */
    Integer userLeaveConfirm(StudyRoomUserLeaveConfirmClientReqDTO form);

    /**
     * 取消请假。
     */
    Integer userLeaveCancel(StudyRoomUserLeaveCancelClientReqDTO form);
}
