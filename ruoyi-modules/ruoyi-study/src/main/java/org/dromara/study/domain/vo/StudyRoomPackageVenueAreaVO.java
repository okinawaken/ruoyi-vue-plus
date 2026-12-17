package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.StudyRoomPackageVenueAreaDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

/**
 * 套餐可用座位区域响应视图。
 */
@Data
@AutoMapper(target = StudyRoomPackageVenueAreaDTO.class)
public class StudyRoomPackageVenueAreaVO {

    /**
     * 座位区域 ID
     */
    private Long areaId;

    /**
     * 座位区域名称
     */
    private String areaName;
}
