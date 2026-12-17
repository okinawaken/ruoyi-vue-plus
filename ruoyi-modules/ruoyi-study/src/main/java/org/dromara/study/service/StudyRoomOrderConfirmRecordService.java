package org.dromara.study.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.study.model.dto.client.StudyRoomBuyOrderClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageConfirmClientReqDTO;
import org.dromara.study.model.dto.StudyRoomOrderConfirmRecordInfoDTO;
import org.dromara.study.model.query.StudyRoomOrderConfirmRecordQuery;

/**
 * 自习室下单确认记录服务：记录用户入口每次下单的结果，仅供审计。
 */
public interface StudyRoomOrderConfirmRecordService {

    /**
     * 分页查询下单确认记录：按 ID 倒序，支持指定页码跳转。
     */
    TableDataInfo<StudyRoomOrderConfirmRecordInfoDTO> page(PageQuery pageQuery, StudyRoomOrderConfirmRecordQuery query);

    /**
     * 查询下单确认记录详情，不存在时抛出业务异常。
     */
    StudyRoomOrderConfirmRecordInfoDTO get(Long id);

    /**
     * 记录一次成功的下单，{@code response} 为上游返回的订单信息。
     */
    void recordSuccess(Long sysUserId, StudyRoomBuyV2PackageConfirmClientReqDTO request, StudyRoomBuyOrderClientRespDTO response);

    /**
     * 记录一次失败的下单，{@code errorMessage} 为失败原因。
     */
    void recordFailure(Long sysUserId, StudyRoomBuyV2PackageConfirmClientReqDTO request, String errorMessage);
}
