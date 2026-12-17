package org.dromara.study.service.impl;

import org.dromara.common.core.exception.ServiceException;
import cn.hutool.core.util.StrUtil;
import org.dromara.study.constant.StudyRoomCacheConstants;
import org.dromara.study.enums.StudyRoomAutoReserveTaskRecordStatusEnum;
import org.dromara.study.filter.FilterResultDTO;
import org.dromara.study.filter.autoreserve.StudyRoomAutoReserveFilterChain;
import org.dromara.study.model.context.StudyRoomAutoReserveContext;
import org.dromara.study.model.dto.StudyRoomAutoReserveTaskInfoDTO;
import org.dromara.study.model.dto.StudyRoomAutoReserveTaskRecordInfoDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomReserveConfirmClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSeatClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomVenueClientRespDTO;
import org.dromara.study.service.StudyRoomAutoReserveExecutorService;
import org.dromara.study.service.StudyRoomAutoReserveTaskRecordService;
import org.dromara.study.service.StudyRoomAutoReserveTaskService;
import org.dromara.study.service.client.StudyRoomReserveV2ClientService;
import org.dromara.common.json.utils.JsonUtils;
import com.baomidou.lock.LockInfo;
import com.baomidou.lock.LockTemplate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Objects;

@Slf4j
@Service
@RequiredArgsConstructor
public class StudyRoomAutoReserveExecutorServiceImpl implements StudyRoomAutoReserveExecutorService {

    private final StudyRoomReserveV2ClientService reserveV2ClientService;
    private final StudyRoomAutoReserveTaskService taskService;
    private final StudyRoomAutoReserveTaskRecordService recordService;
    private final StudyRoomAutoReserveFilterChain filterChain;
    private final LockTemplate lockTemplate;

    @Override
    public void execute(Long taskId, Integer triggerType) {
        StudyRoomAutoReserveTaskInfoDTO taskInfoDTO = taskService.getById(taskId);

        String lockKey = StudyRoomCacheConstants.Lock.autoReserveExecute(taskId);
        LockInfo lockInfo = lockTemplate.lock(lockKey, -1L, 5000L);
        if (Objects.isNull(lockInfo)) {
            log.error("自动预约任务正在执行中，加锁失败，忽略，taskId={}，triggerType={}", taskId, triggerType);
            return;
        }

        StudyRoomAutoReserveContext context = new StudyRoomAutoReserveContext(taskInfoDTO, triggerType);

        try {
            FilterResultDTO<?> filterResultDTO = filterChain.doFilter(context);
            if (!filterResultDTO.isSuccess()) {
                log.info("自动预约任务被过滤，taskId={}，triggerType={}, context={}，过滤原因={}", taskId, triggerType, JsonUtils.toJsonString(context), filterResultDTO.getErrorMsg());
                StudyRoomAutoReserveTaskRecordInfoDTO taskRecordDTO = this.buildTaskRecordDTO(context, StudyRoomAutoReserveTaskRecordStatusEnum.SKIPPED, filterResultDTO.getErrorMsg());
                recordService.saveRecord(taskRecordDTO);
                return;
            }

            LocalDate targetDate = context.getTargetDate();
            StudyRoomVenueClientRespDTO venueRespDTO = context.getVenueClientRespDTO();
            StudyRoomSeatClientRespDTO seatRespDTO = context.getSeatClientRespDTO();

            StudyRoomReserveConfirmClientReqDTO reqDTO = new StudyRoomReserveConfirmClientReqDTO();
            reqDTO.setSeatId(seatRespDTO.getId());
            reqDTO.setReserveDateStr(targetDate);
            reqDTO.setReserveStartTimeStr(taskInfoDTO.getReserveStartTime());
            reqDTO.setReserveEndTimeStr(taskInfoDTO.getReserveEndTime());
            reqDTO.setCurrentLng(venueRespDTO.getVenueLng());
            reqDTO.setCurrentLat(venueRespDTO.getVenueLat());
            reqDTO.setReserveAnotherFlag(0);
            StudyRoomReserveConfirmClientRespDTO reserveConfirmClientRespDTO = reserveV2ClientService.reserveV2SeatConfirm(taskInfoDTO.getSysUserId(), reqDTO);
            if (reserveConfirmClientRespDTO == null) { throw new ServiceException("提交预约返回结果为空"); }
            context.setReserveConfirmClientRespDTO(reserveConfirmClientRespDTO);

            taskService.advanceLastMaxReserveDate(taskId, context.getTargetDate());
            StudyRoomAutoReserveTaskRecordInfoDTO taskRecordDTO = this.buildTaskRecordDTO(context, StudyRoomAutoReserveTaskRecordStatusEnum.SUCCESS, StrUtil.EMPTY);
            recordService.saveRecord(taskRecordDTO);
        } catch (Exception e) {
            log.error("自动预约任务执行失败，taskId={}，triggerType={}, context={}", taskId, triggerType, JsonUtils.toJsonString(context), e);
            StudyRoomAutoReserveTaskRecordInfoDTO taskRecordDTO = this.buildTaskRecordDTO(context, StudyRoomAutoReserveTaskRecordStatusEnum.FAILED, e.getMessage());
            recordService.saveRecord(taskRecordDTO);
        } finally {
            lockTemplate.releaseLock(lockInfo);
        }
    }

    /**
     * 构建执行记录响应对象。
     */
    private StudyRoomAutoReserveTaskRecordInfoDTO buildTaskRecordDTO(StudyRoomAutoReserveContext context, StudyRoomAutoReserveTaskRecordStatusEnum statusEnum, String errorMsg) {
        StudyRoomAutoReserveTaskRecordInfoDTO taskRecordDTO = new StudyRoomAutoReserveTaskRecordInfoDTO();
        taskRecordDTO.setTargetDate(context.getTargetDate());
        taskRecordDTO.setStatus(statusEnum.getValue());
        taskRecordDTO.setFailMsg(errorMsg);

        StudyRoomAutoReserveTaskInfoDTO taskInfoDTO = context.getTaskInfoDTO();
        if (Objects.nonNull(taskInfoDTO)) {
            taskRecordDTO.setTaskId(taskInfoDTO.getId());
            taskRecordDTO.setTimeRange(taskInfoDTO.getReserveStartTime() + "-" + taskInfoDTO.getReserveEndTime());
        }
        StudyRoomSeatClientRespDTO seatRespDTO = context.getSeatClientRespDTO();
        if (Objects.nonNull(seatRespDTO)) {
            taskRecordDTO.setSeatId(seatRespDTO.getId());
            taskRecordDTO.setSeatNumber(seatRespDTO.getSeatNumber());
        }
        StudyRoomReserveConfirmClientRespDTO confirmRespDTO = context.getReserveConfirmClientRespDTO();
        if (Objects.nonNull(confirmRespDTO)) {
            taskRecordDTO.setUserReserveId(confirmRespDTO.getId());
        }
        return taskRecordDTO;
    }
}
