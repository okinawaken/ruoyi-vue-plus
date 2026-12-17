package org.dromara.study.model.context;

import org.dromara.study.model.dto.client.StudyRoomIndexClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomVenueClientRespDTO;
import lombok.Data;
import lombok.RequiredArgsConstructor;

/**
 * 自动签退执行上下文
 */
@Data
@RequiredArgsConstructor
public class StudyRoomAutoSignOutContext {

    /**
     * 系统用户 ID
     */
    private final Long sysUserId;

    /**
     * 签到首页响应
     */
    private StudyRoomIndexClientRespDTO indexClientRespDTO;

    /**
     * 所在门店
     */
    private StudyRoomVenueClientRespDTO venueClientRespDTO;
}
