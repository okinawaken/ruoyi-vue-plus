package org.dromara.study.domain.vo;

import org.dromara.study.model.dto.client.StudyRoomVenueAreaPackageClientRespDTO;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.util.List;

/**
 * 按区域分组的套餐（/mp/buy/package/list）
 */
@Data
@AutoMapper(target = StudyRoomVenueAreaPackageClientRespDTO.class)
public class StudyRoomVenueAreaPackageVO {

    /**
     * 区域名称
     */
    private String areaName;

    /**
     * 区域图片
     */
    private String areaImgUrl;

    /**
     * 套餐列表
     */
    private List<StudyRoomPackageItemVO> packageList;
}
