package org.dromara.study.service.client.impl;

import org.dromara.study.client.StudyRoomPackageV2Client;
import org.dromara.study.model.dto.client.StudyRoomBuyOrderClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageDetailClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageListClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageListClientRespDTO;
import org.dromara.study.service.client.StudyRoomPackageV2ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 套餐域（显式用户上下文）实现：仅依赖 v2 客户端。
 */
@Service
@RequiredArgsConstructor
public class StudyRoomPackageV2ClientServiceImpl implements StudyRoomPackageV2ClientService {

    private final StudyRoomPackageV2Client packageV2Client;

    @Override
    public StudyRoomBuyV2PackageListClientRespDTO buyV2PackageList(Long sysUserId, StudyRoomBuyV2PackageListClientReqDTO form) {
        return packageV2Client.buyV2PackageList(form, sysUserId).getData();
    }

    @Override
    public StudyRoomBuyV2PackageDetailClientRespDTO buyV2PackageDetail(Long sysUserId, Long packageId) {
        return packageV2Client.buyV2PackageDetail(packageId, sysUserId).getData();
    }

    @Override
    public StudyRoomBuyOrderClientRespDTO buyV2PackageConfirm(Long sysUserId, StudyRoomBuyV2PackageConfirmClientReqDTO form) {
        return packageV2Client.buyV2PackageConfirm(form, sysUserId).getData();
    }
}
