package org.dromara.study.controller;

import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.study.model.dto.StudyRoomAutoReserveTaskInfoDTO;
import org.dromara.study.model.dto.StudyRoomAutoReserveTaskReqDTO;
import org.dromara.study.model.query.StudyRoomAutoReserveTaskQuery;
import org.dromara.study.domain.vo.StudyRoomAutoReserveTaskInfoVO;
import org.dromara.study.service.StudyRoomAutoReserveTaskService;
import org.dromara.common.core.utils.MapstructUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.dromara.common.core.domain.R;

import java.util.List;

@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/study/auto-reserve/task")
public class StudyRoomAutoReserveTaskController extends BaseController {

    private final StudyRoomAutoReserveTaskService taskService;

    /**
     * 分页查询任务列表。
     */
    @GetMapping
    public TableDataInfo<StudyRoomAutoReserveTaskInfoVO> page(PageQuery pageQuery, StudyRoomAutoReserveTaskQuery query) {
        Long currentUid = LoginHelper.getUserId();
        TableDataInfo<StudyRoomAutoReserveTaskInfoDTO> taskPage = taskService.page(currentUid, pageQuery, query);
        return new TableDataInfo<>(MapstructUtils.convert(taskPage.getRows(), StudyRoomAutoReserveTaskInfoVO.class), taskPage.getTotal());
    }

    /**
     * 查询任务详情。
     */
    @GetMapping(value = "/{id}")
    public R<StudyRoomAutoReserveTaskInfoVO> get(@PathVariable(value = "id") Long id) {
        Long currentUid = LoginHelper.getUserId();
        StudyRoomAutoReserveTaskInfoDTO taskInfoDTO = taskService.get(currentUid, id);
        StudyRoomAutoReserveTaskInfoVO taskInfoVO = MapstructUtils.convert(taskInfoDTO, StudyRoomAutoReserveTaskInfoVO.class);
        return R.ok(taskInfoVO);
    }

    /**
     * 创建任务。
     */
    @Log(title = "自动预约任务", businessType = BusinessType.INSERT)
    @PostMapping
    public R<Long> create(@Valid @RequestBody StudyRoomAutoReserveTaskReqDTO req) {
        Long currentUid = LoginHelper.getUserId();
        Long taskId = taskService.create(currentUid, req);
        return R.ok(taskId);
    }

    /**
     * 删除任务。
     */
    @Log(title = "自动预约任务", businessType = BusinessType.DELETE)
    @DeleteMapping
    public R<Void> delete(@RequestBody List<Long> ids) {
        Long currentUid = LoginHelper.getUserId();
        taskService.delete(currentUid, ids);
        return R.ok();
    }

    /**
     * 暂停任务。
     */
    @Log(title = "自动预约任务", businessType = BusinessType.UPDATE)
    @PostMapping(value = "/{id}/pause")
    public R<Void> pause(@PathVariable(value = "id") Long id) {
        Long currentUid = LoginHelper.getUserId();
        taskService.pauseTask(currentUid, id);
        return R.ok();
    }

    /**
     * 恢复任务。
     */
    @Log(title = "自动预约任务", businessType = BusinessType.UPDATE)
    @PostMapping(value = "/{id}/resume")
    public R<Void> resume(@PathVariable(value = "id") Long id) {
        Long currentUid = LoginHelper.getUserId();
        taskService.resumeTask(currentUid, id);
        return R.ok();
    }

    /**
     * 立即执行一次。
     */
    @Log(title = "自动预约任务", businessType = BusinessType.OTHER)
    @PostMapping(value = "/{id}/execute")
    public R<Void> execute(@PathVariable(value = "id") Long id) {
        Long currentUid = LoginHelper.getUserId();
        taskService.executeTask(currentUid, id);
        return R.ok();
    }
}
