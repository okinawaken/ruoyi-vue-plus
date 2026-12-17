package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.StudyRoomPackageDurationOptionDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

/**
 * 套餐可用时长筛选项响应视图。
 */
@Data
@AutoMapper(target = StudyRoomPackageDurationOptionDTO.class)
public class StudyRoomPackageDurationOptionVO {

    /**
     * 可用时长上限（小时），作为 maxTotalHours 筛选值
     */
    private Integer hours;

    /**
     * 展示文案，如「12 小时以内」「3 天以内」「2 个月以内」
     */
    private String label;
}
