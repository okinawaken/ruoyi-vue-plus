package org.dromara.study.controller;

import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.satoken.utils.LoginHelper;
import cn.hutool.core.util.StrUtil;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.study.constant.StudyRoomAmapConstants;
import org.dromara.study.model.dto.StudyRoomVenueBatchReqDTO;
import org.dromara.study.model.dto.StudyRoomVenueInfoDTO;
import org.dromara.study.model.dto.StudyRoomVenueMapDTO;
import org.dromara.study.model.query.StudyRoomVenueQuery;
import org.dromara.study.domain.vo.StudyRoomVenueAmapConfigVO;
import org.dromara.study.domain.vo.StudyRoomVenueInfoVO;
import org.dromara.study.domain.vo.StudyRoomVenueMapVO;
import org.dromara.study.service.StudyRoomVenueService;
import org.dromara.common.core.utils.MapstructUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.dromara.common.core.domain.R;

import java.util.List;

/**
 * 自习室门店库接口：门店库分页、全量门店、地图配置、同步与批量生成
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/study/venue")
public class StudyRoomVenueController extends BaseController {

    private final StudyRoomVenueService venueService;

    /**
     * 分页查询门店库记录：按门店 ID 倒序，支持按门店 ID、门店名称与门店地址筛选。
     */
    @GetMapping
    public TableDataInfo<StudyRoomVenueInfoVO> page(PageQuery pageQuery, StudyRoomVenueQuery query) {
        TableDataInfo<StudyRoomVenueInfoDTO> venuePage = venueService.page(pageQuery, query);
        return new TableDataInfo<>(MapstructUtils.convert(venuePage.getRows(), StudyRoomVenueInfoVO.class), venuePage.getTotal());
    }

    /**
     * 查询全部门店基础信息，供前端一次性标出全部门店并按距离排序。
     */
    @GetMapping(value = "/all")
    public R<List<StudyRoomVenueMapVO>> all() {
        List<StudyRoomVenueMapDTO> venueDTOList = venueService.listAll();
        List<StudyRoomVenueMapVO> venueVOList = MapstructUtils.convert(venueDTOList, StudyRoomVenueMapVO.class);
        return R.ok(venueVOList);
    }

    /**
     * 高德地图 JS API 配置：页面据此动态加载地图脚本并标注全部门店。
     */
    @GetMapping(value = "/amap/config")
    public R<StudyRoomVenueAmapConfigVO> amapConfig() {
        StudyRoomVenueAmapConfigVO configVO = new StudyRoomVenueAmapConfigVO();
        configVO.setEnabled(StrUtil.isNotEmpty(StudyRoomAmapConstants.WEB_KEY));
        configVO.setWebKey(StudyRoomAmapConstants.WEB_KEY);
        configVO.setSecurityCode(StudyRoomAmapConstants.SECURITY_CODE);
        return R.ok(configVO);
    }

    /**
     * 主动同步新增门店：从库中最大门店 ID 开始向上逐个探测，同步上游新增门店。
     */
    @Log(title = "自习室门店库", businessType = BusinessType.OTHER)
    @PostMapping(value = "/sync")
    public R<Void> sync() {
        Long currentUid = LoginHelper.getUserId();
        venueService.sync(currentUid);
        return R.ok();
    }

    /**
     * 批量生成门店记录（一次性任务）：提交后异步扫描区间内每个门店 ID 的详情并落库。
     */
    @Log(title = "自习室门店库", businessType = BusinessType.OTHER)
    @PostMapping(value = "/batch")
    public R<Void> batch(@Valid @RequestBody StudyRoomVenueBatchReqDTO req) {
        Long currentUid = LoginHelper.getUserId();
        venueService.batch(currentUid, req);
        return R.ok();
    }
}
