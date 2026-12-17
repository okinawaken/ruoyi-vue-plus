package org.dromara.study.model.query;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 自习室 Token 记录查询条件
 */
@Data
public class StudyRoomTokenRecordQuery implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 自习室用户 ID
     */
    private Long studyUserId;

    /**
     * 用户名（模糊匹配）
     */
    private String studyUserName;

    /**
     * 昵称（模糊匹配）
     */
    private String studyNickName;

    /**
     * 手机号（模糊匹配）
     */
    private String studyMobile;

}
