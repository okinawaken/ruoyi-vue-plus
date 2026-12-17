package org.dromara.study.service.client;

import org.dromara.study.model.dto.client.StudyRoomBuyOrderClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyPackageConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyPayOrderClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserOrderListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomWxPayParamClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomWxPayQueryClientRespDTO;

/**
 * 订单域透传服务：直接转发到套餐客户端的下单、支付与订单查询能力。
 */
public interface StudyRoomOrderClientService {

    /**
     * 确认下单（旧版）。
     */
    StudyRoomBuyOrderClientRespDTO buyPackageConfirm(StudyRoomBuyPackageConfirmClientReqDTO form);

    /**
     * 微信支付下单，返回支付参数。
     */
    StudyRoomWxPayParamClientRespDTO buyPackagePayOrder(StudyRoomBuyPayOrderClientReqDTO form);

    /**
     * 我的订单。
     */
    StudyRoomUserOrderListClientRespDTO userOrderList();

    /**
     * 微信支付状态查询。
     */
    StudyRoomWxPayQueryClientRespDTO wxPayQueryStatus(Long payId);
}
