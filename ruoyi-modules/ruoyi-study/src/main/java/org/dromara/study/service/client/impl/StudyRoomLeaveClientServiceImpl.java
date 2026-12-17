package org.dromara.study.service.client.impl;

import org.dromara.study.client.StudyRoomLeaveClient;
import org.dromara.study.model.dto.client.StudyRoomUserLeaveCancelClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserLeaveConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserLeaveEnterClientRespDTO;
import org.dromara.study.service.client.StudyRoomLeaveClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudyRoomLeaveClientServiceImpl implements StudyRoomLeaveClientService {

    private final StudyRoomLeaveClient leaveClient;

    @Override
    public StudyRoomUserLeaveEnterClientRespDTO userLeaveEnter(Long userPackageId) {
        return leaveClient.userLeaveEnter(userPackageId).getData();
    }

    @Override
    public Integer userLeaveConfirm(StudyRoomUserLeaveConfirmClientReqDTO form) {
        return leaveClient.userLeaveConfirm(form).getData();
    }

    @Override
    public Integer userLeaveCancel(StudyRoomUserLeaveCancelClientReqDTO form) {
        return leaveClient.userLeaveCancel(form).getData();
    }
}
