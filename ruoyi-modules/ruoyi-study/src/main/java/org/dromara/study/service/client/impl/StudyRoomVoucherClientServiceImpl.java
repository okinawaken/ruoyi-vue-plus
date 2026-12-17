package org.dromara.study.service.client.impl;

import org.dromara.study.client.StudyRoomVoucherClient;
import org.dromara.study.model.dto.client.StudyRoomConsumeResultClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomDouYinVenueSelectClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomDouYinVerifyClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomReceiptConsumeClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomVenueSelectClientRespDTO;
import org.dromara.study.service.client.StudyRoomVoucherClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 团购券核销域服务实现。
 */
@Service
@RequiredArgsConstructor
public class StudyRoomVoucherClientServiceImpl implements StudyRoomVoucherClientService {

    private final StudyRoomVoucherClient voucherClient;

    @Override
    public StudyRoomConsumeResultClientRespDTO receiptConsume(StudyRoomReceiptConsumeClientReqDTO form) {
        return voucherClient.receiptConsume(form).getData();
    }

    @Override
    public StudyRoomConsumeResultClientRespDTO douYinVerify(StudyRoomDouYinVerifyClientReqDTO form) {
        return voucherClient.douYinVerify(form).getData();
    }

    @Override
    public StudyRoomVenueSelectClientRespDTO receiptVenueSelect(Double currentLng, Double currentLat) {
        return voucherClient.receiptVenueSelect(currentLng, currentLat).getData();
    }

    @Override
    public StudyRoomDouYinVenueSelectClientRespDTO douYinVenueSelect(Double currentLng, Double currentLat) {
        return voucherClient.douYinVenueSelect(currentLng, currentLat).getData();
    }
}
