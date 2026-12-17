package org.dromara.study.filter.autosign;

import org.dromara.study.filter.FilterResultDTO;
import org.dromara.study.model.context.StudyRoomAutoSignContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 自动签到过滤器链，按顺序执行过滤器，遇到失败立即返回。
 */
@Component
@RequiredArgsConstructor
public class StudyRoomAutoSignFilterChain {

    private final List<StudyRoomAutoSignFilter> filters;

    /**
     * 按顺序执行过滤器链，遇到失败立即返回
     */
    public FilterResultDTO<?> doFilter(StudyRoomAutoSignContext context) {
        for (StudyRoomAutoSignFilter filter : filters) {
            FilterResultDTO<?> result = filter.doFilter(context);
            if (!result.isSuccess()) {
                return result;
            }
        }
        return FilterResultDTO.success();
    }
}
