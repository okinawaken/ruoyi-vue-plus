package org.dromara.study.service.impl;

import org.dromara.common.core.exception.ServiceException;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.json.utils.JsonUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.study.constant.StudyRoomCacheConstants;
import org.dromara.study.domain.StudyRoomPackageDO;
import org.dromara.study.domain.StudyRoomPackageVenueAreaDO;
import org.dromara.study.enums.StudyRoomPackageOnSaleStatusEnum;
import org.dromara.study.enums.StudyRoomPackageTypeEnum;
import org.dromara.study.mapper.StudyRoomPackageMapper;
import org.dromara.study.mapper.StudyRoomPackageVenueAreaMapper;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageDetailClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageListClientReqDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageListClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomBuyV2PackageOptClientRespDTO;
import org.dromara.study.model.dto.client.StudyRoomIdNameClientRespDTO;
import org.dromara.study.model.dto.StudyRoomPackageBatchReqDTO;
import org.dromara.study.model.dto.StudyRoomPackageDurationOptionDTO;
import org.dromara.study.model.dto.StudyRoomPackageFilterOptionsDTO;
import org.dromara.study.model.dto.StudyRoomPackageInfoDTO;
import org.dromara.study.model.dto.StudyRoomPackageTypeOptionDTO;
import org.dromara.study.model.dto.StudyRoomPackageVenueAreaDTO;
import org.dromara.study.model.dto.StudyRoomPackageVenueAreaOptionDTO;
import org.dromara.study.model.dto.StudyRoomPackageVenueDetailDTO;
import org.dromara.study.model.dto.client.StudyRoomPackageItemClientRespDTO;
import org.dromara.study.model.query.StudyRoomPackageQuery;
import org.dromara.study.service.StudyRoomPackageService;
import org.dromara.study.service.client.StudyRoomPackageClientService;
import org.dromara.study.service.client.StudyRoomPackageV2ClientService;
import com.baomidou.lock.LockInfo;
import com.baomidou.lock.LockTemplate;
import jakarta.annotation.Resource;
import org.springframework.core.task.TaskExecutor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

@Slf4j
@Service
@RequiredArgsConstructor
public class StudyRoomPackageServiceImpl implements StudyRoomPackageService {

    @Resource(name = "applicationTaskExecutor")
    private TaskExecutor taskExecutor;
    private final StudyRoomPackageClientService packageClientService;
    private final TransactionTemplate transactionTemplate;
    private final StudyRoomPackageV2ClientService packageV2ClientService;
    private final StudyRoomPackageMapper packageMapper;
    private final StudyRoomPackageVenueAreaMapper packageVenueAreaMapper;
    private final LockTemplate lockTemplate;

    @Override
    public TableDataInfo<StudyRoomPackageInfoDTO> page(PageQuery pageQuery, StudyRoomPackageQuery query) {
        LambdaQueryWrapper<StudyRoomPackageDO> wrapper = this.buildPackageFilterWrapper(query);
        if (Objects.isNull(wrapper)) {
            return TableDataInfo.build();
        }
        wrapper.orderByAsc(StudyRoomPackageDO::getPrice)
                .orderByDesc(StudyRoomPackageDO::getPackageId);
        Page<StudyRoomPackageInfoDTO> resultPage = packageMapper.selectVoPage(pageQuery.build(), wrapper, StudyRoomPackageInfoDTO.class);

        List<Long> packageIdList = resultPage.getRecords().stream()
                .map(StudyRoomPackageInfoDTO::getPackageId)
                .toList();
        List<StudyRoomPackageVenueAreaDO> venueAreaRelationList = CollUtil.isEmpty(packageIdList)
                ? new ArrayList<>()
                : packageVenueAreaMapper.selectList(Wrappers.<StudyRoomPackageVenueAreaDO>lambdaQuery()
                .in(StudyRoomPackageVenueAreaDO::getPackageId, packageIdList));
        Map<Long, Map<Long, List<StudyRoomPackageVenueAreaDO>>> venueAreaRelationMap = venueAreaRelationList.stream()
                .collect(Collectors.groupingBy(StudyRoomPackageVenueAreaDO::getPackageId, LinkedHashMap::new,
                        Collectors.groupingBy(StudyRoomPackageVenueAreaDO::getVenueId, LinkedHashMap::new, Collectors.toList())));
        resultPage.getRecords().forEach(packageInfoDTO -> {
            Map<Long, List<StudyRoomPackageVenueAreaDO>> venueAreaMap = venueAreaRelationMap.getOrDefault(packageInfoDTO.getPackageId(), new LinkedHashMap<>());
            this.fillVenueInfo(packageInfoDTO, venueAreaMap);
        });
        return TableDataInfo.build(resultPage);
    }

    @Override
    public StudyRoomPackageInfoDTO get(Long packageId) {
        StudyRoomPackageInfoDTO packageInfoDTO = packageMapper.selectVoOne(Wrappers.<StudyRoomPackageDO>lambdaQuery()
                .eq(StudyRoomPackageDO::getPackageId, packageId), StudyRoomPackageInfoDTO.class);
        if (packageInfoDTO == null) {
            throw new ServiceException("套餐记录不存在");
        }
        List<StudyRoomPackageVenueAreaDO> venueAreaRelationList = packageVenueAreaMapper.selectList(
                Wrappers.<StudyRoomPackageVenueAreaDO>lambdaQuery()
                        .eq(StudyRoomPackageVenueAreaDO::getPackageId, packageId));
        Map<Long, List<StudyRoomPackageVenueAreaDO>> venueAreaaRelationMap = venueAreaRelationList.stream()
                .collect(Collectors.groupingBy(StudyRoomPackageVenueAreaDO::getVenueId, LinkedHashMap::new, Collectors.toList()));
        return this.fillVenueInfo(packageInfoDTO, venueAreaaRelationMap);
    }

    @Override
    public StudyRoomPackageFilterOptionsDTO getFilterOptions(StudyRoomPackageQuery query) {
        StudyRoomPackageFilterOptionsDTO optionsDTO = new StudyRoomPackageFilterOptionsDTO();
        optionsDTO.setPackageTypes(this.buildPackageTypeOptions());
        optionsDTO.setVenues(this.buildVenueOptions());
        optionsDTO.setDurations(this.buildDurationOptions(query));
        return optionsDTO;
    }

    @Override
    public void batchGenerate(Long sysUserId, StudyRoomPackageBatchReqDTO req) {
        String tenantId = TenantHelper.getTenantId();
        taskExecutor.execute(() -> TenantHelper.dynamic(tenantId, () -> {
            String lockKey = StudyRoomCacheConstants.Lock.PACKAGE_BATCH_GENERATE;
            LockInfo lockInfo = lockTemplate.lock(lockKey, -1L, 5000L);
            if (Objects.isNull(lockInfo)) {
                log.error("套餐批量生成任务正在执行中，本次触发已忽略，sysUserId={}，req={}", sysUserId, JsonUtils.toJsonString(req));
                return;
            }
            try {
                StudyRoomBuyV2PackageListClientRespDTO packageListRespDTO = packageV2ClientService.buyV2PackageList(sysUserId, new StudyRoomBuyV2PackageListClientReqDTO());
                Set<Long> onSalePackageIdSet = CollUtil.emptyIfNull(packageListRespDTO.getPackageList()).stream().map(StudyRoomPackageItemClientRespDTO::getId).collect(Collectors.toSet());
                List<Long> packageIdList = LongStream.rangeClosed(req.getStartPackageId(), req.getEndPackageId())
                        .boxed()
                        .toList();
                CompletableFuture<?>[] futureList = ListUtil.split(packageIdList, 1000).stream()
                        .map(subPackageIdList -> CompletableFuture.runAsync(() -> TenantHelper.dynamic(tenantId, () -> subPackageIdList.forEach(packageId -> this.doExecute(sysUserId, packageId, onSalePackageIdSet))), taskExecutor))
                        .toArray(CompletableFuture[]::new);
                CompletableFuture.allOf(futureList).join();
            } catch (Exception e) {
                log.error("套餐批量生成任务执行失败，sysUserId={}，req={}", sysUserId, JsonUtils.toJsonString(req), e);
            } finally {
                lockTemplate.releaseLock(lockInfo);
            }
        }));
    }

    @Override
    public void syncNewPackages(Long sysUserId) {
        String tenantId = TenantHelper.getTenantId();
        taskExecutor.execute(() -> TenantHelper.dynamic(tenantId, () -> {
            String lockKey = StudyRoomCacheConstants.Lock.PACKAGE_BATCH_GENERATE;
            LockInfo lockInfo = lockTemplate.lock(lockKey, -1L, 5000L);
            if (Objects.isNull(lockInfo)) {
                log.error("套餐每日同步任务正在执行中，本次触发已忽略，sysUserId={}", sysUserId);
                return;
            }
            try {
                StudyRoomBuyV2PackageListClientRespDTO packageListRespDTO = packageV2ClientService.buyV2PackageList(sysUserId, new StudyRoomBuyV2PackageListClientReqDTO());
                Set<Long> onSalePackageIdSet = CollUtil.emptyIfNull(packageListRespDTO.getPackageList()).stream().map(StudyRoomPackageItemClientRespDTO::getId).collect(Collectors.toSet());
                StudyRoomPackageDO lastPackage = packageMapper.selectOne(Wrappers.<StudyRoomPackageDO>lambdaQuery()
                        .orderByDesc(StudyRoomPackageDO::getPackageId)
                        .last("LIMIT 1"));
                Long maxPackageId = Objects.isNull(lastPackage) ? null : lastPackage.getPackageId();
                long currentPackageId = Objects.isNull(maxPackageId) ? 1L : maxPackageId + 1;
                while (true) {
                    this.doExecute(sysUserId, currentPackageId, onSalePackageIdSet);
                    StudyRoomPackageDO existPackageDO = this.findByPackageId(currentPackageId);
                    if (Objects.isNull(existPackageDO)) {
                        break;
                    }
                    currentPackageId++;
                }
            } catch (Exception e) {
                log.error("套餐每日同步任务执行失败，sysUserId={}", sysUserId, e);
            } finally {
                lockTemplate.releaseLock(lockInfo);
            }
        }));
    }

    private LambdaQueryWrapper<StudyRoomPackageDO> buildPackageFilterWrapper(StudyRoomPackageQuery query) {
        LambdaQueryWrapper<StudyRoomPackageDO> wrapper = Wrappers.<StudyRoomPackageDO>lambdaQuery()
                .like(StrUtil.isNotEmpty(query.getPackageName()), StudyRoomPackageDO::getPackageName, query.getPackageName())
                .in(CollUtil.isNotEmpty(query.getPackageType()), StudyRoomPackageDO::getPackageType, query.getPackageType())
                .eq(Objects.nonNull(query.getOnSale()), StudyRoomPackageDO::getOnSale, query.getOnSale())
                .le(Objects.nonNull(query.getMaxTotalHours()), StudyRoomPackageDO::getTotalHours, query.getMaxTotalHours())
                .le(Objects.nonNull(query.getMaxPrice()), StudyRoomPackageDO::getPrice, query.getMaxPrice());
        if (Objects.nonNull(query.getVenueId()) || CollUtil.isNotEmpty(query.getVenueAreaId())) {
            List<Long> venueAreaPackageIdList = this.listPackageIdsByVenue(query);
            if (CollUtil.isEmpty(venueAreaPackageIdList)) {
                return null;
            }
            wrapper.in(StudyRoomPackageDO::getPackageId, venueAreaPackageIdList);
        }
        return wrapper;
    }

    private List<Long> listPackageIdsByVenue(StudyRoomPackageQuery query) {
        LambdaQueryWrapper<StudyRoomPackageVenueAreaDO> wrapper = Wrappers.<StudyRoomPackageVenueAreaDO>lambdaQuery()
                .select(StudyRoomPackageVenueAreaDO::getPackageId)
                .eq(Objects.nonNull(query.getVenueId()), StudyRoomPackageVenueAreaDO::getVenueId, query.getVenueId())
                .in(CollUtil.isNotEmpty(query.getVenueAreaId()), StudyRoomPackageVenueAreaDO::getAreaId, query.getVenueAreaId())
                .groupBy(StudyRoomPackageVenueAreaDO::getPackageId);
        return packageVenueAreaMapper.selectObjs(wrapper).stream()
                .map(Convert::toLong)
                .filter(Objects::nonNull)
                .toList();
    }

    private StudyRoomPackageDO findByPackageId(Long packageId) {
        return packageMapper.selectOne(Wrappers.<StudyRoomPackageDO>lambdaQuery()
                .eq(StudyRoomPackageDO::getPackageId, packageId));
    }

    private void doExecute(Long sysUserId, Long packageId, Set<Long> onSalePackageIdSet) {
        try {
            StudyRoomBuyV2PackageDetailClientRespDTO detailDTO = packageV2ClientService.buyV2PackageDetail(sysUserId, packageId);
            StudyRoomPackageDO existPackageDO = this.findByPackageId(packageId);

            StudyRoomPackageDO packageDO = Objects.nonNull(existPackageDO) ? existPackageDO : new StudyRoomPackageDO();
            packageDO.setPackageId(packageId);
            packageDO.setPackageName(detailDTO.getPackageName());
            packageDO.setPackageType(detailDTO.getPackageType());
            packageDO.setOnSale(onSalePackageIdSet.contains(packageId) ? StudyRoomPackageOnSaleStatusEnum.ON_SALE.getValue() : StudyRoomPackageOnSaleStatusEnum.NOT_ON_SALE.getValue());
            packageDO.setPrice(detailDTO.getPackageAccountPriceYuan());
            packageDO.setOriginalPrice(detailDTO.getOriginalPriceYuan());
            packageDO.setTotalHours(this.calculateTotalHours(detailDTO.getConsumeUseNumDesc()));
            packageDO.setMaxPerBuyNum(detailDTO.getMaxPerBuyNum());

            List<StudyRoomPackageVenueAreaDO> venueAreaRelationList = CollUtil.emptyIfNull(detailDTO.getVenueList()).stream()
                    .flatMap(venue -> CollUtil.emptyIfNull(venue.getVenueAreaList()).stream()
                            .map(area -> {
                                StudyRoomPackageVenueAreaDO relationDO = new StudyRoomPackageVenueAreaDO();
                                relationDO.setPackageId(packageId);
                                relationDO.setPackageName(detailDTO.getPackageName());
                                relationDO.setVenueId(venue.getId());
                                relationDO.setVenueName(venue.getVenueName());
                                relationDO.setAreaId(area.getId());
                                relationDO.setAreaName(area.getAreaName());
                                return relationDO;
                            }))
                    .toList();

            transactionTemplate.executeWithoutResult(status -> {
                if (Objects.isNull(packageDO.getId())) {
                    packageMapper.insert(packageDO);
                } else {
                    packageMapper.updateById(packageDO);
                }
                packageVenueAreaMapper.delete(Wrappers.<StudyRoomPackageVenueAreaDO>lambdaQuery()
                        .eq(StudyRoomPackageVenueAreaDO::getPackageId, packageId));
                if (CollUtil.isNotEmpty(venueAreaRelationList)) {
                    packageVenueAreaMapper.insertBatch(venueAreaRelationList);
                }
            });
            log.info("套餐记录生成成功，sysUserId={}，packageId={}", sysUserId, packageId);
        } catch (Exception e) {
            log.error("套餐记录生成失败，sysUserId={}，packageId={}", sysUserId, packageId, e);
        }
    }

    /**
     * 按上游可用时长说明换算总小时数。
     */
    private Integer calculateTotalHours(String consumeUseNumDesc) {
        try {
            Matcher matcher = Pattern.compile("(\\d+)\\s*(小时|天|月|次)").matcher(consumeUseNumDesc);
            if (matcher.find()) {
                int quantity = Integer.parseInt(matcher.group(1));
                return switch (matcher.group(2)) {
                    case "小时" -> quantity;
                    case "天" -> quantity * 24;
                    case "月" -> quantity * 720;
                    default -> 0;
                };
            }
            return 0;
        } catch (Exception e) {
            return 0;
        }
    }

    private List<StudyRoomPackageTypeOptionDTO> buildPackageTypeOptions() {
        Map<String, StudyRoomPackageTypeOptionDTO> optionMap = new LinkedHashMap<>();
        for (StudyRoomPackageTypeEnum packageType : StudyRoomPackageTypeEnum.values()) {
            StudyRoomPackageTypeOptionDTO optionDTO = optionMap.computeIfAbsent(packageType.getDescription(), packageTypeName -> {
                StudyRoomPackageTypeOptionDTO newOptionDTO = new StudyRoomPackageTypeOptionDTO();
                newOptionDTO.setPackageTypeName(packageTypeName);
                newOptionDTO.setPackageTypeValues(new ArrayList<>());
                return newOptionDTO;
            });
            optionDTO.getPackageTypeValues().add(packageType.getValue());
        }
        return new ArrayList<>(optionMap.values());
    }

    private List<StudyRoomPackageVenueDetailDTO> buildVenueOptions() {
        StudyRoomBuyV2PackageOptClientRespDTO packageOptDTO = packageClientService.buyV2PackageOptList(null, null);
        Set<Long> venueIdSet = CollUtil.emptyIfNull(packageOptDTO.getVenueList()).stream()
                .map(StudyRoomIdNameClientRespDTO::getId)
                .collect(Collectors.toSet());
        if (CollUtil.isEmpty(venueIdSet)) {
            return new ArrayList<>();
        }
        List<StudyRoomPackageVenueAreaOptionDTO> venueAreaOptionList = packageVenueAreaMapper.selectVoList(
                Wrappers.<StudyRoomPackageVenueAreaDO>lambdaQuery()
                        .select(StudyRoomPackageVenueAreaDO::getVenueId, StudyRoomPackageVenueAreaDO::getVenueName,
                                StudyRoomPackageVenueAreaDO::getAreaId, StudyRoomPackageVenueAreaDO::getAreaName)
                        .in(StudyRoomPackageVenueAreaDO::getVenueId, venueIdSet)
                        .groupBy(StudyRoomPackageVenueAreaDO::getVenueId, StudyRoomPackageVenueAreaDO::getVenueName,
                                StudyRoomPackageVenueAreaDO::getAreaId, StudyRoomPackageVenueAreaDO::getAreaName),
                StudyRoomPackageVenueAreaOptionDTO.class);
        Map<Long, List<StudyRoomPackageVenueAreaOptionDTO>> venueAreaOptionMap = venueAreaOptionList.stream()
                .collect(Collectors.groupingBy(StudyRoomPackageVenueAreaOptionDTO::getVenueId, LinkedHashMap::new, Collectors.toList()));
        return venueAreaOptionMap.values().stream()
                .map(venueAreaOptions -> {
                    List<StudyRoomPackageVenueAreaDTO> venueAreaDTOList = venueAreaOptions.stream()
                            .map(venueAreaOption -> {
                                StudyRoomPackageVenueAreaDTO venueAreaDTO = new StudyRoomPackageVenueAreaDTO();
                                venueAreaDTO.setAreaId(venueAreaOption.getAreaId());
                                venueAreaDTO.setAreaName(venueAreaOption.getAreaName());
                                return venueAreaDTO;
                            })
                            .toList();

                    StudyRoomPackageVenueAreaOptionDTO firstOption = venueAreaOptions.get(0);
                    StudyRoomPackageVenueDetailDTO venueDTO = new StudyRoomPackageVenueDetailDTO();
                    venueDTO.setVenueId(firstOption.getVenueId());
                    venueDTO.setVenueName(firstOption.getVenueName());
                    venueDTO.setVenueAreaList(venueAreaDTOList);
                    return venueDTO;
                })
                .toList();
    }

    private List<StudyRoomPackageDurationOptionDTO> buildDurationOptions(StudyRoomPackageQuery query) {
        LambdaQueryWrapper<StudyRoomPackageDO> wrapper = this.buildPackageFilterWrapper(query);
        if (Objects.isNull(wrapper)) {
            return new ArrayList<>();
        }
        wrapper.select(StudyRoomPackageDO::getTotalHours)
                .groupBy(StudyRoomPackageDO::getTotalHours);
        return packageMapper.selectObjs(wrapper).stream()
                .map(Convert::toInt)
                .filter(Objects::nonNull)
                .map(totalHours -> {
                    StudyRoomPackageDurationOptionDTO optionDTO = new StudyRoomPackageDurationOptionDTO();
                    optionDTO.setHours(totalHours);
                    if (totalHours < 24) {
                        optionDTO.setLabel(totalHours + " 小时以内");
                    } else if (totalHours <= 30 * 24) {
                        optionDTO.setLabel(NumberUtil.div((Number) totalHours, 24, 1).stripTrailingZeros().toPlainString() + " 天以内");
                    } else {
                        optionDTO.setLabel(NumberUtil.div((Number) totalHours, 30 * 24, 1).stripTrailingZeros().toPlainString() + " 个月以内");
                    }
                    return optionDTO;
                })
                .toList();
    }

    private StudyRoomPackageInfoDTO fillVenueInfo(StudyRoomPackageInfoDTO packageInfoDTO,
                                                         Map<Long, List<StudyRoomPackageVenueAreaDO>> venueAreaRelationMap) {
        List<StudyRoomPackageVenueDetailDTO> venueDTOList = venueAreaRelationMap.values().stream()
                .map(venueAreaRelations -> {
                    List<StudyRoomPackageVenueAreaDTO> venueAreaDTOList = venueAreaRelations.stream()
                            .map(venueAreaRelationDO -> {
                                StudyRoomPackageVenueAreaDTO venueAreaDTO = new StudyRoomPackageVenueAreaDTO();
                                venueAreaDTO.setAreaId(venueAreaRelationDO.getAreaId());
                                venueAreaDTO.setAreaName(venueAreaRelationDO.getAreaName());
                                return venueAreaDTO;
                            })
                            .toList();

                    StudyRoomPackageVenueAreaDO firstRelation = venueAreaRelations.get(0);
                    StudyRoomPackageVenueDetailDTO venueDTO = new StudyRoomPackageVenueDetailDTO();
                    venueDTO.setVenueId(firstRelation.getVenueId());
                    venueDTO.setVenueName(firstRelation.getVenueName());
                    venueDTO.setVenueAreaList(venueAreaDTOList);
                    return venueDTO;
                })
                .toList();

        packageInfoDTO.setVenueCount(CollUtil.size(venueDTOList));
        packageInfoDTO.setVenueList(venueDTOList);
        return packageInfoDTO;
    }
}
