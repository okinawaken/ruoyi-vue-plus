package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomDouYinVenueSelectClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.util.List;

/**
 * 抖音核销门店列表（/mp/douYin/venue/select）
 */
@Data
@AutoMapper(target = StudyRoomDouYinVenueSelectClientRespDTO.class)
public class StudyRoomDouYinVenueSelectVO {

    /**
     * 门店列表
     */
    private List<StudyRoomDouYinVenueVO> venueList;
}
