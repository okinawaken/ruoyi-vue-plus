package org.dromara.study.service.client.impl;

import org.dromara.study.client.StudyRoomRepairClient;
import org.dromara.study.model.dto.client.StudyRoomRepairClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomRepairListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomRepairSubmitClientReqDTO;
import org.dromara.study.service.client.StudyRoomRepairClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudyRoomRepairClientServiceImpl implements StudyRoomRepairClientService {

    private final StudyRoomRepairClient repairClient;

    @Override
    public void submitRepair(StudyRoomRepairSubmitClientReqDTO form) {
        repairClient.submitRepair(form);
    }

    @Override
    public StudyRoomRepairListClientRespDTO repairList() {
        return repairClient.repairList().getData();
    }

    @Override
    public StudyRoomRepairClientRespDTO repairDetail(Long id) {
        return repairClient.repairDetail(id).getData();
    }
}
