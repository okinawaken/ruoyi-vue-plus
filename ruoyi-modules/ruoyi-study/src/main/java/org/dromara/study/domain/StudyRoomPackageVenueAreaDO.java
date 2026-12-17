package org.dromara.study.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.dromara.common.tenant.core.TenantEntity;

import java.io.Serial;

/**
 * 自习室套餐可用门店与座位区域关联实体（表 {@code study_room_package_venue_area}）， 一行表示套餐在某个门店下支持一个座位区域，含套餐名称、门店名称冗余，按门店 / 座位区域筛选套餐与展示可用门店区域时使用。
 */
@Getter
@Setter
@ToString
@TableName(value = "study_room_package_venue_area")
public class StudyRoomPackageVenueAreaDO extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 套餐 ID
     */
    private Long packageId;

    /**
     * 套餐名称（冗余，展示用）
     */
    private String packageName;

    /**
     * 门店 ID
     */
    private Long venueId;

    /**
     * 门店名称（冗余，展示用）
     */
    private String venueName;

    /**
     * 座位区域 ID
     */
    private Long areaId;

    /**
     * 座位区域名称（冗余，展示用）
     */
    private String areaName;
}
