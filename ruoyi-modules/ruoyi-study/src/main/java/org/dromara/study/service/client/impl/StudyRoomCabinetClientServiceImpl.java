package org.dromara.study.service.client.impl;

import org.dromara.study.client.StudyRoomCabinetClient;
import org.dromara.study.model.dto.client.StudyRoomCabinetGridListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomCabinetGridPriceClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomCabinetLeaseCommitClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomCabinetLeaseCommitClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomCabinetLeaseOrderListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomCabinetLeaseOverduePayClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomCabinetUserGridListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomCabinetVenueListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomCabinetWifiOpenClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomWxPayParamClientRespDTO;
import org.dromara.study.service.client.StudyRoomCabinetClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 储物柜域服务实现。
 */
@Service
@RequiredArgsConstructor
public class StudyRoomCabinetClientServiceImpl implements StudyRoomCabinetClientService {

    private final StudyRoomCabinetClient cabinetClient;

    @Override
    public StudyRoomCabinetLeaseOrderListClientRespDTO cabinetLeaseOrderList() {
        return cabinetClient.cabinetLeaseOrderList().getData();
    }

    @Override
    public StudyRoomWxPayParamClientRespDTO cabinetLeasePay(Long userId, Long leaseId) {
        return cabinetClient.cabinetLeasePay(leaseId, userId).getData();
    }

    @Override
    public StudyRoomCabinetLeaseCommitClientRespDTO cabinetLeaseCommit(StudyRoomCabinetLeaseCommitClientReqDTO form) {
        return cabinetClient.cabinetLeaseCommit(form).getData();
    }

    @Override
    public StudyRoomCabinetLeaseOverduePayClientRespDTO cabinetLeaseOverduePay(Long leaseId, String userCode) {
        return cabinetClient.cabinetLeaseOverduePay(leaseId, userCode).getData();
    }

    @Override
    public void cabinetLeaseAutoCheckout(Long lastLeaseId) {
        cabinetClient.cabinetLeaseAutoCheckout(lastLeaseId);
    }

    @Override
    public void cabinetWifiOpen(StudyRoomCabinetWifiOpenClientReqDTO form) {
        cabinetClient.cabinetWifiOpen(form);
    }

    @Override
    public StudyRoomCabinetVenueListClientRespDTO cabinetVenueList(Long venueId) {
        return cabinetClient.cabinetVenueList(venueId).getData();
    }

    @Override
    public StudyRoomCabinetGridListClientRespDTO cabinetGridList(Integer cabinetId) {
        return cabinetClient.cabinetGridList(cabinetId).getData();
    }

    @Override
    public StudyRoomCabinetUserGridListClientRespDTO cabinetUserGridList(Long venueId) {
        return cabinetClient.cabinetUserGridList(venueId).getData();
    }

    @Override
    public StudyRoomCabinetGridPriceClientRespDTO cabinetGridPrice(Integer gridId) {
        return cabinetClient.cabinetGridPrice(gridId).getData();
    }
}
