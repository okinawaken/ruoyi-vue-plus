package org.dromara.study.client;

import org.dromara.study.model.dto.client.StudyRoomClientResult;
import org.dromara.study.model.dto.client.StudyRoomConfigClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomNoticeClientRespDTO;
import com.dtflys.forest.annotation.Get;
import com.dtflys.forest.annotation.Query;

/**
 * 配置域：全局配置、公告
 */
public interface StudyRoomConfigClient extends StudyRoomBaseClient {

    /**
     * 小程序全局配置（含可提前预约天数、保留时长等）
     */
    @Get(url = "/mp/sys/config/data")
    StudyRoomClientResult<StudyRoomConfigClientRespDTO> sysConfig();

    /**
     * 公告栏。小程序传 {@code venueId=0} 表示不区分门店
     */
    @Get(url = "/mp/notice/board/info")
    StudyRoomClientResult<StudyRoomNoticeClientRespDTO> noticeBoard(@Query(value = "venueId") Long venueId);

}
