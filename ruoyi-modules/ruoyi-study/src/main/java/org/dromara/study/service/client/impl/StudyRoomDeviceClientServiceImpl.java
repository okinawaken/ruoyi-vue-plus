package org.dromara.study.service.client.impl;

import org.dromara.study.client.StudyRoomDeviceClient;
import org.dromara.study.model.dto.client.StudyRoomEspLightTurnClientReqDTO;
import org.dromara.study.service.client.StudyRoomDeviceClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 设备域服务实现。
 */
@Service
@RequiredArgsConstructor
public class StudyRoomDeviceClientServiceImpl implements StudyRoomDeviceClientService {

    private final StudyRoomDeviceClient deviceClient;

    @Override
    public void espLightTurn(StudyRoomEspLightTurnClientReqDTO form) {
        deviceClient.espLightTurn(form);
    }
}
