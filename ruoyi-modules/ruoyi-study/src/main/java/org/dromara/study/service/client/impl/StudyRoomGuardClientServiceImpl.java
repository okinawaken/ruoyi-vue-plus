package org.dromara.study.service.client.impl;

import org.dromara.study.client.StudyRoomGuardClient;
import org.dromara.study.model.dto.client.StudyRoomGuardListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomGuardOpenClientReqDTO;
import org.dromara.study.service.client.StudyRoomGuardClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudyRoomGuardClientServiceImpl implements StudyRoomGuardClientService {

    private final StudyRoomGuardClient guardClient;

    @Override
    public StudyRoomGuardListClientRespDTO guardSelect(Long venueId) {
        return guardClient.guardSelect(venueId).getData();
    }

    @Override
    public void guardOpen(StudyRoomGuardOpenClientReqDTO form) {
        guardClient.guardOpen(form);
    }
}
