package org.dromara.study.controller.client;

import org.dromara.common.web.core.BaseController;
import org.dromara.study.model.dto.client.StudyRoomAreaSelectClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveAnotherCheckClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveCheckClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveConfirmClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveConfirmV1ClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveDateClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveIndexClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSeatMapClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSeatQueryClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomSeatQueryV1ClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserReserveCancelClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserReserveCancelTipClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserReserveListClientRespDTO;
import org.dromara.study.model.query.StudyRoomReserveIndexQuery;
import org.dromara.study.domain.vo.StudyRoomAreaSelectVO;
import org.dromara.study.domain.vo.StudyRoomReserveAnotherCheckVO;
import org.dromara.study.domain.vo.StudyRoomReserveCheckVO;
import org.dromara.study.domain.vo.StudyRoomReserveConfirmVO;
import org.dromara.study.domain.vo.StudyRoomReserveDateVO;
import org.dromara.study.domain.vo.StudyRoomReserveIndexVO;
import org.dromara.study.domain.vo.StudyRoomSeatMapVO;
import org.dromara.study.domain.vo.StudyRoomUserReserveCancelTipVO;
import org.dromara.study.domain.vo.StudyRoomUserReserveListVO;
import org.dromara.study.service.client.StudyRoomReserveClientService;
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
 * 自习室预约域透传接口：预约首页、座位图、下单、我的预约、取消
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/study/reserve")
public class StudyRoomReserveClientController extends BaseController {

    private final StudyRoomReserveClientService reserveClientService;

    /**
     * 预约首页（banner + 门店列表 + 区域筛选）
     */
    @GetMapping(value = "/index")
    public R<StudyRoomReserveIndexVO> reserveIndex(StudyRoomReserveIndexQuery query) {
        StudyRoomReserveIndexClientRespDTO reserveIndexDTO = reserveClientService.reserveIndex(query);
        StudyRoomReserveIndexVO reserveIndexVO = MapstructUtils.convert(reserveIndexDTO, StudyRoomReserveIndexVO.class);
        return R.ok(reserveIndexVO);
    }

    /**
     * 区域列表（预约首页筛选）
     */
    @GetMapping(value = "/area/select")
    public R<StudyRoomAreaSelectVO> reserveAreaSelect() {
        StudyRoomAreaSelectClientRespDTO areaSelectDTO = reserveClientService.reserveAreaSelect();
        StudyRoomAreaSelectVO areaSelectVO = MapstructUtils.convert(areaSelectDTO, StudyRoomAreaSelectVO.class);
        return R.ok(areaSelectVO);
    }

    /**
     * 预约资格校验（是否有可预约套餐）
     */
    @GetMapping(value = "/check")
    public R<StudyRoomReserveCheckVO> reserveCheck() {
        StudyRoomReserveCheckClientRespDTO reserveCheckDTO = reserveClientService.reserveCheck();
        StudyRoomReserveCheckVO reserveCheckVO = MapstructUtils.convert(reserveCheckDTO, StudyRoomReserveCheckVO.class);
        return R.ok(reserveCheckVO);
    }

    /**
     * 可预约日期列表
     */
    @GetMapping(value = "/v2/date/select")
    public R<StudyRoomReserveDateVO> reserveDateList(@RequestParam(value = "venueId") Long venueId) {
        StudyRoomReserveDateClientRespDTO reserveDateDTO = reserveClientService.reserveDateList(venueId);
        StudyRoomReserveDateVO reserveDateVO = MapstructUtils.convert(reserveDateDTO, StudyRoomReserveDateVO.class);
        return R.ok(reserveDateVO);
    }

    /**
     * 座位图（v2，推荐）
     */
    @PostMapping(value = "/v2/seat/list")
    public R<StudyRoomSeatMapVO> reserveV2SeatList(@RequestBody StudyRoomSeatQueryClientReqDTO form) {
        StudyRoomSeatMapClientRespDTO seatMapDTO = reserveClientService.reserveV2SeatList(form);
        StudyRoomSeatMapVO seatMapVO = MapstructUtils.convert(seatMapDTO, StudyRoomSeatMapVO.class);
        return R.ok(seatMapVO);
    }

    /**
     * 提交预约（v2，推荐）
     */
    @PostMapping(value = "/v2/seat/confirm")
    public R<StudyRoomReserveConfirmVO> reserveV2SeatConfirm(@RequestBody StudyRoomReserveConfirmClientReqDTO form) {
        StudyRoomReserveConfirmClientRespDTO reserveConfirmDTO = reserveClientService.reserveV2SeatConfirm(form);
        StudyRoomReserveConfirmVO reserveConfirmVO = MapstructUtils.convert(reserveConfirmDTO, StudyRoomReserveConfirmVO.class);
        return R.ok(reserveConfirmVO);
    }

    /**
     * 座位图（v1，旧版，时间格式 {@code yyyy-MM-dd HH:mm}）
     */
    @PostMapping(value = "/seat/list")
    public R<StudyRoomSeatMapVO> reserveSeatList(@RequestBody StudyRoomSeatQueryV1ClientReqDTO form) {
        StudyRoomSeatMapClientRespDTO seatMapDTO = reserveClientService.reserveSeatList(form);
        StudyRoomSeatMapVO seatMapVO = MapstructUtils.convert(seatMapDTO, StudyRoomSeatMapVO.class);
        return R.ok(seatMapVO);
    }

    /**
     * 提交预约（v1，旧版，时间格式 {@code yyyy-MM-dd HH:mm}）
     */
    @PostMapping(value = "/seat/confirm")
    public R<StudyRoomReserveConfirmVO> reserveSeatConfirm(@RequestBody StudyRoomReserveConfirmV1ClientReqDTO form) {
        StudyRoomReserveConfirmClientRespDTO reserveConfirmDTO = reserveClientService.reserveSeatConfirm(form);
        StudyRoomReserveConfirmVO reserveConfirmVO = MapstructUtils.convert(reserveConfirmDTO, StudyRoomReserveConfirmVO.class);
        return R.ok(reserveConfirmVO);
    }

    /**
     * 是否还能再预约一个座位
     */
    @GetMapping(value = "/another/check")
    public R<StudyRoomReserveAnotherCheckVO> reserveAnotherCheck(@RequestParam(value = "userReserveId") Long userReserveId) {
        StudyRoomReserveAnotherCheckClientRespDTO anotherCheckDTO = reserveClientService.reserveAnotherCheck(userReserveId);
        StudyRoomReserveAnotherCheckVO anotherCheckVO = MapstructUtils.convert(anotherCheckDTO, StudyRoomReserveAnotherCheckVO.class);
        return R.ok(anotherCheckVO);
    }

    /**
     * 我的预约列表（一次性返回全部，无分页），状态筛选由页面按枚举完成。
     */
    @GetMapping(value = "/user/list")
    public R<StudyRoomUserReserveListVO> userReserveList() {
        StudyRoomUserReserveListClientRespDTO reserveListDTO = reserveClientService.userReserveList();
        StudyRoomUserReserveListVO reserveListVO = MapstructUtils.convert(reserveListDTO, StudyRoomUserReserveListVO.class);
        return R.ok(reserveListVO);
    }

    /**
     * 取消预约前的提示
     */
    @GetMapping(value = "/user/cancel/tip")
    public R<StudyRoomUserReserveCancelTipVO> userReserveCancelTip(@RequestParam(value = "userReserveId") Long userReserveId) {
        StudyRoomUserReserveCancelTipClientRespDTO cancelTipDTO = reserveClientService.userReserveCancelTip(userReserveId);
        StudyRoomUserReserveCancelTipVO cancelTipVO = MapstructUtils.convert(cancelTipDTO, StudyRoomUserReserveCancelTipVO.class);
        return R.ok(cancelTipVO);
    }

    /**
     * 取消预约
     */
    @PostMapping(value = "/user/cancel")
    public R<Integer> userReserveCancel(@RequestBody StudyRoomUserReserveCancelClientReqDTO form) {
        Integer result = reserveClientService.userReserveCancel(form);
        return R.ok(result);
    }
}
