package org.dromara.study.scheduler;

import com.aizuda.snailjob.client.job.core.annotation.JobExecutor;
import com.aizuda.snailjob.client.job.core.dto.JobArgs;
import com.aizuda.snailjob.model.dto.ExecuteResult;
import lombok.RequiredArgsConstructor;
import org.dromara.study.domain.bo.StudyRoomUserConfigBO;
import org.dromara.study.enums.StudyRoomAutoSignOutEnableEnum;
import org.dromara.study.model.dto.StudyRoomUserConfigDTO;
import org.dromara.study.model.event.StudyRoomAutoSignOutExecuteEvent;
import org.dromara.study.service.StudyRoomUserSettingService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

/**
 * 自动签退任务：扫描开启自动签退的用户并发布执行事件，到期判断在过滤器里。
 * <p>SnailJob 执行器：{@code studyRoomAutoSignOutScheduler}，建议 cron {@code 0 0/10 * * * ?}（在 SnailJob 控制台配置）。</p>
 */
@Component
@RequiredArgsConstructor
public class StudyRoomAutoSignOutScheduler {

    private final StudyRoomUserSettingService settingService;
    private final ApplicationEventPublisher eventPublisher;

    @JobExecutor(name = "studyRoomAutoSignOutScheduler")
    public ExecuteResult jobExecute(JobArgs jobArgs) {
        List<StudyRoomUserConfigDTO> userConfigDTOList = settingService.listAllConfigs();
        for (StudyRoomUserConfigDTO userConfigDTO : userConfigDTOList) {
            StudyRoomUserConfigBO configBO = userConfigDTO.getConfig();
            if (Objects.nonNull(configBO) && StudyRoomAutoSignOutEnableEnum.isEnabled(configBO.getSignOutEnable())) {
                StudyRoomAutoSignOutExecuteEvent event = new StudyRoomAutoSignOutExecuteEvent(userConfigDTO.getSysUserId(), userConfigDTO.getTenantId());
                eventPublisher.publishEvent(event);
            }
        }
        return ExecuteResult.success();
    }
}
