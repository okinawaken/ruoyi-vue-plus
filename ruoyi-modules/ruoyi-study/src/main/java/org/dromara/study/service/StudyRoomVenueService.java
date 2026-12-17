package org.dromara.study.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.study.model.dto.StudyRoomVenueBatchReqDTO;
import org.dromara.study.model.dto.StudyRoomVenueInfoDTO;
import org.dromara.study.model.dto.StudyRoomVenueMapDTO;
import org.dromara.study.model.query.StudyRoomVenueQuery;

import java.util.List;

/**
 * 自习室门店库服务：门店基础信息落库后的分页查询、全量门店查询、按门店 ID 区间批量生成与每日新增同步。
 */
public interface StudyRoomVenueService {

    /**
     * 分页查询，分页参数使用 { PageQuery}，结果返回 { TableDataInfo}。
     */
    TableDataInfo<StudyRoomVenueInfoDTO> page(PageQuery pageQuery, StudyRoomVenueQuery query);

    /**
     * 查询全部门店基础信息，供前端一次性标注地图。
     */
    List<StudyRoomVenueMapDTO> listAll();

    /**
     * 按门店 ID 区间批量生成门店记录（一次性任务）：校验区间后异步执行，上游调用使用 {@code sysUserId} 绑定的凭据。
     */
    void batch(Long sysUserId, StudyRoomVenueBatchReqDTO req);

    /**
     * 同步每日新增门店：从库中最大门店 ID 开始向上逐个探测，遇到第一个不存在的门店即停止，上游调用使用 {@code sysUserId} 绑定的凭据。
     */
    void sync(Long sysUserId);
}
