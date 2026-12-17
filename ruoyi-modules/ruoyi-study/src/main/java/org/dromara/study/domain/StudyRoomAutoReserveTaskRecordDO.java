package org.dromara.study.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.dromara.common.tenant.core.TenantEntity;
import org.dromara.study.domain.bo.StudyRoomAutoReserveTaskRecordDetailBO;
import org.dromara.study.model.dto.StudyRoomAutoReserveTaskRecordInfoDTO;

import java.io.Serial;
import java.time.LocalDate;

/**
 * 自动预约执行记录实体（表 {@code study_room_auto_reserve_task_record}），每轮抢座一条，仅终态落库。
 */
@Getter
@Setter
@ToString
@AutoMapper(target = StudyRoomAutoReserveTaskRecordInfoDTO.class)
@TableName(value = "study_room_auto_reserve_task_record")
public class StudyRoomAutoReserveTaskRecordDO extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 任务 ID
     */
    private Long taskId;

    /**
     * 目标预约日期，默认 1970-01-01 为占位值
     */
    private LocalDate targetDate;

    /**
     * 执行状态：0 跳过，1 成功，2 失败
     */
    private Integer status;

    /**
     * 尝试明细 JSON，结构见 {@link StudyRoomAutoReserveTaskRecordDetailBO}
     */
    private String detailJson;
}
