package org.dromara.study.service.client;

import org.dromara.study.model.dto.client.StudyRoomRankClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomRankClientRespDTO;

/**
 * 排行榜域服务：学习时长排行榜。
 */
public interface StudyRoomRankClientService {

    /**
     * 学习排行榜。
     */
    StudyRoomRankClientRespDTO studyRank(StudyRoomRankClientReqDTO form);
}
