package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.StudyRoomPackageVenueDetailDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.util.List;

/**
 * 自习室套餐库门店响应视图（套餐详情返回，门店内包含可用座位区域）。
 */
@Data
@AutoMapper(target = StudyRoomPackageVenueDetailDTO.class)
public class StudyRoomPackageVenueDetailVO {

    /**
     * 门店 ID
     */
    private Long venueId;

    /**
     * 门店名称
     */
    private String venueName;

    /**
     * 可用座位区域
     */
    private List<StudyRoomPackageVenueAreaVO> venueAreaList;
}
