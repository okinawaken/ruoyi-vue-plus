package org.dromara.study.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.dromara.common.tenant.core.TenantEntity;
import org.dromara.study.domain.bo.StudyRoomUserConfigBO;

import java.io.Serial;

/**
 * 自习室用户设置实体（表 {@code study_room_user_setting}），一个系统用户一份配置。
 */
@Getter
@Setter
@ToString
@TableName(value = "study_room_user_setting")
public class StudyRoomUserSettingDO extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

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
     * 配置 JSON，结构见 {@link StudyRoomUserConfigBO}（不含 token，token 见 {@link #studyToken}），禁止输出到日志
     */
    @ToString.Exclude
    private String configJson;
}
