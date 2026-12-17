package org.dromara.study.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.dromara.common.tenant.core.TenantEntity;
import org.dromara.study.model.dto.StudyRoomVenueInfoDTO;
import org.dromara.study.model.dto.StudyRoomVenueMapDTO;

import java.io.Serial;

/**
 * 自习室门店库实体（表 {@code study_room_venue}），保存门店详情接口返回的基础信息，一个门店一行。
 */
@Getter
@Setter
@ToString
@AutoMapper(target = StudyRoomVenueInfoDTO.class)
@AutoMapper(target = StudyRoomVenueMapDTO.class)
@TableName(value = "study_room_venue")
public class StudyRoomVenueDO extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 门店 ID（上游门店详情接口的 id）
     */
    private Long venueId;

    /**
     * 门店名称
     */
    private String venueName;

    /**
     * 门店地址
     */
    private String venueAddress;

    /**
     * 纬度
     */
    private Double venueLat;

    /**
     * 经度
     */
    private Double venueLng;
}
