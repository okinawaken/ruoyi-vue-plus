package org.dromara.study.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.study.model.dto.StudyRoomAutoReserveTaskInfoDTO;
import org.dromara.study.model.dto.StudyRoomAutoReserveTaskReqDTO;
import org.dromara.study.model.query.StudyRoomAutoReserveTaskQuery;

import java.time.LocalDate;
import java.util.List;

/**
 * 自动预约任务服务。
 */
public interface StudyRoomAutoReserveTaskService {

    /**
     * 分页查询，分页参数使用 { PageQuery}，结果返回 { TableDataInfo}。
     */
    TableDataInfo<StudyRoomAutoReserveTaskInfoDTO> page(Long sysUserId, PageQuery pageQuery, StudyRoomAutoReserveTaskQuery query);

    /**
     * 查询指定用户的任务详情。
     */
    StudyRoomAutoReserveTaskInfoDTO get(Long sysUserId, Long id);

    /**
     * 按主键查询任务详情，供执行器等无登录上下文的内部流程使用，不做归属校验。
     */
    StudyRoomAutoReserveTaskInfoDTO getById(Long id);

    /**
     * 创建任务。
     */
    Long create(Long sysUserId, StudyRoomAutoReserveTaskReqDTO req);

    /**
     * 删除任务（级联删除执行记录）。
     */
    void delete(Long sysUserId, List<Long> ids);

    /**
     * 暂停任务。
     */
    void pauseTask(Long sysUserId, Long taskId);

    /**
     * 恢复任务。
     */
    void resumeTask(Long sysUserId, Long taskId);

    /**
     * 手动执行一次。
     */
    void executeTask(Long sysUserId, Long taskId);

    /**
     * 查询指定用户启用中的任务。
     */
    List<StudyRoomAutoReserveTaskInfoDTO> listEnabledTasks(Long sysUserId);

    /**
     * 条件推进放号基线日期。
     */
    void advanceLastMaxReserveDate(Long taskId, LocalDate targetDate);
}
