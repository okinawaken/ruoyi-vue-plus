package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageListClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.util.List;

/**
 * 套餐列表（/mp/buy/v2/package/list）
 */
@Data
@AutoMapper(target = StudyRoomBuyV2PackageListClientRespDTO.class)
public class StudyRoomBuyV2PackageListVO {

    /**
     * 套餐列表
     */
    private List<StudyRoomPackageItemVO> packageList;
}
