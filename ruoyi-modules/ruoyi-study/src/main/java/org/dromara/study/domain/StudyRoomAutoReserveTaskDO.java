package org.dromara.study.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.dromara.common.tenant.core.TenantEntity;
import org.dromara.study.enums.StudyRoomAutoReserveTaskEnableStatusEnum;
import org.dromara.study.domain.bo.StudyRoomAutoReserveTaskConfigBO;
import org.dromara.study.model.dto.StudyRoomAutoReserveTaskInfoDTO;

import java.io.Serial;
import java.time.LocalDate;

/**
 * 自动预约任务实体（表 {@code study_room_auto_reserve_task}）。 座位、区域、时段、星期存在 {@code task_json}；查询与索引字段独立成列。
 */
@Getter
@Setter
@ToString
@AutoMapper(target = StudyRoomAutoReserveTaskInfoDTO.class)
@TableName(value = "study_room_auto_reserve_task")
public class StudyRoomAutoReserveTaskDO extends TenantEntity {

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
     * 自习室用户 ID
     */
    private Long studyUserId;

    /**
     * 小程序用户名称
     */
    private String studyUserName;

    /**
     * 门店 ID
     */
    private Long venueId;

    /**
     * 门店名称（冗余，避免列表页反复调上游）
     */
    private String venueName;

    /**
     * 任务详情 JSON，结构见 {@link StudyRoomAutoReserveTaskConfigBO}
     */
    private String taskJson;

    /**
     * 启用状态，见 {@link StudyRoomAutoReserveTaskEnableStatusEnum}
     */
    private Integer enableStatus;

    /**
     * 放号基线日期，默认 1970-01-01 表示尚无基线
     */
    private LocalDate lastMaxReserveDate;
}
