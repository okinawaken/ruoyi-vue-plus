package org.dromara.study.model.dto.client;

import lombok.Data;

/**
 * 储物柜开锁（/mp/cabinetGrip/v2/wifi/open）
 */
@Data
public class StudyRoomCabinetWifiOpenClientReqDTO {

    /**
     * 柜格ID（我的柜格列表里的 gripId）（必填）
     */
    private Long gripId;

}
