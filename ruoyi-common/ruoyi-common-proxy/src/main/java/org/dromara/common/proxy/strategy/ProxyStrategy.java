package org.dromara.common.proxy.strategy;

import org.dromara.common.proxy.enums.ProxyStrategyEnum;
import org.dromara.common.proxy.enums.ProxyTypeEnum;
import org.dromara.common.proxy.model.dto.ProxyAddressDTO;

/**
 * 代理获取策略接口，不同代理厂商各自实现该接口。
 */
public interface ProxyStrategy {

    /**
     * 策略编码，用于标识代理厂商
     */
    ProxyStrategyEnum getCode();

    /**
     * 获取指定协议类型的最优代理，无可用代理时返回 null。
     *
     * @param type 代理协议类型
     */
    ProxyAddressDTO acquire(ProxyTypeEnum type);
}
