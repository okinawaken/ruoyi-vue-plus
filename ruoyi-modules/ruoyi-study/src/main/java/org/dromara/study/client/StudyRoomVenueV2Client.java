package org.dromara.study.client;

import org.dromara.study.constant.StudyRoomApiConstants;
import org.dromara.study.model.dto.client.StudyRoomClientResult;
import org.dromara.study.model.dto.client.StudyRoomVenueClientRespDTO;
import com.dtflys.forest.annotation.Get;
import com.dtflys.forest.annotation.Query;
import com.dtflys.forest.annotation.Var;

/**
 * 门店域（显式用户上下文）：门店详情
 */
public interface StudyRoomVenueV2Client extends StudyRoomBaseClient {

    /**
     * 门店详情
     */
    @Get(url = "/mp/reserve/venue/detail")
    StudyRoomClientResult<StudyRoomVenueClientRespDTO> reserveVenueDetail(@Query(value = "venueId") Long venueId, @Var(value = StudyRoomApiConstants.Variable.SYS_USER_ID) Long sysUserId);

}
