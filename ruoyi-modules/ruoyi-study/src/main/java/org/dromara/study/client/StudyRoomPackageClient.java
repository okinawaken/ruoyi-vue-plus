package org.dromara.study.client;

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
import org.dromara.study.model.dto.client.StudyRoomClientResult;
import org.dromara.study.model.dto.client.StudyRoomUserOrderListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserPackageListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomWxPayParamClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomWxPayQueryClientRespDTO;
import com.dtflys.forest.annotation.Get;
import com.dtflys.forest.annotation.JSONBody;
import com.dtflys.forest.annotation.Post;
import com.dtflys.forest.annotation.Query;
import com.dtflys.forest.annotation.Var;

/**
 * 套餐域：套餐浏览、下单、支付、我的订单与套餐
 */
public interface StudyRoomPackageClient extends StudyRoomBaseClient {

    /**
     * 套餐列表（旧版，按区域分组）
     */
    @Get(url = "/mp/buy/package/list")
    StudyRoomClientResult<StudyRoomBuyPackageListClientRespDTO> buyPackageList();

    /**
     * 套餐列表（v2，按门店/区域/类型筛选），入参实测为 {@code {packageType, packageLabelIds, venueId, seatAreaId}}。
     */
    @Post(url = "/mp/buy/v2/package/list")
    StudyRoomClientResult<StudyRoomBuyV2PackageListClientRespDTO> buyV2PackageList(@JSONBody StudyRoomBuyV2PackageListClientReqDTO form);

    /**
     * 套餐筛选项（门店、类型、标签）
     */
    @Get(url = "/mp/buy/v2/package/optList")
    StudyRoomClientResult<StudyRoomBuyV2PackageOptClientRespDTO> buyV2PackageOptList(@Query(value = "currentLng") Double currentLng, @Query(value = "currentLat") Double currentLat);

    /**
     * 套餐标签 / 座位区域筛选项
     */
    @Get(url = "/mp/buy/v2/package/label/selectList")
    StudyRoomClientResult<StudyRoomBuyV2PackageLabelClientRespDTO> buyV2PackageLabelList(@Query(value = "venueId") Long venueId);

    /**
     * 套餐详情（v2）
     */
    @Get(url = "/mp/buy/v2/package/detail/${packageId}")
    StudyRoomClientResult<StudyRoomBuyV2PackageDetailClientRespDTO> buyV2PackageDetail(@Var(value = "packageId") Long packageId);

    /**
     * 确认下单（旧版）
     */
    @Post(url = "/mp/buy/package/confirm")
    StudyRoomClientResult<StudyRoomBuyOrderClientRespDTO> buyPackageConfirm(@JSONBody StudyRoomBuyPackageConfirmClientReqDTO form);

    /**
     * 确认下单（v2）
     */
    @Post(url = "/mp/buy/v2/package/confirm")
    StudyRoomClientResult<StudyRoomBuyOrderClientRespDTO> buyV2PackageConfirm(@JSONBody StudyRoomBuyV2PackageConfirmClientReqDTO form);

    /**
     * 微信支付下单（返回小程序 wx.requestPayment 所需参数）
     */
    @Post(url = "/mp/buy/package/payOrder")
    StudyRoomClientResult<StudyRoomWxPayParamClientRespDTO> buyPackagePayOrder(@JSONBody StudyRoomBuyPayOrderClientReqDTO form);

    /**
     * 我的订单
     */
    @Get(url = "/mp/user/userOrder/list")
    StudyRoomClientResult<StudyRoomUserOrderListClientRespDTO> userOrderList();

    /**
     * 我的套餐
     */
    @Get(url = "/mp/user/userPackage/list")
    StudyRoomClientResult<StudyRoomUserPackageListClientRespDTO> userPackageList();

    /**
     * 微信支付状态查询（按支付单ID），支付完成后轮询该接口确认是否到账，{@code status=-10} 表示查不到该支付单。
     */
    @Post(url = "/mp/wx/payment/v2/wx/query/status/{payId}")
    StudyRoomClientResult<StudyRoomWxPayQueryClientRespDTO> wxPayQueryStatus(@Var(value = "payId") Long payId);

}
