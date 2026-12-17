package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomUserPackageListClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.util.List;

/**
 * 我的套餐（/mp/user/userPackage/list）
 */
@Data
@AutoMapper(target = StudyRoomUserPackageListClientRespDTO.class)
public class StudyRoomUserPackageListVO {

    /**
     * 已购套餐
     */
    private List<StudyRoomUserPackageItemVO> list;

    /**
     * 未购套餐推荐
     */
    private List<StudyRoomNotBuyPackageVO> notBuyList;
}
