package org.dromara.study.model.context;

import org.dromara.study.model.dto.client.StudyRoomUserPackageClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserReserveClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomVenueClientRespDTO;
import lombok.Data;
import lombok.RequiredArgsConstructor;

/**
 * 自动签到执行上下文
 */
@Data
@RequiredArgsConstructor
public class StudyRoomAutoSignContext {

    /**
     * 系统用户 ID
     */
    private final Long sysUserId;

    /**
     * 待签到预约
     */
    private StudyRoomUserReserveClientRespDTO reserveClientRespDTO;

    /**
     * 签到门店
     */
    private StudyRoomVenueClientRespDTO venueClientRespDTO;

    /**
     * 签到扣费套餐
     */
    private StudyRoomUserPackageClientRespDTO userPackageClientRespDTO;
}
