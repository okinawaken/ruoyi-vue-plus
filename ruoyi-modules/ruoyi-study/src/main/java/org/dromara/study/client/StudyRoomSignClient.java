package org.dromara.study.client;

import org.dromara.study.model.dto.client.StudyRoomChangeSeatClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomChangeSeatConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomChangeSeatConfirmClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomClientResult;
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
import com.dtflys.forest.annotation.Get;
import com.dtflys.forest.annotation.JSONBody;
import com.dtflys.forest.annotation.Post;
import com.dtflys.forest.annotation.Query;

import java.util.List;

/**
 * 签到域：签到、换座、签退、排行榜
 */
public interface StudyRoomSignClient extends StudyRoomBaseClient {

    /**
     * 签到首页：当前签到信息、附近门店、可选套餐
     */
    @Get(url = "/mp/study/index")
    StudyRoomClientResult<StudyRoomIndexClientRespDTO> studyIndex(@Query(value = "currentLng") Double currentLng, @Query(value = "currentLat") Double currentLat, @Query(value = "venueId") Long venueId, @Query(value = "bssid") String bssid, @Query(value = "ssid") String ssid);

    /**
     * 签到选座。该接口有两种响应：普通用户返回座位图（{@code code=200}），存在待签到预约的用户由上游直接完成签到，返回 {@code code=SV0001} + 「预约座位XXX签到成功！」文案（{@code data=1}），两种形态由 {@link StudyRoomSignSeatListClientRespDTO} 统一承接。
     */
    @Post(url = "/mp/study/seat/list")
    StudyRoomClientResult<StudyRoomSignSeatListClientRespDTO> studySeatList(@JSONBody StudyRoomSignSeatQueryClientReqDTO form);

    /**
     * 换座座位图
     */
    @Post(url = "/mp/study/change/seat/list")
    StudyRoomClientResult<StudyRoomSignSeatMapClientRespDTO> studyChangeSeatList(@JSONBody StudyRoomChangeSeatClientReqDTO form);

    /**
     * 签退可选结算套餐（实测 {@code data} 是数组）
     */
    @Post(url = "/mp/study/settlePackage/select")
    StudyRoomClientResult<List<StudyRoomSettlePackageClientRespDTO>> studySettlePackageSelect(@JSONBody StudyRoomSettlePackageClientReqDTO form);

    /**
     * 是否可再签一个座位
     */
    @Get(url = "/mp/study/signAnother/check")
    StudyRoomClientResult<StudyRoomSignAnotherCheckClientRespDTO> studySignAnotherCheck(@Query(value = "venueId") Long venueId);

    /**
     * 签退（扫码签退），返回结算结果
     */
    @Post(url = "/mp/study/signOut")
    StudyRoomClientResult<StudyRoomSignOutClientRespDTO> studySignOut(@JSONBody StudyRoomSignOutClientReqDTO form);

    /**
     * 签到选座确认（真正入座）。与 {@link #studySeatList} 配对使用：先取座位图选座，再调本接口落座。
     */
    @Post(url = "/mp/study/seat/confirm")
    StudyRoomClientResult<StudyRoomSeatConfirmClientRespDTO> studySeatConfirm(@JSONBody StudyRoomSeatConfirmClientReqDTO form);

    /**
     * 换座确认。与 {@link #studyChangeSeatList} 配对使用。未签到时调用会返回「还未签到，不能换座」。
     */
    @Post(url = "/mp/study/change/seat/confirm")
    StudyRoomClientResult<StudyRoomChangeSeatConfirmClientRespDTO> studyChangeSeatConfirm(@JSONBody StudyRoomChangeSeatConfirmClientReqDTO form);

    /**
     * 进入签退结算：返回结算明细 + 可选结算套餐
     */
    @Post(url = "/mp/study/settlement")
    StudyRoomClientResult<StudyRoomSettlementClientRespDTO> studySettlement(@JSONBody StudyRoomSettlementClientReqDTO form);

    /**
     * 确认签退结算套餐（选套餐扣费）
     */
    @Post(url = "/mp/study/userPackage/confirm")
    StudyRoomClientResult<StudyRoomUserPackageConfirmClientRespDTO> studyUserPackageConfirm(@JSONBody StudyRoomUserPackageConfirmClientReqDTO form);

}
