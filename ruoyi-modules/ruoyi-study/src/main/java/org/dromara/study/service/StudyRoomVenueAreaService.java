package org.dromara.study.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.study.model.dto.StudyRoomVenueAreaInfoDTO;
import org.dromara.study.model.query.StudyRoomVenueAreaQuery;

/**
 * 自习室门店区域服务：门店区域落库后的分页查询与按门店同步。
 */
public interface StudyRoomVenueAreaService {

    /**
     * 分页查询，分页参数使用 {@link PageQuery}，结果返回 {@link TableDataInfo}。
     */
    TableDataInfo<StudyRoomVenueAreaInfoDTO> page(PageQuery pageQuery, StudyRoomVenueAreaQuery query);

    /**
     * 按门店同步区域：以今日座位图的区域列表为准，新增或更新门店区域，并删除已不存在的区域；上游调用使用 {@code sysUserId} 绑定的凭据。
     */
    void sync(Long sysUserId, Long venueId);
}
