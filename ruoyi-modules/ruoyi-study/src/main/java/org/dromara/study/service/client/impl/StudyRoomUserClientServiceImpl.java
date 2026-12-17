package org.dromara.study.service.client.impl;

import org.dromara.study.client.StudyRoomUserClient;
import org.dromara.study.model.dto.client.StudyRoomUpdateUserInfoClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserDetailClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserFeeClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserIndexClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserSignListClientRespDTO;
import org.dromara.study.service.client.StudyRoomUserClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudyRoomUserClientServiceImpl implements StudyRoomUserClientService {

    private final StudyRoomUserClient userClient;

    @Override
    public StudyRoomUserIndexClientRespDTO userIndex() {
        return userClient.userIndex().getData();
    }

    @Override
    public StudyRoomUserDetailClientRespDTO userDetail() {
        return userClient.userDetail().getData();
    }

    @Override
    public StudyRoomUserFeeClientRespDTO userFee() {
        return userClient.userFee().getData();
    }

    @Override
    public Integer updateUserInfo(StudyRoomUpdateUserInfoClientReqDTO form) {
        return userClient.updateUserInfo(form).getData();
    }

    @Override
    public StudyRoomUserSignListClientRespDTO userSignList(Long id) {
        return userClient.userSignList(id).getData();
    }

    @Override
    public StudyRoomUserSignListClientRespDTO userSignListMore() {
        return userClient.userSignListMore().getData();
    }
}
