package org.dromara.study.domain.vo;

import org.dromara.study.domain.bo.StudyRoomUserConfigBO;
import org.dromara.study.model.dto.StudyRoomUserConfigDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.ToString;

/**
 * 用户配置的响应视图（用户 ID + 配置内容 + 小程序 token）。
 */
@Data
@AutoMapper(target = StudyRoomUserConfigDTO.class)
public class StudyRoomUserConfigVO {

    /**
     * 系统用户 ID
     */
    private Long sysUserId;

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
