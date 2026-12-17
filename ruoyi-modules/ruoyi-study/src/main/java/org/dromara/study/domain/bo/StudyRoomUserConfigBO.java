package org.dromara.study.domain.bo;


import org.dromara.study.enums.StudyRoomAutoSignInEnableEnum;
import org.dromara.study.enums.StudyRoomAutoSignOutEnableEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.time.LocalTime;

/**
 * 用户级配置（{@code study_room_user_setting.config_json}）： 放号时刻、自动签到 / 签退开关。
 * 小程序 token 属于凭据，不在此结构中，单独存放在 {@code study_room_user_setting.study_token}。
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class StudyRoomUserConfigBO {

    /**
     * 放号时刻，默认 20:00:00。字段类型必须与 getter/setter 一致： 若声明为 {@code String} 却提供返回 {@code LocalTime} 的 getter， Jackson 会以数组形式（{@code [20,0]}）序列化、再按 {@code String} 反序列化失败， 导致配置写成后读不回来。
     */
    @JsonFormat(pattern = "HH:mm:ss")
    private LocalTime releaseTime;

    /**
     * 是否启用自动签到，见 {@link StudyRoomAutoSignInEnableEnum}。默认关闭，避免老用户被动开启。
     */
    private Integer signInEnable;

    /**
     * 是否启用自动签退，见 {@link StudyRoomAutoSignOutEnableEnum}。默认关闭，避免老用户被动开启。
     */
    private Integer signOutEnable;
}
