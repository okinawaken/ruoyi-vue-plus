package org.dromara.study.controller.client;

import org.dromara.common.web.core.BaseController;
import org.dromara.study.model.dto.client.StudyRoomConsumeResultClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomDouYinVenueSelectClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomDouYinVerifyClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomReceiptConsumeClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomVenueSelectClientRespDTO;
import org.dromara.study.domain.vo.StudyRoomConsumeResultVO;
import org.dromara.study.domain.vo.StudyRoomDouYinVenueSelectVO;
import org.dromara.study.domain.vo.StudyRoomVenueSelectVO;
import org.dromara.study.service.client.StudyRoomVoucherClientService;
import org.dromara.common.core.utils.MapstructUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.dromara.common.core.domain.R;

/**
 * 自习室团购券核销域接口：美团券核销、抖音券核销、核销门店选择
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/study/voucher")
public class StudyRoomVoucherClientController extends BaseController {

    private final StudyRoomVoucherClientService voucherClientService;

    /**
     * 美团团购券核销
     */
    @PostMapping(value = "/receipt/consume")
    public R<StudyRoomConsumeResultVO> receiptConsume(@RequestBody StudyRoomReceiptConsumeClientReqDTO form) {
        StudyRoomConsumeResultClientRespDTO consumeResultDTO = voucherClientService.receiptConsume(form);
        StudyRoomConsumeResultVO consumeResultVO = MapstructUtils.convert(consumeResultDTO, StudyRoomConsumeResultVO.class);
        return R.ok(consumeResultVO);
    }

    /**
     * 抖音券核销
     */
    @PostMapping(value = "/douyin/verify")
    public R<StudyRoomConsumeResultVO> douYinVerify(@RequestBody StudyRoomDouYinVerifyClientReqDTO form) {
        StudyRoomConsumeResultClientRespDTO consumeResultDTO = voucherClientService.douYinVerify(form);
        StudyRoomConsumeResultVO consumeResultVO = MapstructUtils.convert(consumeResultDTO, StudyRoomConsumeResultVO.class);
        return R.ok(consumeResultVO);
    }

    /**
     * 收银台门店列表（美团团购核销）
     */
    @GetMapping(value = "/receipt/select")
    public R<StudyRoomVenueSelectVO> receiptVenueSelect(@RequestParam(value = "currentLng") Double currentLng, @RequestParam(value = "currentLat") Double currentLat) {
        StudyRoomVenueSelectClientRespDTO venueSelectDTO = voucherClientService.receiptVenueSelect(currentLng, currentLat);
        StudyRoomVenueSelectVO venueSelectVO = MapstructUtils.convert(venueSelectDTO, StudyRoomVenueSelectVO.class);
        return R.ok(venueSelectVO);
    }

    /**
     * 抖音门店列表（比普通门店多 poiId / poiName）
     */
    @GetMapping(value = "/douyin/select")
    public R<StudyRoomDouYinVenueSelectVO> douYinVenueSelect(@RequestParam(value = "currentLng") Double currentLng, @RequestParam(value = "currentLat") Double currentLat) {
        StudyRoomDouYinVenueSelectClientRespDTO venueSelectDTO = voucherClientService.douYinVenueSelect(currentLng, currentLat);
        StudyRoomDouYinVenueSelectVO venueSelectVO = MapstructUtils.convert(venueSelectDTO, StudyRoomDouYinVenueSelectVO.class);
        return R.ok(venueSelectVO);
    }
}
