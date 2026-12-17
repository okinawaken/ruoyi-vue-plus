package org.dromara.study.service.client;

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

import java.util.List;

public interface StudyRoomSignClientService {

    /**
     * 签到首页。
     */
    StudyRoomIndexClientRespDTO studyIndex(StudyRoomIndexClientReqDTO form);

    /**
     * 签到选座座位图。
     */
    StudyRoomSignSeatListClientRespDTO studySeatList(StudyRoomSignSeatQueryClientReqDTO form);

    /**
     * 换座座位图。
     */
    StudyRoomSignSeatMapClientRespDTO studyChangeSeatList(StudyRoomChangeSeatClientReqDTO form);

    /**
     * 签退可选结算套餐。
     */
    List<StudyRoomSettlePackageClientRespDTO> studySettlePackageSelect(StudyRoomSettlePackageClientReqDTO form);

    /**
     * 是否可再签一个座位。
     */
    StudyRoomSignAnotherCheckClientRespDTO studySignAnotherCheck(Long venueId);

    /**
     * 签退。
     */
    StudyRoomSignOutClientRespDTO studySignOut(StudyRoomSignOutClientReqDTO form);

    /**
     * 签到选座确认。
     */
    StudyRoomSeatConfirmClientRespDTO studySeatConfirm(StudyRoomSeatConfirmClientReqDTO form);

    /**
     * 换座确认。
     */
    StudyRoomChangeSeatConfirmClientRespDTO studyChangeSeatConfirm(StudyRoomChangeSeatConfirmClientReqDTO form);

    /**
     * 进入签退结算。
     */
    StudyRoomSettlementClientRespDTO studySettlement(StudyRoomSettlementClientReqDTO form);

    /**
     * 确认签退结算套餐。
     */
    StudyRoomUserPackageConfirmClientRespDTO studyUserPackageConfirm(StudyRoomUserPackageConfirmClientReqDTO form);
}
