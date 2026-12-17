package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomUserLeaveClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

/**
 * 请假记录
 */
@Data
@AutoMapper(target = StudyRoomUserLeaveClientRespDTO.class)
public class StudyRoomUserLeaveVO {

    /**
     * 请假记录ID
     */
    private Long id;

    /**
     * 请假开始日期字符串
     */
    private String leaveStartTimeStr;

    /**
     * 请假实际结束日期字符串
     */
    private String leaveRealEndTimeStr;

    /**
     * 请假天数说明
     */
    private String leaveDaysStr;
}
