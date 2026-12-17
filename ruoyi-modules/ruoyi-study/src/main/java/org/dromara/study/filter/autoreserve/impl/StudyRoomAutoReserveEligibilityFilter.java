package org.dromara.study.filter.autoreserve.impl;

import org.dromara.common.core.exception.ServiceException;
import org.dromara.study.enums.StudyRoomAutoReserveFilterOrderEnum;
import org.dromara.study.enums.StudyRoomReserveStatusEnum;
import org.dromara.study.filter.FilterResultDTO;
import org.dromara.study.filter.autoreserve.StudyRoomAutoReserveFilter;
import org.dromara.study.model.context.StudyRoomAutoReserveContext;
import org.dromara.study.model.dto.StudyRoomAutoReserveTaskInfoDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveCheckClientRespDTO;
import org.dromara.study.service.client.StudyRoomReserveV2ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * 预约资格校验过滤器
 */
@Component
@RequiredArgsConstructor
public class StudyRoomAutoReserveEligibilityFilter implements StudyRoomAutoReserveFilter {

    private final StudyRoomReserveV2ClientService reserveV2ClientService;

    @Override
    public FilterResultDTO<?> doFilter(StudyRoomAutoReserveContext context) {
        StudyRoomAutoReserveTaskInfoDTO taskInfoDTO = context.getTaskInfoDTO();
        StudyRoomReserveCheckClientRespDTO reserveCheckClientRespDTO = reserveV2ClientService.reserveCheck(taskInfoDTO.getSysUserId());
        if (reserveCheckClientRespDTO == null) { throw new ServiceException("预约资格返回为空"); }

        if (!StudyRoomReserveStatusEnum.isCanReserve(reserveCheckClientRespDTO.getReserveState())) {
            return FilterResultDTO.fail("无预约资格");
        }
        return FilterResultDTO.success(reserveCheckClientRespDTO);
    }

    @Override
    public int getOrder() {
        return StudyRoomAutoReserveFilterOrderEnum.ELIGIBILITY.getValue();
    }
}
