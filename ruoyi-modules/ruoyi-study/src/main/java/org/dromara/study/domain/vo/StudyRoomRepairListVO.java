package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomRepairListClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.util.List;

/**
 * 报修列表（/mp/userRepair/list）
 */
@Data
@AutoMapper(target = StudyRoomRepairListClientRespDTO.class)
public class StudyRoomRepairListVO {

    /**
     * 报修单列表
     */
    private List<StudyRoomRepairVO> list;
}
