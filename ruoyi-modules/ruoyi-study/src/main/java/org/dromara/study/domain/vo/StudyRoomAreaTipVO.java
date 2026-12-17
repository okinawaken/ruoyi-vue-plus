package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomAreaTipClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

/**
 * 区域提示
 */
@Data
@AutoMapper(target = StudyRoomAreaTipClientRespDTO.class)
public class StudyRoomAreaTipVO {

    /**
     * 0 禁止 / 1 允许
     */
    private Integer allowType;

    /**
     * 提示内容
     */
    private String content;
}
