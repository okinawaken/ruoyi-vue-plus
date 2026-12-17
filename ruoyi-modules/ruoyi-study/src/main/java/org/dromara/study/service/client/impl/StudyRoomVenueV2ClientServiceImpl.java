package org.dromara.study.service.client.impl;

import org.dromara.study.client.StudyRoomVenueV2Client;
import org.dromara.study.model.dto.client.StudyRoomVenueClientRespDTO;
import org.dromara.study.service.client.StudyRoomVenueV2ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 门店域（显式用户上下文）实现：仅依赖 v2 客户端。
 */
@Service
@RequiredArgsConstructor
public class StudyRoomVenueV2ClientServiceImpl implements StudyRoomVenueV2ClientService {

    private final StudyRoomVenueV2Client venueV2Client;

    @Override
    public StudyRoomVenueClientRespDTO reserveVenueDetail(Long sysUserId, Long venueId) {
        return venueV2Client.reserveVenueDetail(venueId, sysUserId).getData();
    }
}
