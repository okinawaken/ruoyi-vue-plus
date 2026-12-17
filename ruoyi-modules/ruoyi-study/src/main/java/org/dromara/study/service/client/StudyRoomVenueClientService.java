package org.dromara.study.service.client;

import org.dromara.study.model.dto.client.StudyRoomVenueClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomVenueSelectClientRespDTO;

public interface StudyRoomVenueClientService {

    /**
     * 按定位查询附近门店。
     */
    StudyRoomVenueSelectClientRespDTO venueSelect(Double currentLng, Double currentLat);

    /**
     * 预约可选门店列表。
     */
    StudyRoomVenueSelectClientRespDTO reserveVenueSelect();

    /**
     * 门店详情。
     */
    StudyRoomVenueClientRespDTO reserveVenueDetail(Long venueId);
}
