package org.dromara.study.service.client.impl;

import org.dromara.study.model.dto.client.StudyRoomBuyOrderClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyPackageConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyPayOrderClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserOrderListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomWxPayParamClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomWxPayQueryClientRespDTO;
import org.dromara.study.service.client.StudyRoomOrderClientService;
import org.dromara.study.service.client.StudyRoomPackageClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 订单域透传服务实现：仅依赖套餐透传服务。
 */
@Service
@RequiredArgsConstructor
public class StudyRoomOrderClientServiceImpl implements StudyRoomOrderClientService {

    private final StudyRoomPackageClientService packageClientService;

    @Override
    public StudyRoomBuyOrderClientRespDTO buyPackageConfirm(StudyRoomBuyPackageConfirmClientReqDTO form) {
        return packageClientService.buyPackageConfirm(form);
    }

    @Override
    public StudyRoomWxPayParamClientRespDTO buyPackagePayOrder(StudyRoomBuyPayOrderClientReqDTO form) {
        return packageClientService.buyPackagePayOrder(form);
    }

    @Override
    public StudyRoomUserOrderListClientRespDTO userOrderList() {
        return packageClientService.userOrderList();
    }

    @Override
    public StudyRoomWxPayQueryClientRespDTO wxPayQueryStatus(Long payId) {
        return packageClientService.wxPayQueryStatus(payId);
    }
}
