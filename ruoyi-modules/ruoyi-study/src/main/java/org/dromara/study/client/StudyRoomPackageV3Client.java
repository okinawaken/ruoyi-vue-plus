package org.dromara.study.client;

import org.dromara.study.constant.StudyRoomApiConstants;
import org.dromara.study.model.dto.client.StudyRoomClientResult;
import org.dromara.study.model.dto.client.StudyRoomUserOrderListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserPackageListClientRespDTO;
import com.dtflys.forest.annotation.Get;
import com.dtflys.forest.annotation.Header;

/**
 * 套餐域：我的套餐（显式 token 上下文）
 */
public interface StudyRoomPackageV3Client extends StudyRoomBaseClient {

    /**
     * 我的套餐
     */
    @Get(url = "/mp/user/userPackage/list")
    StudyRoomClientResult<StudyRoomUserPackageListClientRespDTO> userPackageList(@Header(value = StudyRoomApiConstants.Header.HEADER_TOKEN) String token);

    /**
     * 我的订单
     */
    @Get(url = "/mp/user/userOrder/list")
    StudyRoomClientResult<StudyRoomUserOrderListClientRespDTO> userOrderList(@Header(value = StudyRoomApiConstants.Header.HEADER_TOKEN) String token);

}
