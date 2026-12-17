package org.dromara.study.filter.autosign.impl;

import org.dromara.common.core.exception.ServiceException;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import org.dromara.study.enums.StudyRoomAutoSignFilterOrderEnum;
import org.dromara.study.enums.StudyRoomUserReserveStatusEnum;
import org.dromara.study.filter.FilterResultDTO;
import org.dromara.study.filter.autosign.StudyRoomAutoSignFilter;
import org.dromara.study.model.context.StudyRoomAutoSignContext;
import org.dromara.study.model.dto.client.StudyRoomUserReserveClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserReserveListClientRespDTO;
import org.dromara.study.service.client.StudyRoomReserveV2ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

/**
 * 待签到预约查询过滤器
 */
@Component
@RequiredArgsConstructor
public class StudyRoomAutoSignPendingReserveFilter implements StudyRoomAutoSignFilter {

    private final StudyRoomReserveV2ClientService reserveV2ClientService;

    @Override
    public int getOrder() {
        return StudyRoomAutoSignFilterOrderEnum.PENDING_RESERVE.getValue();
    }

    @Override
    public FilterResultDTO<?> doFilter(StudyRoomAutoSignContext context) {
        StudyRoomUserReserveClientRespDTO userReserveClientRespDTO = this.findPendingReserve(context.getSysUserId());
        context.setReserveClientRespDTO(userReserveClientRespDTO);
        if (Objects.isNull(userReserveClientRespDTO)) {
            return FilterResultDTO.fail("当前无待签到预约");
        }
        return FilterResultDTO.success(userReserveClientRespDTO);
    }

    private StudyRoomUserReserveClientRespDTO findPendingReserve(Long sysUserId) {
        StudyRoomUserReserveListClientRespDTO userReserveListClientRespDTO = reserveV2ClientService.userReserveList(sysUserId);
        if (userReserveListClientRespDTO == null) { throw new ServiceException("我的预约返回为空"); }
        return CollUtil.emptyIfNull(userReserveListClientRespDTO.getList()).stream()
                .filter(reserve -> Objects.equals(reserve.getReserveStatusDesc(), StudyRoomUserReserveStatusEnum.PENDING_SIGN.getValue()))
                .filter(reserve -> Objects.equals(reserve.getReserveDateStr(), LocalDate.now()))
                .filter(reserve -> {
                    LocalTime currentTime = LocalTime.now();
                    String[] reserveTimeStrArray = StrUtil.splitToArray(reserve.getReserveTimeStr(), '-');
                    LocalTime beginTime = LocalTime.parse(reserveTimeStrArray[0]);
                    LocalTime endTime = LocalTime.parse(reserveTimeStrArray[1]);
                    return !currentTime.isBefore(beginTime) && !currentTime.isAfter(endTime);
                })
                .findFirst()
                .orElse(null);
    }
}
