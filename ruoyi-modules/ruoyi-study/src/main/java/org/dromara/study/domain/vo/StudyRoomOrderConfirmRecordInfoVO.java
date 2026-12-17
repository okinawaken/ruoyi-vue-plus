package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.StudyRoomOrderConfirmRecordInfoDTO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.util.Date;

/**
 * 自习室下单确认记录响应视图
 */
@Data
@AutoMapper(target = StudyRoomOrderConfirmRecordInfoDTO.class)
public class StudyRoomOrderConfirmRecordInfoVO {

    /**
     * 主键
     */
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
     * 套餐类型编码，见 {@link org.dromara.study.enums.StudyRoomPackageTypeEnum}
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
     * 下单状态：0 成功，1 失败
     */
    private Integer status;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
}
