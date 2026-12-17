package org.dromara.study.service.impl;

import org.dromara.common.core.exception.ServiceException;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.json.utils.JsonUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.study.domain.StudyRoomAutoReserveTaskDO;
import org.dromara.study.domain.StudyRoomAutoReserveTaskRecordDO;
import org.dromara.study.domain.bo.StudyRoomAutoReserveTaskRecordDetailBO;
import org.dromara.study.mapper.StudyRoomAutoReserveTaskMapper;
import org.dromara.study.mapper.StudyRoomAutoReserveTaskRecordMapper;
import org.dromara.study.model.dto.StudyRoomAutoReserveTaskRecordInfoDTO;
import org.dromara.study.model.query.StudyRoomAutoReserveTaskRecordQuery;
import org.dromara.study.service.StudyRoomAutoReserveTaskRecordService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

/**
 * 执行记录服务：任务归属单独落在 {@code task_id} 列，执行明细在 {@code detail_json}。
 */
@Service
@RequiredArgsConstructor
public class StudyRoomAutoReserveTaskRecordServiceImpl implements StudyRoomAutoReserveTaskRecordService {

    private final StudyRoomAutoReserveTaskRecordMapper recordMapper;
    private final StudyRoomAutoReserveTaskMapper taskMapper;

    @Override
    public TableDataInfo<StudyRoomAutoReserveTaskRecordInfoDTO> page(Long sysUserId, PageQuery pageQuery, StudyRoomAutoReserveTaskRecordQuery query) {
        List<Long> taskIds = this.listTaskIdsBySysUserId(sysUserId);
        if (taskIds.isEmpty()) {
            return TableDataInfo.build(pageQuery.build());
        }
        LambdaQueryWrapper<StudyRoomAutoReserveTaskRecordDO> wrapper = Wrappers.<StudyRoomAutoReserveTaskRecordDO>lambdaQuery()
                .in(StudyRoomAutoReserveTaskRecordDO::getTaskId, taskIds)
                .eq(Objects.nonNull(query.getTaskId()), StudyRoomAutoReserveTaskRecordDO::getTaskId, query.getTaskId())
                .eq(Objects.nonNull(query.getTargetDate()), StudyRoomAutoReserveTaskRecordDO::getTargetDate, query.getTargetDate())
                .eq(Objects.nonNull(query.getStatus()), StudyRoomAutoReserveTaskRecordDO::getStatus, query.getStatus())
                .orderByDesc(StudyRoomAutoReserveTaskRecordDO::getId);
        Page<StudyRoomAutoReserveTaskRecordInfoDTO> recordPage = recordMapper.selectVoPage(pageQuery.build(), wrapper, StudyRoomAutoReserveTaskRecordInfoDTO.class);
        recordPage.getRecords().forEach(dto -> this.fillDetail(dto, dto.getDetailJson()));
        return TableDataInfo.build(recordPage);
    }

    @Override
    public StudyRoomAutoReserveTaskRecordInfoDTO get(Long sysUserId, Long id) {
        List<Long> taskIds = this.listTaskIdsBySysUserId(sysUserId);
        if (taskIds.isEmpty()) {
            throw new ServiceException("任务记录不存在");
        }
        StudyRoomAutoReserveTaskRecordInfoDTO recordInfoDTO = recordMapper.selectVoOne(Wrappers.<StudyRoomAutoReserveTaskRecordDO>lambdaQuery()
                .eq(StudyRoomAutoReserveTaskRecordDO::getId, id)
                .in(StudyRoomAutoReserveTaskRecordDO::getTaskId, taskIds), StudyRoomAutoReserveTaskRecordInfoDTO.class);
        if (recordInfoDTO == null) {
            throw new ServiceException("任务记录不存在");
        }
        this.fillDetail(recordInfoDTO, recordInfoDTO.getDetailJson());
        return recordInfoDTO;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteByTaskIds(Long sysUserId, List<Long> taskIds) {
        if (taskIds == null || taskIds.isEmpty()) {
            return;
        }
        List<Long> ownedTaskIds = taskMapper.selectList(Wrappers.<StudyRoomAutoReserveTaskDO>lambdaQuery()
                        .select(StudyRoomAutoReserveTaskDO::getId)
                        .eq(StudyRoomAutoReserveTaskDO::getSysUserId, sysUserId)
                        .in(StudyRoomAutoReserveTaskDO::getId, taskIds))
                .stream().map(StudyRoomAutoReserveTaskDO::getId).toList();
        if (ownedTaskIds.isEmpty()) {
            return;
        }
        recordMapper.delete(Wrappers.<StudyRoomAutoReserveTaskRecordDO>lambdaQuery()
                .in(StudyRoomAutoReserveTaskRecordDO::getTaskId, ownedTaskIds));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveRecord(StudyRoomAutoReserveTaskRecordInfoDTO taskRecordDTO) {
        StudyRoomAutoReserveTaskRecordDetailBO detailBO = MapstructUtils.convert(taskRecordDTO, StudyRoomAutoReserveTaskRecordDetailBO.class);

        StudyRoomAutoReserveTaskRecordDO recordDO = new StudyRoomAutoReserveTaskRecordDO();
        recordDO.setTaskId(taskRecordDTO.getTaskId());
        recordDO.setTargetDate(taskRecordDTO.getTargetDate());
        recordDO.setStatus(taskRecordDTO.getStatus());
        recordDO.setDetailJson(JsonUtils.toJsonString(detailBO));
        recordMapper.insert(recordDO);
    }

    @Override
    public List<StudyRoomAutoReserveTaskRecordInfoDTO> listByTaskIdAndTargetDateAndStatus(Long taskId, LocalDate targetDate, Integer status) {
        List<StudyRoomAutoReserveTaskRecordInfoDTO> recordList = recordMapper.selectVoList(Wrappers.<StudyRoomAutoReserveTaskRecordDO>lambdaQuery()
                .eq(StudyRoomAutoReserveTaskRecordDO::getTaskId, taskId)
                .eq(StudyRoomAutoReserveTaskRecordDO::getTargetDate, targetDate)
                .eq(StudyRoomAutoReserveTaskRecordDO::getStatus, status), StudyRoomAutoReserveTaskRecordInfoDTO.class);
        recordList.forEach(dto -> this.fillDetail(dto, dto.getDetailJson()));
        return recordList;
    }

    private List<Long> listTaskIdsBySysUserId(Long sysUserId) {
        return taskMapper.selectList(Wrappers.<StudyRoomAutoReserveTaskDO>lambdaQuery()
                        .select(StudyRoomAutoReserveTaskDO::getId)
                        .eq(StudyRoomAutoReserveTaskDO::getSysUserId, sysUserId))
                .stream().map(StudyRoomAutoReserveTaskDO::getId).toList();
    }

    private void fillDetail(StudyRoomAutoReserveTaskRecordInfoDTO taskRecordDTO, String detailJson) {
        StudyRoomAutoReserveTaskRecordDetailBO detailBO = JsonUtils.parseObject(detailJson, StudyRoomAutoReserveTaskRecordDetailBO.class);
        if (Objects.nonNull(detailBO)) {
            taskRecordDTO.setSeatId(detailBO.getSeatId());
            taskRecordDTO.setSeatNumber(detailBO.getSeatNumber());
            taskRecordDTO.setTimeRange(detailBO.getTimeRange());
            taskRecordDTO.setUserReserveId(detailBO.getUserReserveId());
            taskRecordDTO.setFailMsg(detailBO.getFailMsg());
        }
    }
}
