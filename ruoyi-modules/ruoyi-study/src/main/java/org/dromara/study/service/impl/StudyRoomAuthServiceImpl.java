package org.dromara.study.service.impl;

import org.dromara.common.core.exception.ServiceException;
import org.dromara.study.constant.StudyRoomCacheConstants;
import org.dromara.study.model.dto.client.StudyRoomBindMobileClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomBindMobileClientRespDTO;
import org.dromara.study.service.StudyRoomAuthService;
import org.dromara.common.redis.utils.RedisUtils;
import org.springframework.stereotype.Service;

/**
 * 登录授权域服务实现。
 */
@Service
public class StudyRoomAuthServiceImpl implements StudyRoomAuthService {

    @Override
    public StudyRoomBindMobileClientRespDTO bindMobile(StudyRoomBindMobileClientReqDTO form) {
        StudyRoomBindMobileClientRespDTO respDTO = RedisUtils.getCacheObject(StudyRoomCacheConstants.Cache.BIND_MOBILE_SELECTED_TOKEN);
        if (respDTO == null) { throw new ServiceException("尚未在 Token 列表中选择用于 bindMobile 接口的 Token"); }
        return respDTO;
    }
}
