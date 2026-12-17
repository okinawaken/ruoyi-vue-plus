package org.dromara.study.filter.autoreserve.impl;

import cn.hutool.core.collection.CollUtil;
import org.dromara.study.enums.StudyRoomAutoReserveFilterOrderEnum;
import org.dromara.study.filter.FilterResultDTO;
import org.dromara.study.filter.autoreserve.StudyRoomAutoReserveFilter;
import org.dromara.study.model.context.StudyRoomAutoReserveContext;
import org.dromara.study.model.dto.StudyRoomAutoReserveTaskInfoDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

/**
 * 执行星期过滤器
 */
@Component
@RequiredArgsConstructor
public class StudyRoomAutoReserveWeekdayFilter implements StudyRoomAutoReserveFilter {

    @Override
    public int getOrder() {
        return StudyRoomAutoReserveFilterOrderEnum.WEEKDAY.getValue();
    }

    @Override
    public FilterResultDTO<?> doFilter(StudyRoomAutoReserveContext context) {
        LocalDate targetDate = context.getTargetDate();
        StudyRoomAutoReserveTaskInfoDTO taskInfoDTO = context.getTaskInfoDTO();
        if (!CollUtil.contains(taskInfoDTO.getWeekDays(), targetDate.getDayOfWeek().getValue())) {
            return FilterResultDTO.fail("目标日期不在执行计划内");
        }
        return FilterResultDTO.success(targetDate);
    }
}
