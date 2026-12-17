package org.dromara.study.service.client;

import org.dromara.study.model.dto.client.StudyRoomBuyOrderClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageConfirmClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageDetailClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageListClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageListClientRespDTO;

/**
 * 套餐域（显式用户上下文）：基于 v2 客户端，用户 ID 由调用方传入，供批量生成/同步等无登录上下文的线程使用。
 */
public interface StudyRoomPackageV2ClientService {

    /**
     * 套餐列表（v2，指定用户）。
     */
    StudyRoomBuyV2PackageListClientRespDTO buyV2PackageList(Long sysUserId, StudyRoomBuyV2PackageListClientReqDTO form);

    /**
     * 套餐详情（v2，指定用户）。
     */
    StudyRoomBuyV2PackageDetailClientRespDTO buyV2PackageDetail(Long sysUserId, Long packageId);

    /**
     * 确认下单（v2，指定用户）。
     */
    StudyRoomBuyOrderClientRespDTO buyV2PackageConfirm(Long sysUserId, StudyRoomBuyV2PackageConfirmClientReqDTO form);
}
