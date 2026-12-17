package org.dromara.study.controller.client;

import org.dromara.common.web.core.BaseController;
import org.dromara.study.model.dto.client.StudyRoomGuardListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomGuardOpenClientReqDTO;
import org.dromara.study.domain.vo.StudyRoomGuardListVO;
import org.dromara.study.service.client.StudyRoomGuardClientService;
import org.dromara.common.core.utils.MapstructUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.dromara.common.core.domain.R;

/**
 * 自习室门禁域接口：门禁区域列表、开门
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/study/guard")
public class StudyRoomGuardClientController extends BaseController {

    private final StudyRoomGuardClientService guardClientService;

    /**
     * 门店门禁区域列表
     */
    @GetMapping(value = "/select")
    public R<StudyRoomGuardListVO> guardSelect(
            @RequestParam(value = "venueId") Long venueId) {
        StudyRoomGuardListClientRespDTO guardListDTO = guardClientService.guardSelect(venueId);
        StudyRoomGuardListVO guardListVO = MapstructUtils.convert(guardListDTO, StudyRoomGuardListVO.class);
        return R.ok(guardListVO);
    }

    /**
     * 门禁开门（服务端校验/记录）
     */
    @PostMapping(value = "/open")
    public R<Void> guardOpen(@Valid @RequestBody StudyRoomGuardOpenClientReqDTO form) {
        guardClientService.guardOpen(form);
        return R.ok();
    }

}
