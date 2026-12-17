package org.dromara.study.filter.autosignout.impl;

import org.dromara.common.core.exception.ServiceException;
import org.dromara.study.enums.StudyRoomAutoSignOutFilterOrderEnum;
import org.dromara.study.filter.FilterResultDTO;
import org.dromara.study.filter.autosignout.StudyRoomAutoSignOutFilter;
import org.dromara.study.model.context.StudyRoomAutoSignOutContext;
import org.dromara.study.model.dto.client.StudyRoomIndexClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomVenueClientRespDTO;
import org.dromara.study.service.client.StudyRoomVenueV2ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * 门店坐标解析过滤器
 */
@Component
@RequiredArgsConstructor
public class StudyRoomAutoSignOutVenueFilter implements StudyRoomAutoSignOutFilter {

    private final StudyRoomVenueV2ClientService venueV2ClientService;

    @Override
    public int getOrder() {
        return StudyRoomAutoSignOutFilterOrderEnum.VENUE.getValue();
    }

    @Override
    public FilterResultDTO<?> doFilter(StudyRoomAutoSignOutContext context) {
        StudyRoomIndexClientRespDTO indexClientRespDTO = context.getIndexClientRespDTO();
        StudyRoomVenueClientRespDTO venueClientRespDTO = venueV2ClientService.reserveVenueDetail(context.getSysUserId(), indexClientRespDTO.getUserSign().getVenueId());
        if (venueClientRespDTO == null) { throw new ServiceException("门店信息返回为空"); }
        context.setVenueClientRespDTO(venueClientRespDTO);
        return FilterResultDTO.success(venueClientRespDTO);
    }
}
