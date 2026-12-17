package org.dromara.study.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.study.model.dto.StudyRoomPackageBatchReqDTO;
import org.dromara.study.model.dto.StudyRoomPackageFilterOptionsDTO;
import org.dromara.study.model.dto.StudyRoomPackageInfoDTO;
import org.dromara.study.model.query.StudyRoomPackageQuery;

/**
 * 自习室套餐库服务：套餐记录落库后的分页查询、详情、筛选项与按套餐 ID 区间批量生成。
 */
public interface StudyRoomPackageService {

    /**
     * 分页查询，分页参数使用 { PageQuery}，结果返回 { TableDataInfo}。
     */
    TableDataInfo<StudyRoomPackageInfoDTO> page(PageQuery pageQuery, StudyRoomPackageQuery query);

    /**
     * 按套餐 ID 查询记录详情，不存在时抛出业务异常。
     */
    StudyRoomPackageInfoDTO get(Long packageId);

    /**
     * 查询套餐筛选可选项：套餐类型、可用时长（去重后的可用总小时数，升序，附带换算后的展示文案，筛选条件与分页查询保持一致）、门店与座位区域，前端与 AI 助手共用。
     */
    StudyRoomPackageFilterOptionsDTO getFilterOptions(StudyRoomPackageQuery query);

    /**
     * 按套餐 ID 区间批量生成套餐记录（一次性任务）：校验区间后异步执行，上游调用使用 {@code sysUserId} 绑定的凭据。
     */
    void batchGenerate(Long sysUserId, StudyRoomPackageBatchReqDTO req);

    /**
     * 同步每日新增套餐：从库中最大套餐 ID 开始向上逐个探测，遇到第一个不存在的套餐即停止，上游调用使用 {@code sysUserId} 绑定的凭据。
     */
    void syncNewPackages(Long sysUserId);
}
