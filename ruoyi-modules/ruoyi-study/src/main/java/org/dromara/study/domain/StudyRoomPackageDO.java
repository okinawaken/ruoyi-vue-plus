package org.dromara.study.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.dromara.common.tenant.core.TenantEntity;
import org.dromara.study.enums.StudyRoomPackageOnSaleStatusEnum;
import org.dromara.study.model.dto.StudyRoomPackageInfoDTO;

import java.io.Serial;
import java.math.BigDecimal;

/**
 * 自习室套餐记录实体（表 {@code study_room_package}）。 套餐库列表、门店筛选与统计均从本表读取，数据由批量生成任务按套餐 ID 区间扫描上游详情接口后落库。
 */
@Getter
@Setter
@ToString
@AutoMapper(target = StudyRoomPackageInfoDTO.class)
@TableName(value = "study_room_package")
public class StudyRoomPackageDO extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 套餐 ID
     */
    private Long packageId;

    /**
     * 套餐名称
     */
    private String packageName;

    /**
     * 套餐类型编码（上游详情接口 {@code packageType}）
     */
    private Integer packageType;

    /**
     * 实际售价（元）
     */
    private BigDecimal price;

    /**
     * 原价（元）
     */
    private BigDecimal originalPrice;

    /**
     * 可用总小时数，按可用时长说明换算（小时=1、天=24、月=720）；0 表示无法换算（如计次）
     */
    private Integer totalHours;

    /**
     * 限购数量，取自上游详情接口的 {@code maxPerBuyNum}
     */
    private Integer maxPerBuyNum;

    /**
     * 是否在售，见 {@link StudyRoomPackageOnSaleStatusEnum}
     */
    private Integer onSale;
}
