package org.dromara.study.controller.client;

import org.dromara.common.web.core.BaseController;
import org.dromara.study.model.dto.client.StudyRoomEspLightTurnClientReqDTO;
import org.dromara.study.service.client.StudyRoomDeviceClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.dromara.common.core.domain.R;

/**
 * 自习室设备域接口：座位灯控
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/study/device")
public class StudyRoomDeviceClientController extends BaseController {

    private final StudyRoomDeviceClientService deviceClientService;

    /**
     * 座位灯控（开灯 / 关灯）
     */
    @PostMapping(value = "/esp-light/turn")
    public R<Void> espLightTurn(@Valid @RequestBody StudyRoomEspLightTurnClientReqDTO form) {
        deviceClientService.espLightTurn(form);
        return R.ok();
    }
}
