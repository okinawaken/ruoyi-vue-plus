package org.dromara.common.proxy.service;

import org.dromara.common.proxy.enums.ProxyStrategyEnum;
import org.dromara.common.proxy.enums.ProxyTypeEnum;
import org.dromara.common.proxy.model.dto.ProxyAddressDTO;

/**
 * 代理提供者
 */
public interface ProxyProviderService {

    /**
     * 获取指定策略及协议类型的代理，无可用代理时返回 null
     *
     * @param strategy 代理策略
     * @param type     代理协议类型
     */
    ProxyAddressDTO acquire(ProxyStrategyEnum strategy, ProxyTypeEnum type);
}
