package org.dromara.study.service.impl;

import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.service.UserService;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.study.domain.StudyRoomOrderConfirmRecordDO;
import org.dromara.study.enums.StudyRoomOrderConfirmStatusEnum;
import org.dromara.study.mapper.StudyRoomOrderConfirmRecordMapper;
import org.dromara.study.model.dto.client.StudyRoomBuyOrderClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageConfirmClientReqDTO;
import org.dromara.study.model.dto.StudyRoomOrderConfirmRecordInfoDTO;
import org.dromara.study.model.dto.client.StudyRoomUserDetailClientRespDTO;
import org.dromara.study.model.query.StudyRoomOrderConfirmRecordQuery;
import org.dromara.study.service.StudyRoomOrderConfirmRecordService;
import org.dromara.study.service.client.StudyRoomUserClientService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

/**
 * 自习室下单确认记录服务实现
 */
@Service
@RequiredArgsConstructor
public class StudyRoomOrderConfirmRecordServiceImpl implements StudyRoomOrderConfirmRecordService {

    private final StudyRoomUserClientService userClientService;
    private final StudyRoomOrderConfirmRecordMapper orderConfirmRecordMapper;
    private final UserService userService;

    @Override
    public TableDataInfo<StudyRoomOrderConfirmRecordInfoDTO> page(PageQuery pageQuery, StudyRoomOrderConfirmRecordQuery query) {
        LambdaQueryWrapper<StudyRoomOrderConfirmRecordDO> wrapper = Wrappers.<StudyRoomOrderConfirmRecordDO>lambdaQuery()
                .eq(Objects.nonNull(query.getSysUserId()), StudyRoomOrderConfirmRecordDO::getSysUserId, query.getSysUserId())
                .eq(Objects.nonNull(query.getStudyUserId()), StudyRoomOrderConfirmRecordDO::getStudyUserId, query.getStudyUserId())
                .like(StrUtil.isNotEmpty(query.getStudyNickName()), StudyRoomOrderConfirmRecordDO::getStudyNickName, query.getStudyNickName())
                .likeRight(StrUtil.isNotEmpty(query.getStudyMobile()), StudyRoomOrderConfirmRecordDO::getStudyMobile, query.getStudyMobile())
                .eq(Objects.nonNull(query.getPackageId()), StudyRoomOrderConfirmRecordDO::getPackageId, query.getPackageId())
                .in(CollUtil.isNotEmpty(query.getPackageType()), StudyRoomOrderConfirmRecordDO::getPackageType, query.getPackageType())
                .like(StrUtil.isNotEmpty(query.getPackageName()), StudyRoomOrderConfirmRecordDO::getPackageName, query.getPackageName())
                .eq(Objects.nonNull(query.getStatus()), StudyRoomOrderConfirmRecordDO::getStatus, query.getStatus())
                .orderByDesc(StudyRoomOrderConfirmRecordDO::getId);
        Page<StudyRoomOrderConfirmRecordInfoDTO> recordPage = orderConfirmRecordMapper.selectVoPage(pageQuery.build(), wrapper, StudyRoomOrderConfirmRecordInfoDTO.class);
        return TableDataInfo.build(recordPage);
    }

    @Override
    public StudyRoomOrderConfirmRecordInfoDTO get(Long id) {
        StudyRoomOrderConfirmRecordInfoDTO recordInfoDTO = orderConfirmRecordMapper.selectVoById(id, StudyRoomOrderConfirmRecordInfoDTO.class);
        if (recordInfoDTO == null) {
            throw new ServiceException("下单确认记录不存在");
        }
        return recordInfoDTO;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void recordSuccess(Long sysUserId, StudyRoomBuyV2PackageConfirmClientReqDTO request, StudyRoomBuyOrderClientRespDTO response) {
        this.record(sysUserId, request, response, StudyRoomOrderConfirmStatusEnum.SUCCESS.getValue(), null);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void recordFailure(Long sysUserId, StudyRoomBuyV2PackageConfirmClientReqDTO request, String errorMessage) {
        this.record(sysUserId, request, null, StudyRoomOrderConfirmStatusEnum.FAILED.getValue(), errorMessage);
    }

    private void record(Long sysUserId, StudyRoomBuyV2PackageConfirmClientReqDTO request, Object response, Integer status, String errorMessage) {
        StudyRoomUserDetailClientRespDTO userDetailClientRespDTO = userClientService.userDetail();

        StudyRoomOrderConfirmRecordDO recordDO = new StudyRoomOrderConfirmRecordDO();
        recordDO.setSysUserId(sysUserId);
        recordDO.setSysUserName(userService.selectUserNameById(sysUserId));
        recordDO.setStudyUserId(userDetailClientRespDTO.getId());
        recordDO.setStudyUserName(userDetailClientRespDTO.getUserName());
        recordDO.setStudyNickName(userDetailClientRespDTO.getNickName());
        recordDO.setStudyMobile(userDetailClientRespDTO.getMobile());
        recordDO.setPackageId(request.getPackageId());
        recordDO.setPackageType(request.getPackageType());
        recordDO.setPackageName(request.getPackageName());
        recordDO.setPurchaseNum(request.getPurchaseNum());
        recordDO.setStatus(status);
        recordDO.setErrorMessage(errorMessage);
        orderConfirmRecordMapper.insert(recordDO);
    }
}
