package org.dromara.common.proxy.strategy.impl;

import org.dromara.common.proxy.enums.ProxyStrategyEnum;
import org.dromara.common.proxy.enums.ProxyTypeEnum;
import org.dromara.common.proxy.model.dto.ProxyAddressDTO;
import org.dromara.common.proxy.strategy.ProxyStrategy;
import org.springframework.stereotype.Component;

/**
 * proxy-scraper 动态代理策略：拉取 HTTP 代理列表并轮换使用。
 */
@Component
public class ProxyScraperStrategy implements ProxyStrategy {

    @Override
    public ProxyStrategyEnum getCode() {
        return ProxyStrategyEnum.PROXY_SCRAPER;
    }

    @Override
    public ProxyAddressDTO acquire(ProxyTypeEnum type) {
        return null;
    }
}
