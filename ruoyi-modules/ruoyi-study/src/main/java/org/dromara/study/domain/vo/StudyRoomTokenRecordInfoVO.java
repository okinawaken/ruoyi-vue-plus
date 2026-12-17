package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.StudyRoomTokenRecordInfoDTO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.ToString;

import java.util.Date;

/**
 * 自习室 Token 记录基础信息响应视图。已购套餐与签到记录由独立接口返回。
 */
@Data
@AutoMapper(target = StudyRoomTokenRecordInfoDTO.class)
public class StudyRoomTokenRecordInfoVO {

    /**
     * 主键
     */
    private Long id;

    /**
     * 自习室用户 ID
     */
    private Long studyUserId;

    /**
     * 用户名
     */
    private String studyUserName;

    /**
     * 昵称
     */
    private String studyNickName;

    /**
     * 手机号
     */
    private String studyMobile;

    /**
     * 小程序 Token（JWT），属于凭据，禁止输出到日志
     */
    @ToString.Exclude
    private String studyToken;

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
