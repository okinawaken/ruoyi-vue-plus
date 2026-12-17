package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomCabinetUserGridListClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.util.List;

/**
 * 我的柜格列表（/mp/cabinetGrip/v2/user/cabinet/grid/list）
 */
@Data
@AutoMapper(target = StudyRoomCabinetUserGridListClientRespDTO.class)
public class StudyRoomCabinetUserGridListVO {

    /**
     * 我的柜格
     */
    private List<StudyRoomCabinetUserGridVO> list;

}
