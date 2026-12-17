package org.dromara.study.service.client;

import org.dromara.study.model.dto.client.StudyRoomUpdateUserInfoClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserDetailClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserFeeClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserIndexClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserSignListClientRespDTO;

public interface StudyRoomUserClientService {

    /**
     * 用户概览。
     */
    StudyRoomUserIndexClientRespDTO userIndex();

    /**
     * 用户详情。
     */
    StudyRoomUserDetailClientRespDTO userDetail();

    /**
     * 欠费 / 当前签到状态。
     */
    StudyRoomUserFeeClientRespDTO userFee();

    /**
     * 修改资料。
     */
    Integer updateUserInfo(StudyRoomUpdateUserInfoClientReqDTO form);

    /**
     * 签到记录列表。
     */
    StudyRoomUserSignListClientRespDTO userSignList(Long id);

    /**
     * 更早的签到记录。
     */
    StudyRoomUserSignListClientRespDTO userSignListMore();
}
