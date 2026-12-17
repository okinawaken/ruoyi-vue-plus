package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomTimePointClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

/**
 * 门店营业时间点
 */
@Data
@AutoMapper(target = StudyRoomTimePointClientRespDTO.class)
public class StudyRoomTimePointVO {

    /**
     * 小时
     */
    private Integer hour;

    /**
     * 分钟
     */
    private Integer minute;
}
