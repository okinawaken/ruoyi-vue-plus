package org.dromara.study.service.client.impl;

import org.dromara.study.client.StudyRoomSignClient;
import org.dromara.study.model.dto.client.StudyRoomChangeSeatClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomChangeSeatConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomChangeSeatConfirmClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomIndexClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomIndexClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSeatConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomSeatConfirmClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSettlePackageClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomSettlePackageClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSettlementClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomSettlementClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSignAnotherCheckClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSignOutClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomSignOutClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSignSeatListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSignSeatMapClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSignSeatQueryClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserPackageConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserPackageConfirmClientRespDTO;
import org.dromara.study.service.client.StudyRoomSignClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudyRoomSignClientServiceImpl implements StudyRoomSignClientService {

    private final StudyRoomSignClient signClient;

    @Override
    public StudyRoomIndexClientRespDTO studyIndex(StudyRoomIndexClientReqDTO form) {
        return signClient.studyIndex(form.getCurrentLng(), form.getCurrentLat(), form.getVenueId(), form.getBssid(), form.getSsid()).getData();
    }

    @Override
    public StudyRoomSignSeatListClientRespDTO studySeatList(StudyRoomSignSeatQueryClientReqDTO form) {
        return signClient.studySeatList(form).getData();
    }

    @Override
    public StudyRoomSignSeatMapClientRespDTO studyChangeSeatList(StudyRoomChangeSeatClientReqDTO form) {
        return signClient.studyChangeSeatList(form).getData();
    }

    @Override
    public List<StudyRoomSettlePackageClientRespDTO> studySettlePackageSelect(
            StudyRoomSettlePackageClientReqDTO form) {
        return signClient.studySettlePackageSelect(form).getData();
    }

    @Override
    public StudyRoomSignAnotherCheckClientRespDTO studySignAnotherCheck(Long venueId) {
        return signClient.studySignAnotherCheck(venueId).getData();
    }

    @Override
    public StudyRoomSignOutClientRespDTO studySignOut(StudyRoomSignOutClientReqDTO form) {
        return signClient.studySignOut(form).getData();
    }

    @Override
    public StudyRoomSeatConfirmClientRespDTO studySeatConfirm(StudyRoomSeatConfirmClientReqDTO form) {
        return signClient.studySeatConfirm(form).getData();
    }

    @Override
    public StudyRoomChangeSeatConfirmClientRespDTO studyChangeSeatConfirm(StudyRoomChangeSeatConfirmClientReqDTO form) {
        return signClient.studyChangeSeatConfirm(form).getData();
    }

    @Override
    public StudyRoomSettlementClientRespDTO studySettlement(StudyRoomSettlementClientReqDTO form) {
        return signClient.studySettlement(form).getData();
    }

    @Override
    public StudyRoomUserPackageConfirmClientRespDTO studyUserPackageConfirm(StudyRoomUserPackageConfirmClientReqDTO form) {
        return signClient.studyUserPackageConfirm(form).getData();
    }
}
