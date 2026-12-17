package org.dromara.study.controller;

import org.dromara.common.web.core.BaseController;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.study.model.dto.StudyRoomOrderConfirmRecordInfoDTO;
import org.dromara.study.model.query.StudyRoomOrderConfirmRecordQuery;
import org.dromara.study.domain.vo.StudyRoomOrderConfirmRecordInfoVO;
import org.dromara.study.service.StudyRoomOrderConfirmRecordService;
import org.dromara.common.core.utils.MapstructUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.dromara.common.core.domain.R;

/**
 * 自习室下单确认记录 API：分页查询与详情。
 */
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/study/order/confirm-record")
public class StudyRoomOrderConfirmRecordController extends BaseController {

    private final StudyRoomOrderConfirmRecordService orderConfirmRecordService;

    /**
     * 分页查询下单确认记录：按 ID 倒序，{@code pageNum} 为页码（从 1 开始），支持跳转任意页。
     */
    @GetMapping
    public TableDataInfo<StudyRoomOrderConfirmRecordInfoVO> page(PageQuery pageQuery, StudyRoomOrderConfirmRecordQuery query) {
        TableDataInfo<StudyRoomOrderConfirmRecordInfoDTO> recordPage = orderConfirmRecordService.page(pageQuery, query);
        return new TableDataInfo<>(MapstructUtils.convert(recordPage.getRows(), StudyRoomOrderConfirmRecordInfoVO.class), recordPage.getTotal());
    }

    /**
     * 查询下单确认记录详情。
     */
    @GetMapping(value = "/{id}")
    public R<StudyRoomOrderConfirmRecordInfoVO> get(@PathVariable(value = "id") Long id) {
        StudyRoomOrderConfirmRecordInfoDTO recordInfoDTO = orderConfirmRecordService.get(id);
        StudyRoomOrderConfirmRecordInfoVO recordInfoVO = MapstructUtils.convert(recordInfoDTO, StudyRoomOrderConfirmRecordInfoVO.class);
        return R.ok(recordInfoVO);
    }
}
