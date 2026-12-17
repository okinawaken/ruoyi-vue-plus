package org.dromara.study.controller;

import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.web.core.BaseController;
import org.dromara.study.model.dto.client.StudyRoomBindMobileClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomBindMobileClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomClientResult;
import org.dromara.study.domain.vo.StudyRoomBindMobileVO;
import org.dromara.study.service.StudyRoomAuthService;
import org.dromara.common.core.utils.MapstructUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 自习室登录授权域接口：头像授权、绑定手机号
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/study/auth")
public class StudyRoomAuthController extends BaseController {

    private final StudyRoomAuthService authService;

    /**
     * 绑定手机号：返回当前账号在凭证管理页选中的小程序 Token。需要登录，避免未鉴权泄露 Token。
     */
    @Log(title = "自习室登录授权", businessType = BusinessType.OTHER, isSaveRequestData = false, isSaveResponseData = false)
    @PostMapping(value = "/bind-mobile")
    public StudyRoomClientResult<StudyRoomBindMobileVO> bindMobile(@RequestBody StudyRoomBindMobileClientReqDTO form) {
        StudyRoomBindMobileClientRespDTO respDTO = authService.bindMobile(form);
        StudyRoomBindMobileVO vo = MapstructUtils.convert(respDTO, StudyRoomBindMobileVO.class);
        return StudyRoomClientResult.ok(vo);
    }
}
