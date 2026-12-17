package org.dromara.common.proxy.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 代理协议类型
 */
@Getter
@RequiredArgsConstructor
public enum ProxyTypeEnum {

    /**
     * HTTP 代理
     */
    HTTP("http"),

    /**
     * SOCKS4 代理
     */
    SOCKS4("socks4"),

    /**
     * SOCKS5 代理
     */
    SOCKS5("socks5");

    private final String code;
}
