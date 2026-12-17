package org.dromara.common.proxy.service.impl;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.proxy.enums.ProxyStrategyEnum;
import org.dromara.common.proxy.enums.ProxyTypeEnum;
import org.dromara.common.proxy.model.dto.ProxyAddressDTO;
import org.dromara.common.proxy.service.ProxyProviderService;
import org.dromara.common.proxy.strategy.ProxyStrategy;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * 代理提供者实现
 */
@Service
@RequiredArgsConstructor
public class ProxyProviderServiceImpl implements ProxyProviderService {

    private final ApplicationContext applicationContext;

    private final Map<ProxyStrategyEnum, ProxyStrategy> STRATEGY_MAP = new HashMap<>();

    @PostConstruct
    public void init() {
        Map<String, ProxyStrategy> beansOfType = applicationContext.getBeansOfType(ProxyStrategy.class);
        for (ProxyStrategy proxyStrategy : beansOfType.values()) {
            STRATEGY_MAP.put(proxyStrategy.getCode(), proxyStrategy);
        }
    }

    @Override
    public ProxyAddressDTO acquire(ProxyStrategyEnum strategy, ProxyTypeEnum type) {
        ProxyStrategy proxyStrategy = STRATEGY_MAP.get(strategy);
        if (Objects.isNull(proxyStrategy)) {
            throw new ServiceException("不支持的代理策略：" + strategy);
        }
        return proxyStrategy.acquire(type);
    }
}
