package org.dromara.study.controller;

import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.study.model.dto.client.StudyRoomBuyOrderClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageConfirmClientReqDTO;
import org.dromara.study.domain.vo.StudyRoomBuyOrderVO;
import org.dromara.study.service.StudyRoomOrderService;
import org.dromara.common.core.utils.MapstructUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.dromara.common.core.domain.R;

/**
 * 自习室订单域业务接口：确认下单并记录确认结果
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/study/order")
public class StudyRoomOrderController extends BaseController {

    private final StudyRoomOrderService orderService;

    /**
     * 确认下单（v2）
     */
    @Log(title = "自习室下单", businessType = BusinessType.INSERT)
    @PostMapping(value = "/v2/confirm")
    public R<StudyRoomBuyOrderVO> buyV2PackageConfirm(@RequestBody StudyRoomBuyV2PackageConfirmClientReqDTO form) {
        Long currentUid = LoginHelper.getUserId();
        StudyRoomBuyOrderClientRespDTO buyOrderDTO = orderService.buyV2PackageConfirm(currentUid, form);
        StudyRoomBuyOrderVO buyOrderVO = MapstructUtils.convert(buyOrderDTO, StudyRoomBuyOrderVO.class);
        return R.ok(buyOrderVO);
    }
}
