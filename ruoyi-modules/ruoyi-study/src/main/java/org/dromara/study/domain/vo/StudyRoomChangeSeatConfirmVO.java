package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomChangeSeatConfirmClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

/**
 * 换座确认结果（/mp/study/change/seat/confirm）
 */
@Data
@AutoMapper(target = StudyRoomChangeSeatConfirmClientRespDTO.class)
public class StudyRoomChangeSeatConfirmVO {

    /**
     * 换座成功后的提示文案
     */
    private String studyTipText;

}
