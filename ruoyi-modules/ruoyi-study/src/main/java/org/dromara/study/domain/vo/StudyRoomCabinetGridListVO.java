package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomCabinetGridListClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.util.List;

/**
 * 柜体格口列表（/mp/cabinetGrip/v2/cabinet/grid/list）
 */
@Data
@AutoMapper(target = StudyRoomCabinetGridListClientRespDTO.class)
public class StudyRoomCabinetGridListVO {

    /**
     * 格口列表
     */
    private List<StudyRoomCabinetGridVO> list;

}
