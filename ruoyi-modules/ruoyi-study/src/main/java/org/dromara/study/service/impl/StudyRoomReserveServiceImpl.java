package org.dromara.study.service.impl;

import org.dromara.common.core.exception.ServiceException;
import cn.hutool.core.collection.CollUtil;
import org.dromara.study.model.dto.client.StudyRoomSeatAreaClientRespDTO;
import org.dromara.study.model.dto.StudyRoomSeatAreaOptionDTO;
import org.dromara.study.model.dto.client.StudyRoomSeatMapClientRespDTO;
import org.dromara.study.model.dto.StudyRoomSeatOptionDTO;
import org.dromara.study.model.dto.client.StudyRoomSeatQueryClientReqDTO;
import org.dromara.study.service.StudyRoomReserveService;
import org.dromara.study.service.client.StudyRoomReserveClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * 自习室预约域业务服务实现：基于透传服务提供派生数据。
 */
@Service
@RequiredArgsConstructor
public class StudyRoomReserveServiceImpl implements StudyRoomReserveService {

    private final StudyRoomReserveClientService reserveClientService;

    @Override
    public List<StudyRoomSeatAreaOptionDTO> listSeatOptions(Long venueId) {
        StudyRoomSeatQueryClientReqDTO seatQueryClientReqDTO = new StudyRoomSeatQueryClientReqDTO();
        seatQueryClientReqDTO.setVenueId(venueId);
        seatQueryClientReqDTO.setReserveDateStr(LocalDate.now());
        seatQueryClientReqDTO.setReserveAnotherFlag(0);
        StudyRoomSeatMapClientRespDTO seatMapClientRespDTO = reserveClientService.reserveV2SeatList(seatQueryClientReqDTO);
        if (seatMapClientRespDTO == null) { throw new ServiceException("未查询到门店座位信息"); }

        List<StudyRoomSeatAreaOptionDTO> seatAreaOptionDTOList = new ArrayList<>();
        for (StudyRoomSeatAreaClientRespDTO seatAreaClientRespDTO : CollUtil.emptyIfNull(seatMapClientRespDTO.getVenueAreaList())) {
            List<StudyRoomSeatOptionDTO> seatOptionList = CollUtil.emptyIfNull(seatAreaClientRespDTO.getVenueAreaSeatList()).stream()
                    .map(seatDTO -> {
                        StudyRoomSeatOptionDTO seatOptionDTO = new StudyRoomSeatOptionDTO();
                        seatOptionDTO.setSeatId(seatDTO.getId());
                        seatOptionDTO.setSeatNumber(seatDTO.getSeatNumber());
                        seatOptionDTO.setSeatReserveState(seatDTO.getSeatReserveState());
                        seatOptionDTO.setSeatReserveDesc(seatDTO.getSeatReserveDesc());
                        return seatOptionDTO;
                    })
                    .toList();

            StudyRoomSeatAreaOptionDTO areaOptionDTO = new StudyRoomSeatAreaOptionDTO();
            areaOptionDTO.setAreaId(seatAreaClientRespDTO.getId());
            areaOptionDTO.setAreaName(seatAreaClientRespDTO.getAreaName());
            areaOptionDTO.setSeatList(seatOptionList);
            seatAreaOptionDTOList.add(areaOptionDTO);
        }
        return seatAreaOptionDTOList;
    }
}
