package org.dromara.study.client;

import org.dromara.study.model.dto.client.StudyRoomClientResult;
import org.dromara.study.model.dto.client.StudyRoomConsumeResultClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomDouYinVenueSelectClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomDouYinVerifyClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomReceiptConsumeClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomVenueSelectClientRespDTO;
import com.dtflys.forest.annotation.Get;
import com.dtflys.forest.annotation.JSONBody;
import com.dtflys.forest.annotation.Post;
import com.dtflys.forest.annotation.Query;

/**
 * 团购券核销域：美团、抖音。
 */
public interface StudyRoomVoucherClient extends StudyRoomBaseClient {

    /**
     * 美团团购券核销
     */
    @Post(url = "/mp/receipt/consume")
    StudyRoomClientResult<StudyRoomConsumeResultClientRespDTO> receiptConsume(@JSONBody StudyRoomReceiptConsumeClientReqDTO form);

    /**
     * 抖音券核销
     */
    @Post(url = "/mp/douYin/certificate/prepareAndVerify")
    StudyRoomClientResult<StudyRoomConsumeResultClientRespDTO> douYinVerify(@JSONBody StudyRoomDouYinVerifyClientReqDTO form);

    /**
     * 收银台门店列表（美团团购核销）
     */
    @Get(url = "/mp/receipt/venue/select")
    StudyRoomClientResult<StudyRoomVenueSelectClientRespDTO> receiptVenueSelect(@Query(value = "currentLng") Double currentLng, @Query(value = "currentLat") Double currentLat);

    /**
     * 抖音门店列表（比普通门店多 poiId / poiName）
     */
    @Get(url = "/mp/douYin/venue/select")
    StudyRoomClientResult<StudyRoomDouYinVenueSelectClientRespDTO> douYinVenueSelect(@Query(value = "currentLng") Double currentLng, @Query(value = "currentLat") Double currentLat);

}
