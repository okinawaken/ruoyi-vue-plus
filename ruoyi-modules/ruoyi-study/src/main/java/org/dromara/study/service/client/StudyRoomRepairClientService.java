package org.dromara.study.service.client;

import org.dromara.study.model.dto.client.StudyRoomRepairClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomRepairListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomRepairSubmitClientReqDTO;

public interface StudyRoomRepairClientService {

    /**
     * 提交报修。
     */
    void submitRepair(StudyRoomRepairSubmitClientReqDTO form);

    /**
     * 报修列表。
     */
    StudyRoomRepairListClientRespDTO repairList();

    /**
     * 报修详情。
     */
    StudyRoomRepairClientRespDTO repairDetail(Long id);
}
