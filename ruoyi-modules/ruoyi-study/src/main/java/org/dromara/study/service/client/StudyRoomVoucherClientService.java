package org.dromara.study.service.client;

import org.dromara.study.model.dto.client.StudyRoomConsumeResultClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomDouYinVenueSelectClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomDouYinVerifyClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomReceiptConsumeClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomVenueSelectClientRespDTO;

/**
 * 团购券核销域服务：美团、抖音。
 */
public interface StudyRoomVoucherClientService {

    /**
     * 美团团购券核销。
     */
    StudyRoomConsumeResultClientRespDTO receiptConsume(StudyRoomReceiptConsumeClientReqDTO form);

    /**
     * 抖音券核销。
     */
    StudyRoomConsumeResultClientRespDTO douYinVerify(StudyRoomDouYinVerifyClientReqDTO form);

    /**
     * 收银台门店列表（美团团购核销）。
     */
    StudyRoomVenueSelectClientRespDTO receiptVenueSelect(Double currentLng, Double currentLat);

    /**
     * 抖音门店列表。
     */
    StudyRoomDouYinVenueSelectClientRespDTO douYinVenueSelect(Double currentLng, Double currentLat);
}
