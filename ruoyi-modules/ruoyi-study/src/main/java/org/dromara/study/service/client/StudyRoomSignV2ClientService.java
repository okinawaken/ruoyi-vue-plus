package org.dromara.study.service.client;

import org.dromara.study.model.dto.client.StudyRoomIndexClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomIndexClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSignOutClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomSignOutClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSignSeatListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSignSeatQueryClientReqDTO;

/**
 * 签到域（显式用户上下文）：基于 v2 客户端，用户 ID 由调用方传入，供定时任务等无登录上下文的线程使用。
 */
public interface StudyRoomSignV2ClientService {

    /**
     * 签到首页（指定用户）。
     */
    StudyRoomIndexClientRespDTO studyIndex(Long sysUserId, StudyRoomIndexClientReqDTO form);

    /**
     * 签到选座座位图（指定用户）。
     */
    StudyRoomSignSeatListClientRespDTO studySeatList(Long sysUserId, StudyRoomSignSeatQueryClientReqDTO form);

    /**
     * 签退（指定用户）。
     */
    StudyRoomSignOutClientRespDTO studySignOut(Long sysUserId, StudyRoomSignOutClientReqDTO form);
}
