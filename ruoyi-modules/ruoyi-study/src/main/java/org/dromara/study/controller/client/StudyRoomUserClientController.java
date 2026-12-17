package org.dromara.study.controller.client;

import org.dromara.common.web.core.BaseController;
import org.dromara.study.model.dto.client.StudyRoomUpdateUserInfoClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomUserDetailClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserFeeClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserIndexClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomUserSignListClientRespDTO;
import org.dromara.study.domain.vo.StudyRoomUserDetailVO;
import org.dromara.study.domain.vo.StudyRoomUserFeeVO;
import org.dromara.study.domain.vo.StudyRoomUserIndexVO;
import org.dromara.study.domain.vo.StudyRoomUserSignListVO;
import org.dromara.study.service.client.StudyRoomUserClientService;
import org.dromara.common.core.utils.MapstructUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.dromara.common.core.domain.R;

/**
 * 自习室用户域接口：资料、费用、签到记录
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/study/user")
public class StudyRoomUserClientController extends BaseController {

    private final StudyRoomUserClientService userClientService;

    /**
     * 用户概览：头像、手机号、累计签到次数、累计学习时长
     */
    @GetMapping(value = "/index")
    public R<StudyRoomUserIndexVO> userIndex() {
        StudyRoomUserIndexClientRespDTO userIndexDTO = userClientService.userIndex();
        StudyRoomUserIndexVO userIndexVO = MapstructUtils.convert(userIndexDTO, StudyRoomUserIndexVO.class);
        return R.ok(userIndexVO);
    }

    /**
     * 用户详情
     */
    @GetMapping(value = "/detail")
    public R<StudyRoomUserDetailVO> userDetail() {
        StudyRoomUserDetailClientRespDTO userDetailDTO = userClientService.userDetail();
        StudyRoomUserDetailVO userDetailVO = MapstructUtils.convert(userDetailDTO, StudyRoomUserDetailVO.class);
        return R.ok(userDetailVO);
    }

    /**
     * 欠费 / 当前签到状态
     */
    @GetMapping(value = "/fee")
    public R<StudyRoomUserFeeVO> userFee() {
        StudyRoomUserFeeClientRespDTO userFeeDTO = userClientService.userFee();
        StudyRoomUserFeeVO userFeeVO = MapstructUtils.convert(userFeeDTO, StudyRoomUserFeeVO.class);
        return R.ok(userFeeVO);
    }

    /**
     * 修改资料
     */
    @PostMapping(value = "/update-info")
    public R<Integer> updateUserInfo(@RequestBody StudyRoomUpdateUserInfoClientReqDTO form) {
        Integer result = userClientService.updateUserInfo(form);
        return R.ok(result);
    }

    /**
     * 签到记录列表（最近 N 条），id 传 0 即可
     */
    @GetMapping(value = "/sign/list")
    public R<StudyRoomUserSignListVO> userSignList(@RequestParam(value = "id") Long id) {
        StudyRoomUserSignListClientRespDTO signListDTO = userClientService.userSignList(id);
        StudyRoomUserSignListVO signListVO = MapstructUtils.convert(signListDTO, StudyRoomUserSignListVO.class);
        return R.ok(signListVO);
    }

    /**
     * 更早的签到记录（分页续拉，无入参）
     */
    @GetMapping(value = "/sign/list/more")
    public R<StudyRoomUserSignListVO> userSignListMore() {
        StudyRoomUserSignListClientRespDTO signListDTO = userClientService.userSignListMore();
        StudyRoomUserSignListVO signListVO = MapstructUtils.convert(signListDTO, StudyRoomUserSignListVO.class);
        return R.ok(signListVO);
    }
}
