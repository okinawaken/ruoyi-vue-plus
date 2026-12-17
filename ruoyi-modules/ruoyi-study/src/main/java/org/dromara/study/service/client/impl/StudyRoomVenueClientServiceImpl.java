package org.dromara.study.service.client.impl;

import org.dromara.study.client.StudyRoomVenueClient;
import org.dromara.study.model.dto.client.StudyRoomVenueClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomVenueSelectClientRespDTO;
import org.dromara.study.service.client.StudyRoomVenueClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudyRoomVenueClientServiceImpl implements StudyRoomVenueClientService {

    private final StudyRoomVenueClient venueClient;

    @Override
    public StudyRoomVenueSelectClientRespDTO venueSelect(Double currentLng, Double currentLat) {
        return venueClient.venueSelect(currentLng, currentLat).getData();
    }

    @Override
    public StudyRoomVenueSelectClientRespDTO reserveVenueSelect() {
        return venueClient.reserveVenueSelect().getData();
    }

    @Override
    public StudyRoomVenueClientRespDTO reserveVenueDetail(Long venueId) {
        return venueClient.reserveVenueDetail(venueId).getData();
    }
}
