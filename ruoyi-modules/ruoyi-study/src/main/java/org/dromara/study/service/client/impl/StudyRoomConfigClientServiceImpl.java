package org.dromara.study.service.client.impl;

import org.dromara.study.client.StudyRoomConfigClient;
import org.dromara.study.model.dto.client.StudyRoomConfigClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomNoticeClientRespDTO;
import org.dromara.study.service.client.StudyRoomConfigClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudyRoomConfigClientServiceImpl implements StudyRoomConfigClientService {

    private final StudyRoomConfigClient configClient;

    @Override
    public StudyRoomConfigClientRespDTO sysConfig() {
        return configClient.sysConfig().getData();
    }

    @Override
    public StudyRoomNoticeClientRespDTO noticeBoard(Long venueId) {
        return configClient.noticeBoard(venueId).getData();
    }
}
