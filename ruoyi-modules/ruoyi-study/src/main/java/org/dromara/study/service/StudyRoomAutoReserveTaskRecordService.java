package org.dromara.study.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.study.model.dto.StudyRoomAutoReserveTaskRecordInfoDTO;
import org.dromara.study.model.query.StudyRoomAutoReserveTaskRecordQuery;

import java.time.LocalDate;
import java.util.List;

/**
 * 自动预约执行记录服务。
 */
public interface StudyRoomAutoReserveTaskRecordService {

    /**
     * 分页查询，分页参数使用 { PageQuery}，结果返回 { TableDataInfo}。
     */
    TableDataInfo<StudyRoomAutoReserveTaskRecordInfoDTO> page(Long sysUserId, PageQuery pageQuery, StudyRoomAutoReserveTaskRecordQuery query);

    /**
     * 查询指定用户的执行记录详情。
     */
    StudyRoomAutoReserveTaskRecordInfoDTO get(Long sysUserId, Long id);

    /**
     * 批量删除指定用户任务的全部执行历史，供任务硬删时级联使用。
     */
    void deleteByTaskIds(Long sysUserId, List<Long> taskIds);

    /**
     * 写入一条执行记录。
     */
    void saveRecord(StudyRoomAutoReserveTaskRecordInfoDTO taskRecordDTO);

    /**
     * 查询任务在指定目标日期、指定状态的执行记录。
     */
    List<StudyRoomAutoReserveTaskRecordInfoDTO> listByTaskIdAndTargetDateAndStatus(Long taskId, LocalDate targetDate, Integer status);
}
