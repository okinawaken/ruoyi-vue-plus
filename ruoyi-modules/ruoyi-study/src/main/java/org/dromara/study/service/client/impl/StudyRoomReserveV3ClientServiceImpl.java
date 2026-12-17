package org.dromara.study.service.client.impl;

import org.dromara.study.client.StudyRoomReserveV3Client;
import org.dromara.study.model.dto.client.StudyRoomUserReserveListClientRespDTO;
import org.dromara.study.service.client.StudyRoomReserveV3ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 预约域（显式 token 上下文）实现：仅依赖 v3 客户端。
 */
@Service
@RequiredArgsConstructor
public class StudyRoomReserveV3ClientServiceImpl implements StudyRoomReserveV3ClientService {

    private final StudyRoomReserveV3Client reserveV3Client;

    @Override
    public StudyRoomUserReserveListClientRespDTO userReserveList(String token) {
        return reserveV3Client.userReserveList(token).getData();
    }
}
