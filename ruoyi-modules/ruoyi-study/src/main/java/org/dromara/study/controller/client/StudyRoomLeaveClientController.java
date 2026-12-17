package org.dromara.study.controller.client;

import org.dromara.common.web.core.BaseController;
import org.dromara.study.model.dto.client.StudyRoomUserLeaveCancelClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserLeaveConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserLeaveEnterClientRespDTO;
import org.dromara.study.domain.vo.StudyRoomUserLeaveEnterVO;
import org.dromara.study.service.client.StudyRoomLeaveClientService;
import org.dromara.common.core.utils.MapstructUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.dromara.common.core.domain.R;

@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/study/leave")
public class StudyRoomLeaveClientController extends BaseController {

    private final StudyRoomLeaveClientService leaveClientService;

    /**
     * 进入请假页（校验可请假套餐）
     */
    @GetMapping(value = "/enter")
    public R<StudyRoomUserLeaveEnterVO> userLeaveEnter(@RequestParam(value = "userPackageId") Long userPackageId) {
        StudyRoomUserLeaveEnterClientRespDTO leaveEnterDTO = leaveClientService.userLeaveEnter(userPackageId);
        StudyRoomUserLeaveEnterVO leaveEnterVO = MapstructUtils.convert(leaveEnterDTO, StudyRoomUserLeaveEnterVO.class);
        return R.ok(leaveEnterVO);
    }

    /**
     * 确认请假
     */
    @PostMapping(value = "/confirm")
    public R<Integer> userLeaveConfirm(@RequestBody StudyRoomUserLeaveConfirmClientReqDTO form) {
        Integer result = leaveClientService.userLeaveConfirm(form);
        return R.ok(result);
    }

    /**
     * 取消请假
     */
    @PostMapping(value = "/cancel")
    public R<Integer> userLeaveCancel(@RequestBody StudyRoomUserLeaveCancelClientReqDTO form) {
        Integer result = leaveClientService.userLeaveCancel(form);
        return R.ok(result);
    }
}
