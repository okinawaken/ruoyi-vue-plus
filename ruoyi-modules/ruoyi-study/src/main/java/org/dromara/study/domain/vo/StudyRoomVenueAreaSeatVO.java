package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomVenueAreaSeatClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

/**
 * 区域与座位号
 */
@Data
@AutoMapper(target = StudyRoomVenueAreaSeatClientRespDTO.class)
public class StudyRoomVenueAreaSeatVO {

    /**
     * 区域名称
     */
    private String areaName;

    /**
     * 座位号
     */
    private String seatNumber;

}
