package org.dromara.study.service;

import org.dromara.study.model.dto.client.StudyRoomBuyOrderClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageConfirmClientReqDTO;

/**
 * 自习室订单域业务服务：在透传客户端的基础上记录下单确认结果。
 */
public interface StudyRoomOrderService {

    /**
     * 确认下单（v2），并记录本次下单的确认结果。
     */
    StudyRoomBuyOrderClientRespDTO buyV2PackageConfirm(Long sysUserId, StudyRoomBuyV2PackageConfirmClientReqDTO form);
}
