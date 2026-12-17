package org.dromara.study.service.client;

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

public interface StudyRoomPackageClientService {

    /**
     * 套餐列表（旧版）。
     */
    StudyRoomBuyPackageListClientRespDTO buyPackageList();

    /**
     * 套餐列表（v2）。
     */
    StudyRoomBuyV2PackageListClientRespDTO buyV2PackageList(StudyRoomBuyV2PackageListClientReqDTO form);

    /**
     * 套餐筛选项。
     */
    StudyRoomBuyV2PackageOptClientRespDTO buyV2PackageOptList(Double currentLng, Double currentLat);

    /**
     * 套餐标签 / 座位区域筛选项。
     */
    StudyRoomBuyV2PackageLabelClientRespDTO buyV2PackageLabelList(Long venueId);

    /**
     * 套餐详情（v2）。
     */
    StudyRoomBuyV2PackageDetailClientRespDTO buyV2PackageDetail(Long packageId);

    /**
     * 确认下单（旧版）。
     */
    StudyRoomBuyOrderClientRespDTO buyPackageConfirm(StudyRoomBuyPackageConfirmClientReqDTO form);

    /**
     * 确认下单（v2）。
     */
    StudyRoomBuyOrderClientRespDTO buyV2PackageConfirm(StudyRoomBuyV2PackageConfirmClientReqDTO form);

    /**
     * 微信支付下单，返回支付参数。
     */
    StudyRoomWxPayParamClientRespDTO buyPackagePayOrder(StudyRoomBuyPayOrderClientReqDTO form);

    /**
     * 我的订单。
     */
    StudyRoomUserOrderListClientRespDTO userOrderList();

    /**
     * 我的套餐。
     */
    StudyRoomUserPackageListClientRespDTO userPackageList();

    /**
     * 微信支付状态查询。
     */
    StudyRoomWxPayQueryClientRespDTO wxPayQueryStatus(Long payId);
}
