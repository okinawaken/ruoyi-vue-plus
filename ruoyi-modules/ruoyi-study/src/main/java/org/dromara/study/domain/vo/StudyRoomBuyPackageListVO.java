package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomBuyPackageListClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.util.List;

/**
 * 套餐列表（/mp/buy/package/list，旧版）
 */
@Data
@AutoMapper(target = StudyRoomBuyPackageListClientRespDTO.class)
public class StudyRoomBuyPackageListVO {

    /**
     * 按区域分组的套餐
     */
    private List<StudyRoomVenueAreaPackageVO> venueAreaList;
}
