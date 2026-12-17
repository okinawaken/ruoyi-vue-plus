package org.dromara.study.service.client.impl;

import org.dromara.study.client.StudyRoomUserV3Client;
import org.dromara.study.model.dto.client.StudyRoomUserDetailClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserSignListClientRespDTO;
import org.dromara.study.service.client.StudyRoomUserV3ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 用户域（显式 token 上下文）实现：仅依赖 v3 客户端。
 */
@Service
@RequiredArgsConstructor
public class StudyRoomUserV3ClientServiceImpl implements StudyRoomUserV3ClientService {

    private final StudyRoomUserV3Client userV3Client;

    @Override
    public StudyRoomUserDetailClientRespDTO userDetail(String token) {
        return userV3Client.userDetail(token).getData();
    }

    @Override
    public StudyRoomUserSignListClientRespDTO userSignList(Long id, String token) {
        return userV3Client.userSignList(id, token).getData();
    }

    @Override
    public StudyRoomUserSignListClientRespDTO userSignListMore(String token) {
        return userV3Client.userSignListMore(token).getData();
    }
}
