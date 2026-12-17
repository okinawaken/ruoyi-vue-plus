package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.StudyRoomVenueAreaInfoDTO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.util.Date;

/**
 * 自习室门店区域记录响应视图
 */
@Data
@AutoMapper(target = StudyRoomVenueAreaInfoDTO.class)
public class StudyRoomVenueAreaInfoVO {

    /**
     * 主键
     */
    private Long id;

    /**
     * 门店 ID
     */
    private Long venueId;

    /**
     * 门店名称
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

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
}
