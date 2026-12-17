package org.dromara.study.service.client.impl;

import org.dromara.study.client.StudyRoomSignV2Client;
import org.dromara.study.model.dto.client.StudyRoomIndexClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomIndexClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSignOutClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomSignOutClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSignSeatListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSignSeatQueryClientReqDTO;
import org.dromara.study.service.client.StudyRoomSignV2ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 签到域（显式用户上下文）实现：仅依赖 v2 客户端。
 */
@Service
@RequiredArgsConstructor
public class StudyRoomSignV2ClientServiceImpl implements StudyRoomSignV2ClientService {

    private final StudyRoomSignV2Client signV2Client;

    @Override
    public StudyRoomIndexClientRespDTO studyIndex(Long sysUserId, StudyRoomIndexClientReqDTO form) {
        return signV2Client.studyIndex(form.getCurrentLng(), form.getCurrentLat(), form.getVenueId(), form.getBssid(), form.getSsid(), sysUserId).getData();
    }

    @Override
    public StudyRoomSignSeatListClientRespDTO studySeatList(Long sysUserId, StudyRoomSignSeatQueryClientReqDTO form) {
        return signV2Client.studySeatList(form, sysUserId).getData();
    }

    @Override
    public StudyRoomSignOutClientRespDTO studySignOut(Long sysUserId, StudyRoomSignOutClientReqDTO form) {
        return signV2Client.studySignOut(form, sysUserId).getData();
    }
}
