package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomSeatConfirmClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

/**
 * 签到选座确认结果（/mp/study/seat/confirm）
 */
@Data
@AutoMapper(target = StudyRoomSeatConfirmClientRespDTO.class)
public class StudyRoomSeatConfirmVO {

    /**
     * 签到成功后的提示文案（签到成功页直接展示）
     */
    private String studyTipText;

}
