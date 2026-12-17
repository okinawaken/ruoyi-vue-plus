package org.dromara.study.controller;

import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.study.model.dto.StudyRoomPackageBatchReqDTO;
import org.dromara.study.model.dto.StudyRoomPackageFilterOptionsDTO;
import org.dromara.study.model.dto.StudyRoomPackageInfoDTO;
import org.dromara.study.model.query.StudyRoomPackageQuery;
import org.dromara.study.domain.vo.StudyRoomPackageFilterOptionsVO;
import org.dromara.study.domain.vo.StudyRoomPackageInfoVO;
import org.dromara.study.service.StudyRoomPackageService;
import org.dromara.common.core.utils.MapstructUtils;
import jakarta.validation.Valid;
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
 * 自习室套餐库 API：分页查询、详情、筛选项与按套餐 ID 区间批量生成。
 */
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/study/package")
public class StudyRoomPackageController extends BaseController {

    private final StudyRoomPackageService packageService;

    /**
     * 分页查询套餐记录。
     */
    @GetMapping
    public TableDataInfo<StudyRoomPackageInfoVO> page(PageQuery pageQuery, StudyRoomPackageQuery query) {
        TableDataInfo<StudyRoomPackageInfoDTO> packagePage = packageService.page(pageQuery, query);
        return new TableDataInfo<>(MapstructUtils.convert(packagePage.getRows(), StudyRoomPackageInfoVO.class), packagePage.getTotal());
    }

    /**
     * 查询套餐记录详情。
     */
    @GetMapping(value = "/{packageId}")
    public R<StudyRoomPackageInfoVO> get(@PathVariable(value = "packageId") Long packageId) {
        StudyRoomPackageInfoDTO packageInfoDTO = packageService.get(packageId);
        StudyRoomPackageInfoVO packageInfoVO = MapstructUtils.convert(packageInfoDTO, StudyRoomPackageInfoVO.class);
        return R.ok(packageInfoVO);
    }

    /**
     * 主动同步新增套餐：从库中最大套餐 ID 开始向上逐个探测，同步上游新增套餐。
     */
    @Log(title = "自习室套餐库", businessType = BusinessType.OTHER)
    @PostMapping(value = "/sync")
    public R<Void> sync() {
        Long currentUid = LoginHelper.getUserId();
        packageService.syncNewPackages(currentUid);
        return R.ok();
    }

    /**
     * 批量生成套餐记录（一次性任务）：提交后异步扫描区间内每个套餐 ID 的详情并落库。
     */
    @Log(title = "自习室套餐库", businessType = BusinessType.OTHER)
    @PostMapping(value = "/batch")
    public R<Void> batch(@Valid @RequestBody StudyRoomPackageBatchReqDTO req) {
        Long currentUid = LoginHelper.getUserId();
        packageService.batchGenerate(currentUid, req);
        return R.ok();
    }

    /**
     * 查询套餐筛选可选项：套餐类型、可用时长、门店与座位区域；筛选条件用于收窄可用时长，与分页查询保持一致。
     */
    @GetMapping(value = "/filter-options")
    public R<StudyRoomPackageFilterOptionsVO> filterOptions(StudyRoomPackageQuery query) {
        StudyRoomPackageFilterOptionsDTO filterOptionsDTO = packageService.getFilterOptions(query);
        StudyRoomPackageFilterOptionsVO filterOptionsVO = MapstructUtils.convert(filterOptionsDTO, StudyRoomPackageFilterOptionsVO.class);
        return R.ok(filterOptionsVO);
    }
}
