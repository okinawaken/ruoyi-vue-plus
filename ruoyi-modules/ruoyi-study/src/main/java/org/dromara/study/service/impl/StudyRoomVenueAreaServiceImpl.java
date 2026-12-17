package org.dromara.study.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.study.domain.StudyRoomVenueAreaDO;
import org.dromara.study.mapper.StudyRoomVenueAreaMapper;
import org.dromara.study.model.dto.client.StudyRoomSeatAreaClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSeatMapClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomSeatQueryClientReqDTO;
import org.dromara.study.model.dto.StudyRoomVenueAreaInfoDTO;
import org.dromara.study.model.query.StudyRoomVenueAreaQuery;
import org.dromara.study.service.StudyRoomVenueAreaService;
import org.dromara.study.service.client.StudyRoomReserveV2ClientService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class StudyRoomVenueAreaServiceImpl implements StudyRoomVenueAreaService {

    private final StudyRoomVenueAreaMapper venueAreaMapper;
    private final StudyRoomReserveV2ClientService reserveV2ClientService;

    @Override
    public TableDataInfo<StudyRoomVenueAreaInfoDTO> page(PageQuery pageQuery, StudyRoomVenueAreaQuery query) {
        LambdaQueryWrapper<StudyRoomVenueAreaDO> wrapper = Wrappers.<StudyRoomVenueAreaDO>lambdaQuery()
                .eq(Objects.nonNull(query.getVenueId()), StudyRoomVenueAreaDO::getVenueId, query.getVenueId())
                .like(StrUtil.isNotEmpty(query.getVenueName()), StudyRoomVenueAreaDO::getVenueName, query.getVenueName())
                .eq(Objects.nonNull(query.getAreaId()), StudyRoomVenueAreaDO::getAreaId, query.getAreaId())
                .like(StrUtil.isNotEmpty(query.getAreaName()), StudyRoomVenueAreaDO::getAreaName, query.getAreaName())
                .orderByDesc(StudyRoomVenueAreaDO::getVenueId)
                .orderByAsc(StudyRoomVenueAreaDO::getAreaId);
        Page<StudyRoomVenueAreaInfoDTO> areaPage = venueAreaMapper.selectVoPage(pageQuery.build(), wrapper, StudyRoomVenueAreaInfoDTO.class);
        return TableDataInfo.build(areaPage);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void sync(Long sysUserId, Long venueId) {
        StudyRoomSeatQueryClientReqDTO seatQueryClientReqDTO = new StudyRoomSeatQueryClientReqDTO();
        seatQueryClientReqDTO.setVenueId(venueId);
        seatQueryClientReqDTO.setReserveDateStr(LocalDate.now());
        seatQueryClientReqDTO.setReserveAnotherFlag(0);
        StudyRoomSeatMapClientRespDTO seatMapClientRespDTO = reserveV2ClientService.reserveV2SeatList(sysUserId, seatQueryClientReqDTO);
        if (Objects.isNull(seatMapClientRespDTO)) { throw new ServiceException("未查询到门店座位信息"); }

        String venueName = Objects.nonNull(seatMapClientRespDTO.getVenue()) ? seatMapClientRespDTO.getVenue().getVenueName() : StrUtil.EMPTY;
        List<StudyRoomSeatAreaClientRespDTO> areaList = CollUtil.emptyIfNull(seatMapClientRespDTO.getVenueAreaList());

        List<StudyRoomVenueAreaDO> existAreaList = venueAreaMapper.selectList(Wrappers.<StudyRoomVenueAreaDO>lambdaQuery()
                .eq(StudyRoomVenueAreaDO::getVenueId, venueId));
        for (StudyRoomSeatAreaClientRespDTO areaClientRespDTO : areaList) {
            StudyRoomVenueAreaDO existAreaDO = existAreaList.stream()
                    .filter(areaDO -> Objects.equals(areaDO.getAreaId(), areaClientRespDTO.getId()))
                    .findFirst()
                    .orElse(null);
            StudyRoomVenueAreaDO areaDO = Objects.nonNull(existAreaDO) ? existAreaDO : new StudyRoomVenueAreaDO();
            areaDO.setVenueId(venueId);
            areaDO.setVenueName(venueName);
            areaDO.setAreaId(areaClientRespDTO.getId());
            areaDO.setAreaName(areaClientRespDTO.getAreaName());
            if (Objects.isNull(areaDO.getId())) {
                venueAreaMapper.insert(areaDO);
            } else {
                venueAreaMapper.updateById(areaDO);
            }
        }

        Set<Long> areaIdSet = areaList.stream()
                .map(StudyRoomSeatAreaClientRespDTO::getId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
        List<Long> removeIdList = existAreaList.stream()
                .filter(areaDO -> !areaIdSet.contains(areaDO.getAreaId()))
                .map(StudyRoomVenueAreaDO::getId)
                .toList();
        if (CollUtil.isNotEmpty(removeIdList)) {
            venueAreaMapper.deleteBatchIds(removeIdList);
        }
        log.info("门店区域同步成功，sysUserId={}，venueId={}，区域数={}", sysUserId, venueId, areaList.size());
    }
}
