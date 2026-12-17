package org.dromara.common.mybatis.aspect;

import lombok.Getter;
import lombok.NoArgsConstructor;
import org.aopalliance.aop.Advice;
import org.springframework.aop.Pointcut;
import org.springframework.aop.support.AbstractPointcutAdvisor;

/**
 * 数据权限注解切面定义
 *
 * @author 秋辞未寒
 */
@Getter
@NoArgsConstructor
@SuppressWarnings(value = "all")
public class DataPermissionPointcutAdvisor extends AbstractPointcutAdvisor {

    private final Advice advice = new DataPermissionAdvice();
    private final Pointcut pointcut = new DataPermissionPointcut();

}
