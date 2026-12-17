package org.dromara.study.listener;

import org.dromara.study.model.event.StudyRoomAutoReserveExecuteEvent;
import org.dromara.study.service.StudyRoomAutoReserveExecutorService;
import org.dromara.common.json.utils.JsonUtils;
import org.dromara.common.tenant.helper.TenantHelper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

/**
 * 自动预约执行事件监听器：异步转交执行器。
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class StudyRoomAutoReserveExecuteListener {

    private final StudyRoomAutoReserveExecutorService executorService;

    /**
     * 处理自动预约执行事件。
     */
    @Async
    @EventListener
    public void onExecuteEvent(StudyRoomAutoReserveExecuteEvent event) {
        log.info("收到自动预约执行事件：event={}", JsonUtils.toJsonString(event));
        TenantHelper.dynamic(event.getTenantId(), () -> executorService.execute(event.getTaskId(), event.getTriggerType()));
    }
}
