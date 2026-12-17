package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomAreaSelectClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.util.List;

/**
 * 区域筛选列表（/mp/reserve/area/select）
 */
@Data
@AutoMapper(target = StudyRoomAreaSelectClientRespDTO.class)
public class StudyRoomAreaSelectVO {

    /**
     * 区域列表
     */
    private List<StudyRoomAreaVO> areaList;
}
