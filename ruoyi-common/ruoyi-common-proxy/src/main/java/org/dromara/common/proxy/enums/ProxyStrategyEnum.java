package org.dromara.common.proxy.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 代理策略编码
 */
@Getter
@RequiredArgsConstructor
public enum ProxyStrategyEnum {

    /**
     * proxy-scraper 动态代理
     */
    PROXY_SCRAPER("proxy-scraper");

    private final String code;
}
