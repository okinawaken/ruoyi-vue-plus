package org.dromara.study.service.client.impl;

import org.dromara.study.client.StudyRoomRankClient;
import org.dromara.study.model.dto.client.StudyRoomRankClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomRankClientRespDTO;
import org.dromara.study.service.client.StudyRoomRankClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 排行榜域服务实现。
 */
@Service
@RequiredArgsConstructor
public class StudyRoomRankClientServiceImpl implements StudyRoomRankClientService {

    private final StudyRoomRankClient rankClient;

    @Override
    public StudyRoomRankClientRespDTO studyRank(StudyRoomRankClientReqDTO form) {
        return rankClient.studyRank(form).getData();
    }
}
