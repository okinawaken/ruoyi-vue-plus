package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomCabinetGridClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

/**
 * 柜体格口
 */
@Data
@AutoMapper(target = StudyRoomCabinetGridClientRespDTO.class)
public class StudyRoomCabinetGridVO {

    /**
     * 格口ID
     */
    private Integer gridId;

    /**
     * 格口编号
     */
    private String gridCode;

    /**
     * 格口状态
     */
    private Integer gridStatus;

}
