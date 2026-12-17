package org.dromara.study.model.dto;

import org.dromara.study.domain.bo.StudyRoomUserConfigBO;
import lombok.Data;
import lombok.ToString;

/**
 * 用户配置的跨层载体（用户 ID + 配置内容 + 小程序 token）。
 */
@Data
public class StudyRoomUserConfigDTO {

    /**
     * 系统用户 ID
     */
    private Long sysUserId;

    /**
     * 租户 ID
     */
    private String tenantId;

    /**
     * 微信小程序 appid，见 {@link org.dromara.study.enums.StudyRoomAppidEnum}
     */
    private String studyAppid;

    /**
     * 微信小程序 token（JWT），属于凭据，禁止输出到日志
     */
    @ToString.Exclude
    private String studyToken;

    /**
     * 自习室用户配置（放号时刻、自动签到开关）
     */
    private StudyRoomUserConfigBO config;
}
