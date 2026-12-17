package org.dromara.study.filter.autosign.impl;

import org.dromara.common.core.exception.ServiceException;
import org.dromara.study.enums.StudyRoomAutoSignFilterOrderEnum;
import org.dromara.study.filter.FilterResultDTO;
import org.dromara.study.filter.autosign.StudyRoomAutoSignFilter;
import org.dromara.study.model.context.StudyRoomAutoSignContext;
import org.dromara.study.model.dto.client.StudyRoomUserReserveClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomVenueClientRespDTO;
import org.dromara.study.service.client.StudyRoomVenueV2ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * 按待签到预约的门店查详情并写入上下文；后续签到首页用该门店经纬度当定位。
 */
@Component
@RequiredArgsConstructor
public class StudyRoomAutoSignVenueFilter implements StudyRoomAutoSignFilter {

    private final StudyRoomVenueV2ClientService venueV2ClientService;

    @Override
    public int getOrder() {
        return StudyRoomAutoSignFilterOrderEnum.VENUE.getValue();
    }

    @Override
    public FilterResultDTO<?> doFilter(StudyRoomAutoSignContext context) {
        StudyRoomUserReserveClientRespDTO userReserveClientRespDTO = context.getReserveClientRespDTO();
        StudyRoomVenueClientRespDTO venueClientRespDTO = venueV2ClientService.reserveVenueDetail(context.getSysUserId(), userReserveClientRespDTO.getVenueId());
        if (venueClientRespDTO == null) { throw new ServiceException("门店信息返回为空"); }
        context.setVenueClientRespDTO(venueClientRespDTO);
        return FilterResultDTO.success(venueClientRespDTO);
    }
}
