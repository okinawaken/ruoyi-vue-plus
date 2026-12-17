package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomReserveAnotherCheckClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

/**
 * 是否还能再约一座（/mp/reserve/another/check）
 */
@Data
@AutoMapper(target = StudyRoomReserveAnotherCheckClientRespDTO.class)
public class StudyRoomReserveAnotherCheckVO {

    /**
     * 是否可再约：1 可以
     */
    private Integer canReserveAnother;

    /**
     * 是否有可用的加座套餐：1 有
     */
    private Integer hasReserveAnotherPackage;

    /**
     * 不可再约原因
     */
    private String descNoReserveAnother;
}
