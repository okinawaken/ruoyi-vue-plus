package org.dromara.study.service.impl;

import org.dromara.common.core.exception.ServiceException;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.json.utils.JsonUtils;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.study.domain.StudyRoomUserSettingDO;
import org.dromara.study.domain.bo.StudyRoomUserConfigBO;
import org.dromara.study.enums.StudyRoomAutoSignInEnableEnum;
import org.dromara.study.enums.StudyRoomAutoSignOutEnableEnum;
import org.dromara.study.mapper.StudyRoomUserSettingMapper;
import org.dromara.study.model.dto.StudyRoomUserConfigDTO;
import org.dromara.study.model.dto.client.StudyRoomUserDetailClientRespDTO;
import org.dromara.study.model.dto.StudyRoomUserSettingReqDTO;
import org.dromara.study.service.StudyRoomUserSettingService;
import org.dromara.study.service.client.StudyRoomUserV3ClientService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class StudyRoomUserSettingServiceImpl implements StudyRoomUserSettingService {

    private final StudyRoomUserSettingMapper settingMapper;
    private final StudyRoomUserV3ClientService userV3ClientService;

    @Override
    public StudyRoomUserConfigDTO get(Long sysUserId) {
        StudyRoomUserSettingDO settingDO = this.findBySysUserId(sysUserId);
        StudyRoomUserConfigDTO userConfigDTO = new StudyRoomUserConfigDTO();
        if (Objects.isNull(settingDO)) {
            userConfigDTO.setSysUserId(sysUserId);
            userConfigDTO.setStudyAppid(StrUtil.EMPTY);
            userConfigDTO.setStudyToken(StrUtil.EMPTY);
            userConfigDTO.setConfig(this.defaultConfig());
            return userConfigDTO;
        }
        userConfigDTO.setSysUserId(sysUserId);
        userConfigDTO.setStudyAppid(settingDO.getStudyAppid());
        userConfigDTO.setStudyToken(settingDO.getStudyToken());
        userConfigDTO.setConfig(JsonUtils.parseObject(settingDO.getConfigJson(), StudyRoomUserConfigBO.class));
        return userConfigDTO;
    }

    @Override
    public List<StudyRoomUserConfigDTO> listAllConfigs() {
        List<StudyRoomUserSettingDO> settingList = TenantHelper.ignore(() -> settingMapper.selectList());
        return settingList.stream()
                .map(settingDO -> {
                    StudyRoomUserConfigDTO userConfigDTO = new StudyRoomUserConfigDTO();
                    userConfigDTO.setSysUserId(settingDO.getSysUserId());
                    userConfigDTO.setTenantId(settingDO.getTenantId());
                    userConfigDTO.setStudyAppid(settingDO.getStudyAppid());
                    userConfigDTO.setStudyToken(settingDO.getStudyToken());
                    userConfigDTO.setConfig(JsonUtils.parseObject(settingDO.getConfigJson(), StudyRoomUserConfigBO.class));
                    return userConfigDTO;
                })
                .toList();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(Long sysUserId, StudyRoomUserSettingReqDTO req) {
        StudyRoomUserDetailClientRespDTO userDetail = userV3ClientService.userDetail(req.getStudyToken());
        if (userDetail == null) { throw new ServiceException("小程序 token 无效或已过期"); }

        StudyRoomUserConfigBO configBO = MapstructUtils.convert(req.getConfig(), StudyRoomUserConfigBO.class);

        StudyRoomUserSettingDO existDO = this.findBySysUserId(sysUserId);
        if (Objects.isNull(existDO)) {
            StudyRoomUserSettingDO settingDO = new StudyRoomUserSettingDO();
            settingDO.setSysUserId(sysUserId);
            settingDO.setStudyAppid(req.getStudyAppid());
            settingDO.setStudyToken(req.getStudyToken());
            settingDO.setConfigJson(JsonUtils.toJsonString(configBO));
            settingMapper.insert(settingDO);
        } else {
            existDO.setSysUserId(sysUserId);
            existDO.setStudyAppid(req.getStudyAppid());
            existDO.setStudyToken(req.getStudyToken());
            existDO.setConfigJson(JsonUtils.toJsonString(configBO));
            settingMapper.updateById(existDO);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStudyTokenAndStudyAppid(Long sysUserId, String studyToken, String studyAppid) {
        StudyRoomUserSettingDO existDO = this.findBySysUserId(sysUserId);
        if (Objects.isNull(existDO)) {
            StudyRoomUserSettingDO settingDO = new StudyRoomUserSettingDO();
            settingDO.setSysUserId(sysUserId);
            settingDO.setStudyAppid(studyAppid);
            settingDO.setStudyToken(studyToken);
            settingDO.setConfigJson(JsonUtils.toJsonString(this.defaultConfig()));
            settingMapper.insert(settingDO);
            return;
        }
        existDO.setStudyAppid(studyAppid);
        existDO.setStudyToken(studyToken);
        settingMapper.updateById(existDO);
    }

    private StudyRoomUserSettingDO findBySysUserId(Long sysUserId) {
        return settingMapper.selectOne(Wrappers.<StudyRoomUserSettingDO>lambdaQuery()
                .eq(StudyRoomUserSettingDO::getSysUserId, sysUserId));
    }

    /**
     * 构建默认用户配置。
     */
    private StudyRoomUserConfigBO defaultConfig() {
        StudyRoomUserConfigBO configBO = new StudyRoomUserConfigBO();
        configBO.setReleaseTime(LocalTime.of(20, 0, 0));
        configBO.setSignInEnable(StudyRoomAutoSignInEnableEnum.DISABLED.getValue());
        configBO.setSignOutEnable(StudyRoomAutoSignOutEnableEnum.DISABLED.getValue());
        return configBO;
    }
}
