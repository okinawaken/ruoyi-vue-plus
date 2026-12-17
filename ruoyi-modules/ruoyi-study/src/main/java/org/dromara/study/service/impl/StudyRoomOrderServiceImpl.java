package org.dromara.study.service.impl;

import org.dromara.study.model.dto.client.StudyRoomBuyOrderClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageConfirmClientReqDTO;
import org.dromara.study.service.StudyRoomOrderConfirmRecordService;
import org.dromara.study.service.StudyRoomOrderService;
import org.dromara.study.service.client.StudyRoomPackageClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 自习室订单域业务服务实现：在透传服务的基础上记录下单确认结果。
 */
@Service
@RequiredArgsConstructor
public class StudyRoomOrderServiceImpl implements StudyRoomOrderService {

    private final StudyRoomPackageClientService packageClientService;
    private final StudyRoomOrderConfirmRecordService orderConfirmRecordService;

    @Override
    public StudyRoomBuyOrderClientRespDTO buyV2PackageConfirm(Long sysUserId, StudyRoomBuyV2PackageConfirmClientReqDTO form) {
        try {
            StudyRoomBuyOrderClientRespDTO buyOrderDTO = packageClientService.buyV2PackageConfirm(form);
            orderConfirmRecordService.recordSuccess(sysUserId, form, buyOrderDTO);
            return buyOrderDTO;
        } catch (Exception e) {
            orderConfirmRecordService.recordFailure(sysUserId, form, e.getMessage());
            throw e;
        }
    }
}
