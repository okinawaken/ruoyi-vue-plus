package org.dromara.study.controller;

import org.dromara.common.web.core.BaseController;
import org.dromara.study.model.dto.StudyRoomSeatAreaOptionDTO;
import org.dromara.study.domain.vo.StudyRoomSeatAreaOptionVO;
import org.dromara.study.service.StudyRoomReserveService;
import org.dromara.common.core.utils.MapstructUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.dromara.common.core.domain.R;

import java.util.List;

/**
 * 自习室预约域业务接口：在透传接口基础上提供派生数据
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/study/reserve")
public class StudyRoomReserveController extends BaseController {

    private final StudyRoomReserveService reserveService;

    /**
     * 门店区域 / 座位下拉选项（由今日座位图按区域分组，供选择座位使用）
     */
    @GetMapping(value = "/seat/options")
    public R<List<StudyRoomSeatAreaOptionVO>> seatOptions(@RequestParam(value = "venueId") Long venueId) {
        List<StudyRoomSeatAreaOptionDTO> areaOptionListDTO = reserveService.listSeatOptions(venueId);
        List<StudyRoomSeatAreaOptionVO> areaOptionListVO = MapstructUtils.convert(areaOptionListDTO, StudyRoomSeatAreaOptionVO.class);
        return R.ok(areaOptionListVO);
    }
}
