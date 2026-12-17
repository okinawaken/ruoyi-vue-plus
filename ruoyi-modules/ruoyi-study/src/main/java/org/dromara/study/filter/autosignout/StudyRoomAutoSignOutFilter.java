package org.dromara.study.filter.autosignout;

import org.dromara.study.filter.FilterResultDTO;
import org.dromara.study.model.context.StudyRoomAutoSignOutContext;
import org.springframework.core.Ordered;

/**
 * 自动签退执行过滤器
 */
public interface StudyRoomAutoSignOutFilter extends Ordered {

    /**
     * 执行当前过滤环节
     */
    FilterResultDTO<?> doFilter(StudyRoomAutoSignOutContext context);
}
