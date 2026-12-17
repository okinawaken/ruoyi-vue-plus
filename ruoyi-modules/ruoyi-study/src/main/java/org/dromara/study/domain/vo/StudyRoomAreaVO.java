package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomAreaClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

/**
 * 区域（/mp/reserve/area/select）
 */
@Data
@AutoMapper(target = StudyRoomAreaClientRespDTO.class)
public class StudyRoomAreaVO {

    /**
     * 区域ID
     */
    private Long id;

    /**
     * 区域名称
     */
    private String areaName;
}
