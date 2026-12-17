package org.dromara.study.client.interceptor;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import com.dtflys.forest.http.ForestProxy;
import com.dtflys.forest.http.ForestRequest;
import com.dtflys.forest.interceptor.ForestInterceptor;
import lombok.RequiredArgsConstructor;
import org.dromara.common.proxy.enums.ProxyStrategyEnum;
import org.dromara.common.proxy.enums.ProxyTypeEnum;
import org.dromara.common.proxy.model.dto.ProxyAddressDTO;
import org.dromara.common.proxy.service.ProxyProviderService;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.study.constant.StudyRoomApiConstants;
import org.dromara.study.model.dto.StudyRoomUserConfigDTO;
import org.dromara.study.service.StudyRoomUserSettingService;
import org.springframework.stereotype.Component;

import java.util.Objects;

/**
 * 小程序鉴权拦截器
 */
@Component
@RequiredArgsConstructor
public class StudyRoomRequestInterceptor implements ForestInterceptor {

    private final ProxyProviderService proxyProviderService;
    private final StudyRoomUserSettingService settingService;

    @Override
    public boolean beforeExecute(ForestRequest request) {
        ProxyAddressDTO proxyAddressDTO = proxyProviderService.acquire(ProxyStrategyEnum.PROXY_SCRAPER, ProxyTypeEnum.HTTP);
        if (Objects.nonNull(proxyAddressDTO)) {
            ForestProxy forestProxy = new ForestProxy(proxyAddressDTO.getHost(), proxyAddressDTO.getPort());
            request.setProxy(forestProxy);
        }

        StudyRoomUserConfigDTO userConfigDTO = this.resolveUserConfig(request);
        String appid = request.getHeaderValue(StudyRoomApiConstants.Header.HEADER_APPID);
        if (StrUtil.isEmpty(appid)) {
            request.addHeader(StudyRoomApiConstants.Header.HEADER_APPID, userConfigDTO.getStudyAppid());
        }
        String token = request.getHeaderValue(StudyRoomApiConstants.Header.HEADER_TOKEN);
        if (StrUtil.isEmpty(token)) {
            request.addHeader(StudyRoomApiConstants.Header.HEADER_TOKEN, userConfigDTO.getStudyToken());
        }
        return true;
    }

    private StudyRoomUserConfigDTO resolveUserConfig(ForestRequest<?> request) {
        Long sysUserId = Convert.toLong(request.getVariableValue(StudyRoomApiConstants.Variable.SYS_USER_ID));
        if (Objects.isNull(sysUserId)) {
            sysUserId = LoginHelper.getUserId();
        }
        return settingService.get(sysUserId);
    }
}
