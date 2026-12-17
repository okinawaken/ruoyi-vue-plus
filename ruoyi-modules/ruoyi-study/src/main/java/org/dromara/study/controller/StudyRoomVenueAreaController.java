package org.dromara.study.controller;

import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.study.model.dto.StudyRoomVenueAreaInfoDTO;
import org.dromara.study.model.query.StudyRoomVenueAreaQuery;
import org.dromara.study.domain.vo.StudyRoomVenueAreaInfoVO;
import org.dromara.study.service.StudyRoomVenueAreaService;
import org.dromara.common.core.utils.MapstructUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.dromara.common.core.domain.R;

/**
 * 自习室门店区域接口：门店区域分页与按门店同步
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/study/venue-area")
public class StudyRoomVenueAreaController extends BaseController {

    private final StudyRoomVenueAreaService venueAreaService;

    /**
     * 分页查询门店区域记录：支持按门店 ID、门店名称、区域 ID 与区域名称筛选。
     */
    @GetMapping
    public TableDataInfo<StudyRoomVenueAreaInfoVO> page(PageQuery pageQuery, StudyRoomVenueAreaQuery query) {
        TableDataInfo<StudyRoomVenueAreaInfoDTO> areaPage = venueAreaService.page(pageQuery, query);
        return new TableDataInfo<>(MapstructUtils.convert(areaPage.getRows(), StudyRoomVenueAreaInfoVO.class), areaPage.getTotal());
    }

    /**
     * 按门店同步区域：从上游今日座位图拉取该门店的区域列表并落库。
     */
    @Log(title = "自习室门店区域", businessType = BusinessType.OTHER)
    @PostMapping(value = "/sync")
    public R<Void> sync(@RequestParam(value = "venueId") Long venueId) {
        Long currentUid = LoginHelper.getUserId();
        venueAreaService.sync(currentUid, venueId);
        return R.ok();
    }
}
