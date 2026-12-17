package org.dromara.study.client;

import org.dromara.study.model.dto.client.StudyRoomClientResult;
import org.dromara.study.model.dto.client.StudyRoomUserLeaveCancelClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserLeaveConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserLeaveEnterClientRespDTO;
import com.dtflys.forest.annotation.Get;
import com.dtflys.forest.annotation.JSONBody;
import com.dtflys.forest.annotation.Post;
import com.dtflys.forest.annotation.Query;

/**
 * 请假域：套餐请假
 */
public interface StudyRoomLeaveClient extends StudyRoomBaseClient {

    /**
     * 进入请假页（校验可请假套餐）
     */
    @Get(url = "/mp/user/userLeave/enterLeave")
    StudyRoomClientResult<StudyRoomUserLeaveEnterClientRespDTO> userLeaveEnter(@Query(value = "userPackageId") Long userPackageId);

    /**
     * 确认请假
     */
    @Post(url = "/mp/user/userLeave/confirmLeave")
    StudyRoomClientResult<Integer> userLeaveConfirm(@JSONBody StudyRoomUserLeaveConfirmClientReqDTO form);

    /**
     * 取消请假
     */
    @Post(url = "/mp/user/userLeave/cancelLeave")
    StudyRoomClientResult<Integer> userLeaveCancel(@JSONBody StudyRoomUserLeaveCancelClientReqDTO form);

}
