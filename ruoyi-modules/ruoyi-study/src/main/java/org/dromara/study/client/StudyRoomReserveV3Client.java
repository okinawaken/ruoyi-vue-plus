package org.dromara.study.client;

import org.dromara.study.constant.StudyRoomApiConstants;
import org.dromara.study.model.dto.client.StudyRoomClientResult;
import org.dromara.study.model.dto.client.StudyRoomUserReserveListClientRespDTO;
import com.dtflys.forest.annotation.Get;
import com.dtflys.forest.annotation.Header;

/**
 * 预约域：我的预约（显式 token 上下文）
 */
public interface StudyRoomReserveV3Client extends StudyRoomBaseClient {

    /**
     * 我的预约列表（一次性返回全部，无分页）
     */
    @Get(url = "/mp/user/userReserve/list")
    StudyRoomClientResult<StudyRoomUserReserveListClientRespDTO> userReserveList(@Header(value = StudyRoomApiConstants.Header.HEADER_TOKEN) String token);
}
