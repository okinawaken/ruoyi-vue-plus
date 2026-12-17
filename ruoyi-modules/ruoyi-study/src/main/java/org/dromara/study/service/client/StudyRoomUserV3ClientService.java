package org.dromara.study.service.client;

import org.dromara.study.model.dto.client.StudyRoomUserDetailClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserSignListClientRespDTO;

/**
 * 用户域（显式 token 上下文）：基于 v3 客户端，token 由调用方传入，供无登录上下文的线程使用。
 */
public interface StudyRoomUserV3ClientService {

    /**
     * 用户详情（指定 token）。
     */
    StudyRoomUserDetailClientRespDTO userDetail(String token);

    /**
     * 签到记录列表（指定 token）。
     */
    StudyRoomUserSignListClientRespDTO userSignList(Long id, String token);

    /**
     * 更早的签到记录（指定 token）。
     */
    StudyRoomUserSignListClientRespDTO userSignListMore(String token);
}
