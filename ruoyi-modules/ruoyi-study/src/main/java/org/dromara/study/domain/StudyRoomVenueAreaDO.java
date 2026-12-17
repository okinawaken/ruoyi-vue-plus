package org.dromara.study.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.dromara.common.tenant.core.TenantEntity;
import org.dromara.study.model.dto.StudyRoomVenueAreaInfoDTO;

import java.io.Serial;

/**
 * 自习室门店区域实体（表 {@code study_room_venue_area}），保存门店下各座位区域的基础信息，一个门店的每个区域一行。
 */
@Getter
@Setter
@ToString
@AutoMapper(target = StudyRoomVenueAreaInfoDTO.class)
@TableName(value = "study_room_venue_area")
public class StudyRoomVenueAreaDO extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 门店 ID
     */
    private Long venueId;

    /**
     * 门店名称（冗余，展示用）
     */
    private String venueName;

    /**
     * 区域 ID
     */
    private Long areaId;

    /**
     * 区域名称
     */
    private String areaName;
}
