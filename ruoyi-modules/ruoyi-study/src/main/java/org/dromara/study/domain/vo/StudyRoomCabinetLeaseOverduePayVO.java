package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomCabinetLeaseOverduePayClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

/**
 * 储物柜逾期支付（/mp/cabinetGrip/v2/lease/overdue/pay）
 */
@Data
@AutoMapper(target = StudyRoomCabinetLeaseOverduePayClientRespDTO.class)
public class StudyRoomCabinetLeaseOverduePayVO {

    /**
     * 支付单ID
     */
    private Long payId;

    /**
     * 微信支付参数
     */
    private StudyRoomWxPayParamVO payParam;

}
