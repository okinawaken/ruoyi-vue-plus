package org.dromara.study.controller;

import org.dromara.common.web.core.BaseController;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.study.model.dto.StudyRoomAutoReserveTaskRecordInfoDTO;
import org.dromara.study.model.query.StudyRoomAutoReserveTaskRecordQuery;
import org.dromara.study.domain.vo.StudyRoomAutoReserveTaskRecordInfoVO;
import org.dromara.study.service.StudyRoomAutoReserveTaskRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.dromara.common.core.domain.R;

@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/study/auto-reserve/task/record")
public class StudyRoomAutoReserveTaskRecordController extends BaseController {

    private final StudyRoomAutoReserveTaskRecordService recordService;

    /**
     * 分页查询执行记录列表。
     */
    @GetMapping
    public TableDataInfo<StudyRoomAutoReserveTaskRecordInfoVO> page(PageQuery pageQuery, StudyRoomAutoReserveTaskRecordQuery query) {
        Long currentUid = LoginHelper.getUserId();
        TableDataInfo<StudyRoomAutoReserveTaskRecordInfoDTO> recordPage = recordService.page(currentUid, pageQuery, query);
        return new TableDataInfo<>(MapstructUtils.convert(recordPage.getRows(), StudyRoomAutoReserveTaskRecordInfoVO.class), recordPage.getTotal());
    }
}
