package org.dromara.study.service.impl;

import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.service.UserService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.json.utils.JsonUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.study.domain.StudyRoomAutoReserveTaskDO;
import org.dromara.study.domain.bo.StudyRoomAutoReserveTaskConfigBO;
import org.dromara.study.enums.StudyRoomAutoReserveTaskEnableStatusEnum;
import org.dromara.study.enums.StudyRoomAutoReserveTriggerTypeEnum;
import org.dromara.study.mapper.StudyRoomAutoReserveTaskMapper;
import org.dromara.study.model.dto.StudyRoomAutoReserveTaskInfoDTO;
import org.dromara.study.model.dto.StudyRoomAutoReserveTaskReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserDetailClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomVenueClientRespDTO;
import org.dromara.study.model.event.StudyRoomAutoReserveExecuteEvent;
import org.dromara.study.model.query.StudyRoomAutoReserveTaskQuery;
import org.dromara.study.service.StudyRoomAutoReserveTaskRecordService;
import org.dromara.study.service.StudyRoomAutoReserveTaskService;
import org.dromara.study.service.client.StudyRoomUserClientService;
import org.dromara.study.service.client.StudyRoomVenueClientService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class StudyRoomAutoReserveTaskServiceImpl implements StudyRoomAutoReserveTaskService {

    private final StudyRoomAutoReserveTaskMapper taskMapper;
    private final StudyRoomAutoReserveTaskRecordService recordService;
    private final StudyRoomUserClientService userClientService;
    private final StudyRoomVenueClientService venueClientService;
    private final ApplicationEventPublisher eventPublisher;
    private final UserService userService;

    @Override
    public TableDataInfo<StudyRoomAutoReserveTaskInfoDTO> page(Long sysUserId, PageQuery pageQuery, StudyRoomAutoReserveTaskQuery query) {
        LambdaQueryWrapper<StudyRoomAutoReserveTaskDO> wrapper = Wrappers.<StudyRoomAutoReserveTaskDO>lambdaQuery()
                .eq(StudyRoomAutoReserveTaskDO::getSysUserId, sysUserId)
                .eq(Objects.nonNull(query.getStudyUserId()), StudyRoomAutoReserveTaskDO::getStudyUserId, query.getStudyUserId())
                .eq(Objects.nonNull(query.getVenueId()), StudyRoomAutoReserveTaskDO::getVenueId, query.getVenueId())
                .eq(Objects.nonNull(query.getEnableStatus()), StudyRoomAutoReserveTaskDO::getEnableStatus, query.getEnableStatus())
                .orderByDesc(StudyRoomAutoReserveTaskDO::getId);
        Page<StudyRoomAutoReserveTaskInfoDTO> taskPage = taskMapper.selectVoPage(pageQuery.build(), wrapper, StudyRoomAutoReserveTaskInfoDTO.class);
        taskPage.getRecords().forEach(dto -> this.fillTaskConfig(dto, dto.getTaskJson()));
        return TableDataInfo.build(taskPage);
    }

    @Override
    public StudyRoomAutoReserveTaskInfoDTO get(Long sysUserId, Long id) {
        StudyRoomAutoReserveTaskDO taskDo = this.getTaskDo(id, sysUserId);
        return this.toInfoDTO(taskDo);
    }

    @Override
    public StudyRoomAutoReserveTaskInfoDTO getById(Long id) {
        StudyRoomAutoReserveTaskDO taskDO = taskMapper.selectById(id);
        if (taskDO == null) { throw new ServiceException("任务不存在"); }
        return this.toInfoDTO(taskDO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long create(Long sysUserId, StudyRoomAutoReserveTaskReqDTO req) {
        StudyRoomVenueClientRespDTO venueClientRespDTO = venueClientService.reserveVenueDetail(req.getVenueId());
        if (venueClientRespDTO == null) { throw new ServiceException("未查询到门店数据"); }
        StudyRoomUserDetailClientRespDTO userDetailClientRespDTO = userClientService.userDetail();
        StudyRoomAutoReserveTaskConfigBO configBO = MapstructUtils.convert(req, StudyRoomAutoReserveTaskConfigBO.class);

        StudyRoomAutoReserveTaskDO taskDO = new StudyRoomAutoReserveTaskDO();
        taskDO.setSysUserId(sysUserId);
        taskDO.setSysUserName(userService.selectUserNameById(sysUserId));
        taskDO.setStudyUserId(Objects.nonNull(userDetailClientRespDTO) ? userDetailClientRespDTO.getId() : 0L);
        taskDO.setStudyUserName(Objects.nonNull(userDetailClientRespDTO) ? userDetailClientRespDTO.getUserName() : "");
        taskDO.setVenueId(req.getVenueId());
        taskDO.setVenueName(venueClientRespDTO.getVenueName());
        taskDO.setTaskJson(JsonUtils.toJsonString(configBO));
        taskDO.setEnableStatus(StudyRoomAutoReserveTaskEnableStatusEnum.ENABLED.getValue());
        taskMapper.insert(taskDO);
        return taskDO.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long sysUserId, List<Long> ids) {
        if (ids == null || ids.isEmpty()) { throw new ServiceException("任务 ID 不能为空"); }
        taskMapper.delete(Wrappers.<StudyRoomAutoReserveTaskDO>lambdaQuery()
                .eq(StudyRoomAutoReserveTaskDO::getSysUserId, sysUserId)
                .in(StudyRoomAutoReserveTaskDO::getId, ids));
        recordService.deleteByTaskIds(sysUserId, ids);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void pauseTask(Long sysUserId, Long taskId) {
        StudyRoomAutoReserveTaskDO task = this.getTaskDo(taskId, sysUserId);
        task.setEnableStatus(StudyRoomAutoReserveTaskEnableStatusEnum.PAUSED.getValue());
        taskMapper.updateById(task);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void resumeTask(Long sysUserId, Long taskId) {
        StudyRoomAutoReserveTaskDO task = this.getTaskDo(taskId, sysUserId);
        task.setEnableStatus(StudyRoomAutoReserveTaskEnableStatusEnum.ENABLED.getValue());
        taskMapper.updateById(task);
    }

    @Override
    public void executeTask(Long sysUserId, Long taskId) {
        StudyRoomAutoReserveTaskDO task = this.getTaskDo(taskId, sysUserId);
        if (!StudyRoomAutoReserveTaskEnableStatusEnum.isEnabled(task.getEnableStatus())) { throw new ServiceException("任务已暂停，请先恢复"); }
        eventPublisher.publishEvent(new StudyRoomAutoReserveExecuteEvent(task.getId(), StudyRoomAutoReserveTriggerTypeEnum.MANUAL.getValue(), TenantHelper.getTenantId()));
    }

    @Override
    public List<StudyRoomAutoReserveTaskInfoDTO> listEnabledTasks(Long sysUserId) {
        List<StudyRoomAutoReserveTaskInfoDTO> taskList = taskMapper.selectVoList(Wrappers.<StudyRoomAutoReserveTaskDO>lambdaQuery()
                .eq(StudyRoomAutoReserveTaskDO::getSysUserId, sysUserId)
                .eq(StudyRoomAutoReserveTaskDO::getEnableStatus, StudyRoomAutoReserveTaskEnableStatusEnum.ENABLED.getValue()), StudyRoomAutoReserveTaskInfoDTO.class);
        taskList.forEach(dto -> this.fillTaskConfig(dto, dto.getTaskJson()));
        return taskList;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void advanceLastMaxReserveDate(Long taskId, LocalDate targetDate) {
        StudyRoomAutoReserveTaskDO taskDO = taskMapper.selectById(taskId);
        if (Objects.nonNull(taskDO)) {
            LocalDate lastMaxReserveDate = taskDO.getLastMaxReserveDate();
            if (Objects.isNull(lastMaxReserveDate) || targetDate.isAfter(lastMaxReserveDate)) {
                taskDO.setLastMaxReserveDate(targetDate);
                taskMapper.updateById(taskDO);
            }
        }
    }

    private StudyRoomAutoReserveTaskDO getTaskDo(Long id, Long sysUserId) {
        StudyRoomAutoReserveTaskDO taskDO = taskMapper.selectOne(Wrappers.<StudyRoomAutoReserveTaskDO>lambdaQuery()
                .eq(StudyRoomAutoReserveTaskDO::getId, id)
                .eq(StudyRoomAutoReserveTaskDO::getSysUserId, sysUserId));
        if (taskDO == null) { throw new ServiceException("任务不存在"); }
        return taskDO;
    }

    private StudyRoomAutoReserveTaskInfoDTO toInfoDTO(StudyRoomAutoReserveTaskDO taskDO) {
        StudyRoomAutoReserveTaskInfoDTO taskInfoDTO = MapstructUtils.convert(taskDO, StudyRoomAutoReserveTaskInfoDTO.class);
        this.fillTaskConfig(taskInfoDTO, taskDO.getTaskJson());
        return taskInfoDTO;
    }

    private void fillTaskConfig(StudyRoomAutoReserveTaskInfoDTO taskInfoDTO, String taskJson) {
        StudyRoomAutoReserveTaskConfigBO configBO = JsonUtils.parseObject(taskJson, StudyRoomAutoReserveTaskConfigBO.class);
        if (Objects.nonNull(configBO)) {
            taskInfoDTO.setSeatId(configBO.getSeatId());
            taskInfoDTO.setSeatNumber(configBO.getSeatNumber());
            taskInfoDTO.setAreaId(configBO.getAreaId());
            taskInfoDTO.setAreaName(configBO.getAreaName());
            taskInfoDTO.setReserveStartTime(configBO.getReserveStartTime());
            taskInfoDTO.setReserveEndTime(configBO.getReserveEndTime());
            taskInfoDTO.setWeekDays(configBO.getWeekDays());
        }
    }
}
