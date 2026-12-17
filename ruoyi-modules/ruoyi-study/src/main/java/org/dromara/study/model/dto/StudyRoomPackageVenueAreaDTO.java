package org.dromara.study.model.dto;

import lombok.Data;

/**
 * 套餐可用座位区域。
 */
@Data
public class StudyRoomPackageVenueAreaDTO {

    /**
     * 座位区域 ID
     */
    private Long areaId;

    /**
     * 座位区域名称
     */
    private String areaName;
}
