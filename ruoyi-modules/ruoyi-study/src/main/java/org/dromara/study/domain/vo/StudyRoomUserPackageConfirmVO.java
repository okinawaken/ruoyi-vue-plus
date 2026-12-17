package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomUserPackageConfirmClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

/**
 * 确认签退结算套餐（/mp/study/userPackage/confirm）
 */
@Data
@AutoMapper(target = StudyRoomUserPackageConfirmClientRespDTO.class)
public class StudyRoomUserPackageConfirmVO {

    /**
     * 欠费分钟数
     */
    private Integer unpaidMinute;

    /**
     * 结算使用的用户套餐ID
     */
    private Long userPackageId;

    /**
     * 签退类型
     */
    private Integer signOutType;

    /**
     * 提示文案
     */
    private String studyTipText;

    /**
     * 结算明细
     */
    private StudyRoomSettleDataVO settleData;

}
