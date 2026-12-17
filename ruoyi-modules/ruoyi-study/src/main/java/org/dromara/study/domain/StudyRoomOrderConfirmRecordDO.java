package org.dromara.study.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.dromara.common.tenant.core.TenantEntity;
import org.dromara.study.enums.StudyRoomOrderConfirmStatusEnum;
import org.dromara.study.enums.StudyRoomPackageTypeEnum;
import org.dromara.study.model.dto.StudyRoomOrderConfirmRecordInfoDTO;

import java.io.Serial;

/**
 * 自习室下单确认记录实体（表 {@code study_room_order_confirm_record}），记录用户入口每次下单的结果，成功失败均落库。
 */
@Getter
@Setter
@ToString
@AutoMapper(target = StudyRoomOrderConfirmRecordInfoDTO.class)
@TableName(value = "study_room_order_confirm_record")
public class StudyRoomOrderConfirmRecordDO extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 系统用户 ID
     */
    private Long sysUserId;

    /**
     * 系统用户名
     */
    private String sysUserName;

    /**
     * 自习室用户 ID（小程序用户 ID，即 JWT 中的 userid）
     */
    private Long studyUserId;

    /**
     * 小程序用户名
     */
    private String studyUserName;

    /**
     * 小程序用户昵称
     */
    private String studyNickName;

    /**
     * 小程序用户手机号
     */
    private String studyMobile;

    /**
     * 套餐 ID
     */
    private Long packageId;

    /**
     * 套餐类型编码，见 {@link StudyRoomPackageTypeEnum}
     */
    private Integer packageType;

    /**
     * 套餐名称
     */
    private String packageName;

    /**
     * 购买数量
     */
    private Integer purchaseNum;

    /**
     * 失败原因，成功时为空
     */
    private String errorMessage;

    /**
     * 下单状态，见 {@link StudyRoomOrderConfirmStatusEnum}
     */
    private Integer status;
}
