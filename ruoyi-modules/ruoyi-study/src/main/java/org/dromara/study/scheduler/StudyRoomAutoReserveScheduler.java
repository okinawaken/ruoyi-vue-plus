package org.dromara.study.scheduler;

import com.aizuda.snailjob.client.job.core.annotation.JobExecutor;
import com.aizuda.snailjob.client.job.core.dto.JobArgs;
import com.aizuda.snailjob.model.dto.ExecuteResult;
import lombok.RequiredArgsConstructor;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.study.domain.bo.StudyRoomUserConfigBO;
import org.dromara.study.enums.StudyRoomAutoReserveTriggerTypeEnum;
import org.dromara.study.model.dto.StudyRoomAutoReserveTaskInfoDTO;
import org.dromara.study.model.dto.StudyRoomUserConfigDTO;
import org.dromara.study.model.event.StudyRoomAutoReserveExecuteEvent;
import org.dromara.study.service.StudyRoomAutoReserveTaskService;
import org.dromara.study.service.StudyRoomUserSettingService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.util.List;
import java.util.Objects;

/**
 * 自动预约任务：每分钟扫描用户配置，放号时刻已过时列举该用户启用中的任务并发布执行事件。 执行异步进行，扫描不等结果。
 * <p>SnailJob 执行器：{@code studyRoomAutoReserveScheduler}，建议 cron {@code 0 * * * * ?}（在 SnailJob 控制台配置）。</p>
 */
@Component
@RequiredArgsConstructor
public class StudyRoomAutoReserveScheduler {

    private final StudyRoomAutoReserveTaskService taskService;
    private final StudyRoomUserSettingService settingService;
    private final ApplicationEventPublisher eventPublisher;

    @JobExecutor(name = "studyRoomAutoReserveScheduler")
    public ExecuteResult jobExecute(JobArgs jobArgs) {
        List<StudyRoomUserConfigDTO> userConfigDTOList = settingService.listAllConfigs();
        LocalTime nowTime = LocalTime.now();
        for (StudyRoomUserConfigDTO userConfigDTO : userConfigDTOList) {
            StudyRoomUserConfigBO userConfigBO = userConfigDTO.getConfig();
            if (Objects.nonNull(userConfigBO) && this.isInReleaseWindow(nowTime, userConfigBO.getReleaseTime())) {
                TenantHelper.dynamic(userConfigDTO.getTenantId(), () -> {
                    List<StudyRoomAutoReserveTaskInfoDTO> taskInfoDTOList = taskService.listEnabledTasks(userConfigDTO.getSysUserId());
                    for (StudyRoomAutoReserveTaskInfoDTO taskInfoDTO : taskInfoDTOList) {
                        StudyRoomAutoReserveExecuteEvent event = new StudyRoomAutoReserveExecuteEvent(taskInfoDTO.getId(),
                                StudyRoomAutoReserveTriggerTypeEnum.SCHEDULED.getValue(), userConfigDTO.getTenantId());
                        eventPublisher.publishEvent(event);
                    }
                });
            }
        }
        return ExecuteResult.success();
    }

    /**
     * 判断当前时刻是否落在放号窗口 {@code [releaseTime, releaseTime + 1min)} 内。
     * <p>窗口右端开区间，避免 cron 在 {@code releaseTime + 1min} 整点再次命中；
     * 放号时刻在 23:59 之后时窗口跨天，需要单独处理回绕。</p>
     */
    private boolean isInReleaseWindow(LocalTime nowTime, LocalTime releaseTime) {
        if (Objects.isNull(releaseTime)) {
            return false;
        }
        LocalTime windowEnd = releaseTime.plusMinutes(1);
        if (!windowEnd.isAfter(releaseTime)) {
            return !nowTime.isBefore(releaseTime) || nowTime.isBefore(windowEnd);
        }
        return !nowTime.isBefore(releaseTime) && nowTime.isBefore(windowEnd);
    }
}
