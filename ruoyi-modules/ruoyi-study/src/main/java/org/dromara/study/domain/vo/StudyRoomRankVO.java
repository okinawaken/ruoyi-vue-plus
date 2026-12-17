package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomRankClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.util.List;

/**
 * 学习排行榜（/mp/study/rank/index）
 */
@Data
@AutoMapper(target = StudyRoomRankClientRespDTO.class)
public class StudyRoomRankVO {

    /**
     * 排行列表
     */
    private List<StudyRoomRankUserVO> rankUserList;
}
