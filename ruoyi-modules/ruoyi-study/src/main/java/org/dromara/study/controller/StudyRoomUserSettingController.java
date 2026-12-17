package org.dromara.study.controller;

import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.study.enums.StudyRoomAppidEnum;
import org.dromara.study.model.dto.StudyRoomUserConfigDTO;
import org.dromara.study.model.dto.StudyRoomUserSettingReqDTO;
import org.dromara.study.domain.vo.StudyRoomAppidOptionVO;
import org.dromara.study.domain.vo.StudyRoomUserConfigVO;
import org.dromara.study.service.StudyRoomUserSettingService;
import org.dromara.common.core.utils.MapstructUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.dromara.common.core.domain.R;

import java.util.Arrays;
import java.util.List;

/**
 * 用户设置 API（小程序 token、放号时刻、自动开关），以系统用户 ID 作为资源 ID，未落库的用户读默认值。
 */
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/study/user-setting")
public class StudyRoomUserSettingController extends BaseController {

    private final StudyRoomUserSettingService settingService;

    /**
     * 小程序 appid 下拉选项，前端据此渲染固定列表。
     */
    @GetMapping(value = "/appid-options")
    public R<List<StudyRoomAppidOptionVO>> appidOptions() {
        List<StudyRoomAppidOptionVO> options = Arrays.stream(StudyRoomAppidEnum.values())
                .map(appidEnum -> new StudyRoomAppidOptionVO(appidEnum.getValue(), appidEnum.getDescription()))
                .toList();
        return R.ok(options);
    }

    /**
     * 查询当前登录用户的设置，字面量 {@code /me} 优先于 {@code /{id}} 匹配。
     */
    @GetMapping(value = "/me")
    public R<StudyRoomUserConfigVO> me() {
        Long currentUid = LoginHelper.getUserId();
        StudyRoomUserConfigDTO userConfigDTO = settingService.get(currentUid);
        StudyRoomUserConfigVO userConfigVO = MapstructUtils.convert(userConfigDTO, StudyRoomUserConfigVO.class);
        return R.ok(userConfigVO);
    }

    /**
     * 修改当前登录用户的设置。
     */
    @Log(title = "自习室用户设置", businessType = BusinessType.UPDATE, isSaveRequestData = false, isSaveResponseData = false)
    @PutMapping(value = "/me")
    public R<Void> updateMe(@Valid @RequestBody StudyRoomUserSettingReqDTO req) {
        Long currentUid = LoginHelper.getUserId();
        settingService.update(currentUid, req);
        return R.ok();
    }
}
