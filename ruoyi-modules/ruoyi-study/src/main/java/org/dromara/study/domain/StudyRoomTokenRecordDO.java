package org.dromara.study.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.dromara.common.tenant.core.TenantEntity;
import org.dromara.study.model.dto.StudyRoomTokenRecordInfoDTO;

import java.io.Serial;

/**
 * 自习室 Token 记录实体（表 {@code study_room_token_record}），记录自习室用户 ID 与其关联的小程序 Token。
 */
@Getter
@Setter
@ToString
@AutoMapper(target = StudyRoomTokenRecordInfoDTO.class)
@TableName(value = "study_room_token_record")
public class StudyRoomTokenRecordDO extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 自习室用户 ID（小程序用户 ID，即 JWT 中的 userid）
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
}
