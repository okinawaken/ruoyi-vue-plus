package org.dromara.study.controller.client;

import org.dromara.common.web.core.BaseController;
import org.dromara.study.model.dto.client.StudyRoomConfigClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomNoticeClientRespDTO;
import org.dromara.study.domain.vo.StudyRoomConfigVO;
import org.dromara.study.domain.vo.StudyRoomNoticeVO;
import org.dromara.study.service.client.StudyRoomConfigClientService;
import org.dromara.common.core.utils.MapstructUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.dromara.common.core.domain.R;

@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/study/config")
public class StudyRoomConfigClientController extends BaseController {

    private final StudyRoomConfigClientService configClientService;

    /**
     * 小程序全局配置（含可提前预约天数、保留时长等）
     */
    @GetMapping(value = "/sys")
    public R<StudyRoomConfigVO> sysConfig() {
        StudyRoomConfigClientRespDTO configDTO = configClientService.sysConfig();
        StudyRoomConfigVO configVO = MapstructUtils.convert(configDTO, StudyRoomConfigVO.class);
        return R.ok(configVO);
    }

    /**
     * 公告栏
     */
    @GetMapping(value = "/notice")
    public R<StudyRoomNoticeVO> noticeBoard(
            @RequestParam(value = "venueId") Long venueId) {
        StudyRoomNoticeClientRespDTO noticeDTO = configClientService.noticeBoard(venueId);
        StudyRoomNoticeVO noticeVO = MapstructUtils.convert(noticeDTO, StudyRoomNoticeVO.class);
        return R.ok(noticeVO);
    }
}
