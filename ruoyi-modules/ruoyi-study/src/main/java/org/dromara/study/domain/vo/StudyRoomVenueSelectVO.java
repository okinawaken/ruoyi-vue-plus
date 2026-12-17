package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomVenueSelectClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.util.List;

/**
 * 门店下拉列表（/mp/venue/select、/mp/reserve/venue/select、/mp/receipt/venue/select）
 */
@Data
@AutoMapper(target = StudyRoomVenueSelectClientRespDTO.class)
public class StudyRoomVenueSelectVO {

    /**
     * 门店列表
     */
    private List<StudyRoomVenueSimpleVO> venueList;
}
