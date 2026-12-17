package org.dromara.study.filter.autosign;

import org.dromara.study.filter.FilterResultDTO;
import org.dromara.study.model.context.StudyRoomAutoSignContext;
import org.springframework.core.Ordered;

/**
 * 自动签到执行过滤器
 */
public interface StudyRoomAutoSignFilter extends Ordered {

    /**
     * 执行当前过滤环节
     */
    FilterResultDTO<?> doFilter(StudyRoomAutoSignContext context);
}
