package org.dromara.study.service.client;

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

/**
 * 储物柜域服务：门店柜子 → 格口 → 定价 → 下单 → 支付 → 开锁 → 退租。
 */
public interface StudyRoomCabinetClientService {

    /**
     * 储物柜租赁订单。
     */
    StudyRoomCabinetLeaseOrderListClientRespDTO cabinetLeaseOrderList();

    /**
     * 储物柜租赁支付，返回支付参数。
     */
    StudyRoomWxPayParamClientRespDTO cabinetLeasePay(Long userId, Long leaseId);

    /**
     * 储物柜下单。
     */
    StudyRoomCabinetLeaseCommitClientRespDTO cabinetLeaseCommit(StudyRoomCabinetLeaseCommitClientReqDTO form);

    /**
     * 储物柜逾期支付，返回支付参数。
     */
    StudyRoomCabinetLeaseOverduePayClientRespDTO cabinetLeaseOverduePay(Long leaseId, String userCode);

    /**
     * 储物柜自动退租。
     */
    void cabinetLeaseAutoCheckout(Long lastLeaseId);

    /**
     * 储物柜开锁。
     */
    void cabinetWifiOpen(StudyRoomCabinetWifiOpenClientReqDTO form);

    /**
     * 门店的储物柜列表。
     */
    StudyRoomCabinetVenueListClientRespDTO cabinetVenueList(Long venueId);

    /**
     * 柜体的格口列表。
     */
    StudyRoomCabinetGridListClientRespDTO cabinetGridList(Integer cabinetId);

    /**
     * 我当前已租的柜格列表。
     */
    StudyRoomCabinetUserGridListClientRespDTO cabinetUserGridList(Long venueId);

    /**
     * 柜格定价。
     */
    StudyRoomCabinetGridPriceClientRespDTO cabinetGridPrice(Integer gridId);
}
