package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomVenueDeviceClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

/**
 * 门店设施
 */
@Data
@AutoMapper(target = StudyRoomVenueDeviceClientRespDTO.class)
public class StudyRoomVenueDeviceVO {

    /**
     * 图标地址
     */
    private String icon;

    /**
     * 设施名称
     */
    private String title;
}
