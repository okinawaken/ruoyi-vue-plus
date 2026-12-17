package org.dromara.study.service.client;

import org.dromara.study.model.dto.client.StudyRoomEspLightTurnClientReqDTO;

/**
 * 设备域服务：座位灯控。
 */
public interface StudyRoomDeviceClientService {

    /**
     * 座位灯控。
     */
    void espLightTurn(StudyRoomEspLightTurnClientReqDTO form);
}
