package org.dromara.study.controller.client;

import org.dromara.common.web.core.BaseController;
import org.dromara.study.model.dto.client.StudyRoomBuyOrderClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyPackageConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyPayOrderClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserOrderListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomWxPayParamClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomWxPayQueryClientRespDTO;
import org.dromara.study.domain.vo.StudyRoomBuyOrderVO;
import org.dromara.study.domain.vo.StudyRoomUserOrderListVO;
import org.dromara.study.domain.vo.StudyRoomWxPayParamVO;
import org.dromara.study.domain.vo.StudyRoomWxPayQueryVO;
import org.dromara.study.service.client.StudyRoomOrderClientService;
import org.dromara.common.core.utils.MapstructUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.dromara.common.core.domain.R;

/**
 * 自习室订单域透传接口：套餐下单、微信支付、我的订单与支付状态查询
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/study/order")
public class StudyRoomOrderClientController extends BaseController {

    private final StudyRoomOrderClientService orderClientService;

    /**
     * 确认下单（旧版）
     */
    @PostMapping(value = "/confirm")
    public R<StudyRoomBuyOrderVO> buyPackageConfirm(@RequestBody StudyRoomBuyPackageConfirmClientReqDTO form) {
        StudyRoomBuyOrderClientRespDTO buyOrderDTO = orderClientService.buyPackageConfirm(form);
        StudyRoomBuyOrderVO buyOrderVO = MapstructUtils.convert(buyOrderDTO, StudyRoomBuyOrderVO.class);
        return R.ok(buyOrderVO);
    }

    /**
     * 微信支付下单（返回小程序 wx.requestPayment 所需参数）
     */
    @PostMapping(value = "/pay-order")
    public R<StudyRoomWxPayParamVO> buyPackagePayOrder(@RequestBody StudyRoomBuyPayOrderClientReqDTO form) {
        StudyRoomWxPayParamClientRespDTO wxPayParamDTO = orderClientService.buyPackagePayOrder(form);
        StudyRoomWxPayParamVO wxPayParamVO = MapstructUtils.convert(wxPayParamDTO, StudyRoomWxPayParamVO.class);
        return R.ok(wxPayParamVO);
    }

    /**
     * 我的订单
     */
    @GetMapping(value = "/user/list")
    public R<StudyRoomUserOrderListVO> userOrderList() {
        StudyRoomUserOrderListClientRespDTO orderListDTO = orderClientService.userOrderList();
        StudyRoomUserOrderListVO orderListVO = MapstructUtils.convert(orderListDTO, StudyRoomUserOrderListVO.class);
        return R.ok(orderListVO);
    }

    /**
     * 微信支付状态查询（按支付单 ID）
     */
    @PostMapping(value = "/wx/query/status/{payId}")
    public R<StudyRoomWxPayQueryVO> wxPayQueryStatus(@PathVariable(value = "payId") Long payId) {
        StudyRoomWxPayQueryClientRespDTO wxPayQueryDTO = orderClientService.wxPayQueryStatus(payId);
        StudyRoomWxPayQueryVO wxPayQueryVO = MapstructUtils.convert(wxPayQueryDTO, StudyRoomWxPayQueryVO.class);
        return R.ok(wxPayQueryVO);
    }
}
