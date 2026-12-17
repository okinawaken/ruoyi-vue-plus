package org.dromara.study.filter.autoreserve.impl;

import org.dromara.common.core.exception.ServiceException;
import org.dromara.study.enums.StudyRoomAutoReserveFilterOrderEnum;
import org.dromara.study.enums.StudyRoomReserveStatusEnum;
import org.dromara.study.filter.FilterResultDTO;
import org.dromara.study.filter.autoreserve.StudyRoomAutoReserveFilter;
import org.dromara.study.model.context.StudyRoomAutoReserveContext;
import org.dromara.study.model.dto.StudyRoomAutoReserveTaskInfoDTO;
import org.dromara.study.model.dto.client.StudyRoomVenueClientRespDTO;
import org.dromara.study.service.client.StudyRoomVenueV2ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * 查门店详情并校验是否可预约，结果写入执行上下文。
 */
@Component
@RequiredArgsConstructor
public class StudyRoomAutoReserveVenueFilter implements StudyRoomAutoReserveFilter {

    private final StudyRoomVenueV2ClientService venueV2ClientService;

    @Override
    public int getOrder() {
        return StudyRoomAutoReserveFilterOrderEnum.VENUE.getValue();
    }

    @Override
    public FilterResultDTO<?> doFilter(StudyRoomAutoReserveContext context) {
        StudyRoomAutoReserveTaskInfoDTO taskInfoDTO = context.getTaskInfoDTO();
        StudyRoomVenueClientRespDTO venueClientRespDTO = venueV2ClientService.reserveVenueDetail(taskInfoDTO.getSysUserId(), taskInfoDTO.getVenueId());
        if (venueClientRespDTO == null) { throw new ServiceException("门店数据返回为空"); }
        context.setVenueClientRespDTO(venueClientRespDTO);
        if (!StudyRoomReserveStatusEnum.isCanReserve(venueClientRespDTO.getVenueReserveState())) {
            return FilterResultDTO.fail("门店当前不可预约");
        }
        return FilterResultDTO.success(venueClientRespDTO);
    }
}
