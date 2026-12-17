package org.dromara.study.service.client;

import org.dromara.study.model.dto.client.StudyRoomGuardListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomGuardOpenClientReqDTO;

public interface StudyRoomGuardClientService {

    /**
     * 门店门禁区域列表。
     */
    StudyRoomGuardListClientRespDTO guardSelect(Long venueId);

    /**
     * 门禁开门。
     */
    void guardOpen(StudyRoomGuardOpenClientReqDTO form);
}
