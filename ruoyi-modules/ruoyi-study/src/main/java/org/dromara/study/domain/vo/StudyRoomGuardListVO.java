package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomGuardListClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.util.List;

/**
 * 门店门禁区域列表（/mp/guard/select）
 */
@Data
@AutoMapper(target = StudyRoomGuardListClientRespDTO.class)
public class StudyRoomGuardListVO {

    /**
     * 门禁区域列表
     */
    private List<StudyRoomGuardVO> guardList;

}
