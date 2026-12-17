package org.dromara.common.proxy.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 可用的代理地址
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProxyAddressDTO {

    /**
     * 代理主机地址
     */
    private String host;

    /**
     * 代理端口
     */
    private Integer port;
}
