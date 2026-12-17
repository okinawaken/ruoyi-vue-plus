package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.StudyRoomPackageFilterOptionsDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.util.List;

/**
 * 套餐筛选可选项响应视图。
 */
@Data
@AutoMapper(target = StudyRoomPackageFilterOptionsDTO.class)
public class StudyRoomPackageFilterOptionsVO {

    /**
     * 套餐类型筛选项（同名可能对应多个历史编码）
     */
    private List<StudyRoomPackageTypeOptionVO> packageTypes;

    /**
     * 可用时长上限选项（小时筛选值 + 换算后的展示文案）
     */
    private List<StudyRoomPackageDurationOptionVO> durations;

    /**
     * 门店与座位区域
     */
    private List<StudyRoomPackageVenueDetailVO> venues;
}
