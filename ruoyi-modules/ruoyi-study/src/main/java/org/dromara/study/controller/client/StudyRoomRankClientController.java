package org.dromara.study.controller.client;

import org.dromara.common.web.core.BaseController;
import org.dromara.study.model.dto.client.StudyRoomRankClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomRankClientRespDTO;
import org.dromara.study.domain.vo.StudyRoomRankVO;
import org.dromara.study.service.client.StudyRoomRankClientService;
import org.dromara.common.core.utils.MapstructUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.dromara.common.core.domain.R;

/**
 * 自习室排行榜域接口：学习时长排行榜
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/study/rank")
public class StudyRoomRankClientController extends BaseController {

    private final StudyRoomRankClientService rankClientService;

    /**
     * 学习排行榜
     */
    @PostMapping(value = "/index")
    public R<StudyRoomRankVO> studyRank(@RequestBody StudyRoomRankClientReqDTO form) {
        StudyRoomRankClientRespDTO rankDTO = rankClientService.studyRank(form);
        StudyRoomRankVO rankVO = MapstructUtils.convert(rankDTO, StudyRoomRankVO.class);
        return R.ok(rankVO);
    }
}
