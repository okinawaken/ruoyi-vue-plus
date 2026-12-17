package org.dromara.study.controller.client;

import org.dromara.common.web.core.BaseController;
import org.dromara.study.model.dto.client.StudyRoomRepairClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomRepairListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomRepairSubmitClientReqDTO;
import org.dromara.study.domain.vo.StudyRoomRepairListVO;
import org.dromara.study.domain.vo.StudyRoomRepairVO;
import org.dromara.study.service.client.StudyRoomRepairClientService;
import org.dromara.common.core.utils.MapstructUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.dromara.common.core.domain.R;

@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/study/repair")
public class StudyRoomRepairClientController extends BaseController {

    private final StudyRoomRepairClientService repairClientService;

    /**
     * 提交报修
     */
    @PostMapping(value = "/submit")
    public R<Void> submitRepair(@RequestBody StudyRoomRepairSubmitClientReqDTO form) {
        repairClientService.submitRepair(form);
        return R.ok();
    }

    /**
     * 报修列表
     */
    @GetMapping(value = "/list")
    public R<StudyRoomRepairListVO> repairList() {
        StudyRoomRepairListClientRespDTO repairListDTO = repairClientService.repairList();
        StudyRoomRepairListVO repairListVO = MapstructUtils.convert(repairListDTO, StudyRoomRepairListVO.class);
        return R.ok(repairListVO);
    }

    /**
     * 报修详情
     */
    @GetMapping(value = "/detail/{id}")
    public R<StudyRoomRepairVO> repairDetail(@PathVariable(value = "id") Long id) {
        StudyRoomRepairClientRespDTO repairDTO = repairClientService.repairDetail(id);
        StudyRoomRepairVO repairVO = MapstructUtils.convert(repairDTO, StudyRoomRepairVO.class);
        return R.ok(repairVO);
    }
}
