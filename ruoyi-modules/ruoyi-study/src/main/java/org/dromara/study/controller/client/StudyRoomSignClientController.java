package org.dromara.study.controller.client;

import org.dromara.common.web.core.BaseController;
import org.dromara.study.model.dto.client.StudyRoomChangeSeatClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomChangeSeatConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomChangeSeatConfirmClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomIndexClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomIndexClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSeatConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomSeatConfirmClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSettlePackageClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomSettlePackageClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSettlementClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomSettlementClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSignAnotherCheckClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSignOutClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomSignOutClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSignSeatListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSignSeatMapClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSignSeatQueryClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserPackageConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserPackageConfirmClientRespDTO;
import org.dromara.study.domain.vo.StudyRoomChangeSeatConfirmVO;
import org.dromara.study.domain.vo.StudyRoomIndexVO;
import org.dromara.study.domain.vo.StudyRoomSeatConfirmVO;
import org.dromara.study.domain.vo.StudyRoomSettlePackageVO;
import org.dromara.study.domain.vo.StudyRoomSettlementVO;
import org.dromara.study.domain.vo.StudyRoomSignAnotherCheckVO;
import org.dromara.study.domain.vo.StudyRoomSignOutVO;
import org.dromara.study.domain.vo.StudyRoomSignSeatListVO;
import org.dromara.study.domain.vo.StudyRoomSignSeatMapVO;
import org.dromara.study.domain.vo.StudyRoomUserPackageConfirmVO;
import org.dromara.study.service.client.StudyRoomSignClientService;
import org.dromara.common.core.utils.MapstructUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.dromara.common.core.domain.R;

import java.util.List;

/**
 * 自习室签到域接口：签到、换座、签退、结算
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/study/sign")
public class StudyRoomSignClientController extends BaseController {

    private final StudyRoomSignClientService signClientService;

    /**
     * 签到首页：当前签到信息、附近门店、可选套餐，{@code currentLng}、{@code currentLat} 为必传参数。
     */
    @GetMapping(value = "/index")
    public R<StudyRoomIndexVO> studyIndex(@Valid StudyRoomIndexClientReqDTO form) {
        StudyRoomIndexClientRespDTO studyIndexDTO = signClientService.studyIndex(form);
        StudyRoomIndexVO studyIndexVO = MapstructUtils.convert(studyIndexDTO, StudyRoomIndexVO.class);
        return R.ok(studyIndexVO);
    }

    /**
     * 签到选座座位图
     */
    @PostMapping(value = "/seat/list")
    public R<StudyRoomSignSeatListVO> studySeatList(@RequestBody StudyRoomSignSeatQueryClientReqDTO form) {
        StudyRoomSignSeatListClientRespDTO seatListDTO = signClientService.studySeatList(form);
        StudyRoomSignSeatListVO seatListVO = MapstructUtils.convert(seatListDTO, StudyRoomSignSeatListVO.class);
        return R.ok(seatListVO);
    }

    /**
     * 换座座位图
     */
    @PostMapping(value = "/change/seat/list")
    public R<StudyRoomSignSeatMapVO> studyChangeSeatList(@RequestBody StudyRoomChangeSeatClientReqDTO form) {
        StudyRoomSignSeatMapClientRespDTO seatMapDTO = signClientService.studyChangeSeatList(form);
        StudyRoomSignSeatMapVO seatMapVO = MapstructUtils.convert(seatMapDTO, StudyRoomSignSeatMapVO.class);
        return R.ok(seatMapVO);
    }

    /**
     * 签退可选结算套餐
     */
    @PostMapping(value = "/settle-package/select")
    public R<List<StudyRoomSettlePackageVO>> studySettlePackageSelect(@RequestBody StudyRoomSettlePackageClientReqDTO form) {
        List<StudyRoomSettlePackageClientRespDTO> settlePackageListDTO = signClientService.studySettlePackageSelect(form);
        List<StudyRoomSettlePackageVO> settlePackageListVO = MapstructUtils.convert(settlePackageListDTO, StudyRoomSettlePackageVO.class);
        return R.ok(settlePackageListVO);
    }

    /**
     * 是否可再签一个座位
     */
    @GetMapping(value = "/another/check")
    public R<StudyRoomSignAnotherCheckVO> studySignAnotherCheck(@RequestParam(value = "venueId") Long venueId) {
        StudyRoomSignAnotherCheckClientRespDTO anotherCheckDTO = signClientService.studySignAnotherCheck(venueId);
        StudyRoomSignAnotherCheckVO anotherCheckVO = MapstructUtils.convert(anotherCheckDTO, StudyRoomSignAnotherCheckVO.class);
        return R.ok(anotherCheckVO);
    }

    /**
     * 签退（扫码签退），返回结算结果
     */
    @PostMapping(value = "/out")
    public R<StudyRoomSignOutVO> studySignOut(@RequestBody StudyRoomSignOutClientReqDTO form) {
        StudyRoomSignOutClientRespDTO signOutDTO = signClientService.studySignOut(form);
        StudyRoomSignOutVO signOutVO = MapstructUtils.convert(signOutDTO, StudyRoomSignOutVO.class);
        return R.ok(signOutVO);
    }

    /**
     * 签到选座确认（真正入座）
     */
    @PostMapping(value = "/seat/confirm")
    public R<StudyRoomSeatConfirmVO> studySeatConfirm(@RequestBody StudyRoomSeatConfirmClientReqDTO form) {
        StudyRoomSeatConfirmClientRespDTO seatConfirmDTO = signClientService.studySeatConfirm(form);
        StudyRoomSeatConfirmVO seatConfirmVO = MapstructUtils.convert(seatConfirmDTO, StudyRoomSeatConfirmVO.class);
        return R.ok(seatConfirmVO);
    }

    /**
     * 换座确认
     */
    @PostMapping(value = "/change/seat/confirm")
    public R<StudyRoomChangeSeatConfirmVO> studyChangeSeatConfirm(@RequestBody StudyRoomChangeSeatConfirmClientReqDTO form) {
        StudyRoomChangeSeatConfirmClientRespDTO changeSeatConfirmDTO = signClientService.studyChangeSeatConfirm(form);
        StudyRoomChangeSeatConfirmVO changeSeatConfirmVO = MapstructUtils.convert(changeSeatConfirmDTO, StudyRoomChangeSeatConfirmVO.class);
        return R.ok(changeSeatConfirmVO);
    }

    /**
     * 进入签退结算：返回结算明细 + 可选结算套餐
     */
    @PostMapping(value = "/settlement")
    public R<StudyRoomSettlementVO> studySettlement(@RequestBody StudyRoomSettlementClientReqDTO form) {
        StudyRoomSettlementClientRespDTO settlementDTO = signClientService.studySettlement(form);
        StudyRoomSettlementVO settlementVO = MapstructUtils.convert(settlementDTO, StudyRoomSettlementVO.class);
        return R.ok(settlementVO);
    }

    /**
     * 确认签退结算套餐（选套餐扣费）
     */
    @PostMapping(value = "/user-package/confirm")
    public R<StudyRoomUserPackageConfirmVO> studyUserPackageConfirm(@RequestBody StudyRoomUserPackageConfirmClientReqDTO form) {
        StudyRoomUserPackageConfirmClientRespDTO userPackageConfirmDTO = signClientService.studyUserPackageConfirm(form);
        StudyRoomUserPackageConfirmVO userPackageConfirmVO = MapstructUtils.convert(userPackageConfirmDTO, StudyRoomUserPackageConfirmVO.class);
        return R.ok(userPackageConfirmVO);
    }
}
