package org.dromara.study.service;

import org.dromara.study.model.dto.StudyRoomUserConfigDTO;
import org.dromara.study.model.dto.StudyRoomUserSettingReqDTO;

import java.util.List;

/**
 * 用户设置服务，以系统用户 ID 作为资源 ID。
 */
public interface StudyRoomUserSettingService {

    /**
     * 读取用户配置，无记录时返回默认值。
     */
    StudyRoomUserConfigDTO get(Long sysUserId);

    /**
     * 覆盖用户配置。
     */
    void update(Long sysUserId, StudyRoomUserSettingReqDTO req);

    /**
     * 保存用户设置中的小程序 appid 与 token，用户设置不存在时以默认配置新建。
     */
    void updateStudyTokenAndStudyAppid(Long sysUserId, String studyToken, String studyAppid);

    /**
     * 读取全部用户配置（用于自动签到扫描），仅包含已落库的配置，未落库的用户需用 {@link #get(Long)} 取默认值。
     */
    List<StudyRoomUserConfigDTO> listAllConfigs();
}
