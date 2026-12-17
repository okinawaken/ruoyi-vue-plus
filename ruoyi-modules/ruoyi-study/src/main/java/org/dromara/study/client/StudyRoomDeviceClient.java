package org.dromara.study.client;

import org.dromara.study.model.dto.client.StudyRoomClientResult;
import org.dromara.study.model.dto.client.StudyRoomEspLightTurnClientReqDTO;
import com.dtflys.forest.annotation.JSONBody;
import com.dtflys.forest.annotation.Post;

/**
 * 设备域：座位灯控
 */
public interface StudyRoomDeviceClient extends StudyRoomBaseClient {

    /**
     * 座位灯控（开灯 / 关灯）
     */
    @Post(url = "/mp/espLight/turn")
    StudyRoomClientResult<Void> espLightTurn(@JSONBody StudyRoomEspLightTurnClientReqDTO form);

}
