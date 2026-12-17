package org.dromara.study.service.client.impl;

import org.dromara.study.client.StudyRoomPackageClient;
import org.dromara.study.model.dto.client.StudyRoomBuyOrderClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyPackageConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyPackageListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyPayOrderClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageDetailClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageLabelClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageListClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageOptClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserOrderListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserPackageListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomWxPayParamClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomWxPayQueryClientRespDTO;
import org.dromara.study.service.client.StudyRoomPackageClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudyRoomPackageClientServiceImpl implements StudyRoomPackageClientService {

    private final StudyRoomPackageClient packageClient;

    @Override
    public StudyRoomBuyPackageListClientRespDTO buyPackageList() {
        return packageClient.buyPackageList().getData();
    }

    @Override
    public StudyRoomBuyV2PackageListClientRespDTO buyV2PackageList(StudyRoomBuyV2PackageListClientReqDTO form) {
        return packageClient.buyV2PackageList(form).getData();
    }

    @Override
    public StudyRoomBuyV2PackageOptClientRespDTO buyV2PackageOptList(Double currentLng, Double currentLat) {
        return packageClient.buyV2PackageOptList(currentLng, currentLat).getData();
    }

    @Override
    public StudyRoomBuyV2PackageLabelClientRespDTO buyV2PackageLabelList(Long venueId) {
        return packageClient.buyV2PackageLabelList(venueId).getData();
    }

    @Override
    public StudyRoomBuyV2PackageDetailClientRespDTO buyV2PackageDetail(Long packageId) {
        return packageClient.buyV2PackageDetail(packageId).getData();
    }

    @Override
    public StudyRoomBuyOrderClientRespDTO buyPackageConfirm(StudyRoomBuyPackageConfirmClientReqDTO form) {
        return packageClient.buyPackageConfirm(form).getData();
    }

    @Override
    public StudyRoomBuyOrderClientRespDTO buyV2PackageConfirm(StudyRoomBuyV2PackageConfirmClientReqDTO form) {
        return packageClient.buyV2PackageConfirm(form).getData();
    }

    @Override
    public StudyRoomWxPayParamClientRespDTO buyPackagePayOrder(StudyRoomBuyPayOrderClientReqDTO form) {
        return packageClient.buyPackagePayOrder(form).getData();
    }

    @Override
    public StudyRoomUserOrderListClientRespDTO userOrderList() {
        return packageClient.userOrderList().getData();
    }

    @Override
    public StudyRoomUserPackageListClientRespDTO userPackageList() {
        return packageClient.userPackageList().getData();
    }

    @Override
    public StudyRoomWxPayQueryClientRespDTO wxPayQueryStatus(Long payId) {
        return packageClient.wxPayQueryStatus(payId).getData();
    }
}
