package org.dromara.study.service.client.impl;

import org.dromara.study.client.StudyRoomPackageV3Client;
import org.dromara.study.model.dto.client.StudyRoomUserOrderListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserPackageListClientRespDTO;
import org.dromara.study.service.client.StudyRoomPackageV3ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 套餐域（显式 token 上下文）实现：仅依赖 v3 客户端。
 */
@Service
@RequiredArgsConstructor
public class StudyRoomPackageV3ClientServiceImpl implements StudyRoomPackageV3ClientService {

    private final StudyRoomPackageV3Client packageV3Client;

    @Override
    public StudyRoomUserPackageListClientRespDTO userPackageList(String token) {
        return packageV3Client.userPackageList(token).getData();
    }

    @Override
    public StudyRoomUserOrderListClientRespDTO userOrderList(String token) {
        return packageV3Client.userOrderList(token).getData();
    }
}
