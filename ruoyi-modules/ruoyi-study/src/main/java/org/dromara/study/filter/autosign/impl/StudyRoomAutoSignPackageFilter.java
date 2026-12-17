package org.dromara.study.filter.autosign.impl;

import org.dromara.common.core.exception.ServiceException;
import org.dromara.study.enums.StudyRoomAutoSignFilterOrderEnum;
import org.dromara.study.filter.FilterResultDTO;
import org.dromara.study.filter.autosign.StudyRoomAutoSignFilter;
import org.dromara.study.model.context.StudyRoomAutoSignContext;
import org.dromara.study.model.dto.client.StudyRoomIndexClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomIndexClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserPackageClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserReserveClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomVenueClientRespDTO;
import org.dromara.study.service.client.StudyRoomSignV2ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Objects;

/**
 * 按待签到预约的门店查签到首页，取 {@code signInUserPackage.signInUserPackageId} 作为扣费套餐。
 */
@Component
@RequiredArgsConstructor
public class StudyRoomAutoSignPackageFilter implements StudyRoomAutoSignFilter {

    private final StudyRoomSignV2ClientService signV2ClientService;

    @Override
    public int getOrder() {
        return StudyRoomAutoSignFilterOrderEnum.SIGN_IN_PACKAGE.getValue();
    }

    @Override
    public FilterResultDTO<?> doFilter(StudyRoomAutoSignContext context) {
        StudyRoomUserReserveClientRespDTO reserveClientRespDTO = context.getReserveClientRespDTO();
        StudyRoomVenueClientRespDTO venueClientRespDTO = context.getVenueClientRespDTO();

        StudyRoomIndexClientReqDTO form = new StudyRoomIndexClientReqDTO();
        form.setCurrentLng(venueClientRespDTO.getVenueLng());
        form.setCurrentLat(venueClientRespDTO.getVenueLat());
        form.setVenueId(reserveClientRespDTO.getVenueId());
        StudyRoomIndexClientRespDTO indexClientRespDTO = signV2ClientService.studyIndex(context.getSysUserId(), form);
        if (indexClientRespDTO == null) { throw new ServiceException("签到首页返回为空"); }

        StudyRoomUserPackageClientRespDTO userPackageClientRespDTO = indexClientRespDTO.getSignInUserPackage();
        context.setUserPackageClientRespDTO(userPackageClientRespDTO);
        if (Objects.isNull(userPackageClientRespDTO)
                || Objects.isNull(userPackageClientRespDTO.getSignInUserPackageId())) {
            return FilterResultDTO.fail("未找到签到扣费套餐");
        }
        return FilterResultDTO.success(userPackageClientRespDTO);
    }
}
