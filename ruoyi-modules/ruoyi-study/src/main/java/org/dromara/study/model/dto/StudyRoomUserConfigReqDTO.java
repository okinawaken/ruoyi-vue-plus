package org.dromara.study.model.dto;

import org.dromara.study.domain.bo.StudyRoomUserConfigBO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

import java.time.LocalTime;

/**
 * 用户配置写请求（不含 token，token 位于外层请求中）。
 */
@Data
@AutoMapper(target = StudyRoomUserConfigBO.class)
public class StudyRoomUserConfigReqDTO {

    /**
     * 放号时刻 {@code HH:mm[:ss]}
     */
    @JsonFormat(pattern = "HH:mm[:ss]")
    private LocalTime releaseTime;

    /**
     * 是否启用自动签到：0 关闭，1 开启
     */
    @Min(value = 0, message = "自动签到开关取值不合法")
    @Max(value = 1, message = "自动签到开关取值不合法")
    private Integer signInEnable;

    /**
     * 是否启用自动签退：0 关闭，1 开启
     */
    @Min(value = 0, message = "自动签退开关取值不合法")
    @Max(value = 1, message = "自动签退开关取值不合法")
    private Integer signOutEnable;
}
