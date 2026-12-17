package org.dromara.study.model.query;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 自习室门店区域查询条件
 */
@Data
public class StudyRoomVenueAreaQuery implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 门店 ID
     */
    private Long venueId;

    /**
     * 门店名称（模糊匹配）
     */
    private String venueName;

    /**
     * 区域 ID
     */
    private Long areaId;

    /**
     * 区域名称（模糊匹配）
     */
    private String areaName;
}
