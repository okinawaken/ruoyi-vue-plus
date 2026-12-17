package org.dromara.study.model.dto;

import org.dromara.study.domain.vo.StudyRoomPackageInfoVO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 自习室套餐记录（记录行 + 详情接口使用的门店列表），在 Service 与 Controller 之间传递。
 */
@Data
@AutoMapper(target = StudyRoomPackageInfoVO.class)
public class StudyRoomPackageInfoDTO {

    /**
     * 主键
     */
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
     * 套餐类型编码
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
     * 可用总小时数，按可用时长说明换算；0 表示无法换算（如计次）
     */
    private Integer totalHours;

    /**
     * 限购数量，取自上游详情接口的 maxPerBuyNum
     */
    private Integer maxPerBuyNum;

    /**
     * 是否在售：0 在售，1 不在售
     */
    private Integer onSale;

    /**
     * 可用门店数量
     */
    private Integer venueCount;

    /**
     * 可用门店列表（仅详情查询时填充，门店内包含可用座位区域）
     */
    private List<StudyRoomPackageVenueDetailDTO> venueList;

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
