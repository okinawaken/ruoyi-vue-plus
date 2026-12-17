package org.dromara.study.service.client;

import org.dromara.study.model.dto.client.StudyRoomConfigClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomNoticeClientRespDTO;

public interface StudyRoomConfigClientService {

    /**
     * 小程序全局配置。
     */
    StudyRoomConfigClientRespDTO sysConfig();

    /**
     * 公告栏。
     */
    StudyRoomNoticeClientRespDTO noticeBoard(Long venueId);
}
