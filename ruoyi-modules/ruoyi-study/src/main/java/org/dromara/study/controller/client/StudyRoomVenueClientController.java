package org.dromara.study.controller.client;

import org.dromara.common.web.core.BaseController;
import org.dromara.study.model.dto.client.StudyRoomVenueClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomVenueSelectClientRespDTO;
import org.dromara.study.domain.vo.StudyRoomVenueSelectVO;
import org.dromara.study.domain.vo.StudyRoomVenueVO;
import org.dromara.study.service.client.StudyRoomVenueClientService;
import org.dromara.common.core.utils.MapstructUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.dromara.common.core.domain.R;

/**
 * 自习室门店域接口：附近门店、预约可选门店、门店详情
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/study/venue")
public class StudyRoomVenueClientController extends BaseController {

    private final StudyRoomVenueClientService venueClientService;

    /**
     * 按定位查询附近门店（签到首页、报修页用）
     */
    @GetMapping(value = "/select")
    public R<StudyRoomVenueSelectVO> venueSelect(@RequestParam(value = "currentLng") Double currentLng, @RequestParam(value = "currentLat") Double currentLat) {
        StudyRoomVenueSelectClientRespDTO venueSelectDTO = venueClientService.venueSelect(currentLng, currentLat);
        StudyRoomVenueSelectVO venueSelectVO = MapstructUtils.convert(venueSelectDTO, StudyRoomVenueSelectVO.class);
        return R.ok(venueSelectVO);
    }

    /**
     * 预约可选门店列表（无定位参数）
     */
    @GetMapping(value = "/reserve/select")
    public R<StudyRoomVenueSelectVO> reserveVenueSelect() {
        StudyRoomVenueSelectClientRespDTO venueSelectDTO = venueClientService.reserveVenueSelect();
        StudyRoomVenueSelectVO venueSelectVO = MapstructUtils.convert(venueSelectDTO, StudyRoomVenueSelectVO.class);
        return R.ok(venueSelectVO);
    }

    /**
     * 门店详情
     */
    @GetMapping(value = "/reserve/detail")
    public R<StudyRoomVenueVO> reserveVenueDetail(@RequestParam(value = "venueId") Long venueId) {
        StudyRoomVenueClientRespDTO venueDTO = venueClientService.reserveVenueDetail(venueId);
        StudyRoomVenueVO venueVO = MapstructUtils.convert(venueDTO, StudyRoomVenueVO.class);
        return R.ok(venueVO);
    }
}
