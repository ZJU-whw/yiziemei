package com.tl.bjts.swgl.dzba.service.strategy.catalog;

import com.tl.bjts.swgl.dzba.biz.schedule.CatalogDataAccess;
import com.tl.bjts.swgl.dzba.dao.catalog.CatalogBaseMapper;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.ResultCode;
import com.tl.bjts.swgl.dzba.model.domain.Nsrxx;
import com.tl.bjts.swgl.dzba.model.domain.inspect.InspectBusinessCollect;
import com.tl.bjts.swgl.dzba.model.domain.inspect.InspectBusinessDB;
import com.tl.bjts.swgl.dzba.model.domain.trigger.EntryIdDeclareInfo;
import com.tl.bjts.swgl.dzba.model.domain.trigger.HgbgdInfo;
import com.tl.bjts.swgl.dzba.model.domain.trigger.RecordFirst;
import com.tl.bjts.swgl.dzba.model.dto.inspect.edit.InspectAvailableListDTO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.edit.InspectAvailableListVO;
import com.tl.bjts.swgl.dzba.service.impl.RecordTriggerServiceImpl;
import com.tl.bjts.swgl.dzba.utils.SbywbEnum;
import com.tl.bjts.swgl.dzba.utils.SnippetUtils;
import com.tl.bjts.swgl.dzba.utils.TlConstUtil;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.StringUtils;
import com.tl.common.utils.SpringContextUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @描述: 便捷退税4.0版本备案目录策略类(从金三获取)
 * @作者: likun
 * @时间: 2021/6/4 19:11
 */
@Service
public class Bjts4JsCatalogStrategy implements ICatalogStrategy {
    private static Bjts4JsCatalogStrategy bjts4JsCatalogStrategy;

    public static synchronized ICatalogStrategy instance(){
        if (bjts4JsCatalogStrategy == null){
            bjts4JsCatalogStrategy = new Bjts4JsCatalogStrategy();
        }
        return bjts4JsCatalogStrategy;
    }

    @Deprecated
    @SuppressWarnings("已停止使用，目前使用generateCatalogFirstV2")
    @Override
    public List<RecordFirst> generateCatalogFirst(String jsCombo, String sbywbDm) {
        // 金三查询参数组合(命名规范：登记序号|所属时期|申报批次)
        String [] jsComboArr = jsCombo.split("\\|");
        String djxh = jsComboArr[0];
        SbywbEnum sbbdmEnum = SbywbEnum.getMapperNameBySbbdm(sbywbDm);
        if (sbbdmEnum == null){
            throw new BusinessException(ResultCode.VALID_SBBDM);
        }
        String mapperName = sbbdmEnum.getMapperName();
        CatalogBaseMapper catalogBaseMapper = (CatalogBaseMapper)SpringContextUtil.getBean(mapperName);

        List<String> entryIdList = ((CatalogDataAccess)SpringContextUtil.getBean("catalogDataAccess")).entryIdListBjts4Js(jsCombo, catalogBaseMapper);
        if(CollectionUtils.isEmpty(entryIdList)){
            return null;
        }
        //备案单证目录列表
        List<RecordFirst> recordFirsts = new ArrayList<>();
        entryIdList.stream().forEach(item -> {
            RecordFirst recordFirst = new RecordFirst();
            List<EntryIdDeclareInfo> entryIdDeclareInfos = ((CatalogDataAccess)SpringContextUtil.getBean("catalogDataAccess")).oneEntryIdDeclareBjts4Js(jsCombo,item,catalogBaseMapper);
            if(CollectionUtils.isEmpty(entryIdDeclareInfos)){
                return;
            }

            recordFirst.setEntryId(item);
            //分别获取不为空的出口发票、进货发票、业务类型、申报序号的列表
            List<EntryIdDeclareInfo> ckfpNoList =  entryIdDeclareInfos.stream().filter((EntryIdDeclareInfo info) -> !StringUtils.isEmpty(info.getCkfpNo())).collect(Collectors.toList());
            List<EntryIdDeclareInfo> jhfpNoList =  entryIdDeclareInfos.stream().filter((EntryIdDeclareInfo info) -> !StringUtils.isEmpty(info.getJhfpNo())).collect(Collectors.toList());
            List<EntryIdDeclareInfo> ywlxCodeList = entryIdDeclareInfos.stream().filter((EntryIdDeclareInfo info) -> !StringUtils.isEmpty(info.getYwlxCode())).collect(Collectors.toList());
            List<EntryIdDeclareInfo> ywlxNameList = entryIdDeclareInfos.stream().filter((EntryIdDeclareInfo info) -> !StringUtils.isEmpty(info.getYwlxName())).collect(Collectors.toList());
            List<EntryIdDeclareInfo> sbxhList = entryIdDeclareInfos.stream().filter((EntryIdDeclareInfo info) -> !StringUtils.isEmpty(info.getSbxh())).collect(Collectors.toList());

            //出口发票
            if(!CollectionUtils.isEmpty(ckfpNoList)){
                //去重
                List<String> ckfpNoStrList = ckfpNoList.stream().map(EntryIdDeclareInfo :: getCkfpNo).distinct().collect(Collectors.toList());
                if(!CollectionUtils.isEmpty(ckfpNoStrList)){
                    //以逗号隔开
                    recordFirst.setCkfpNo( SnippetUtils.cutStringByU8(ckfpNoStrList.stream().collect(Collectors.joining(",")),TlConstUtil.MAX_LENGTH_3000));
                }
            }

            //进货发票
            if(!CollectionUtils.isEmpty(jhfpNoList)){
                //去重
                List<String> jhfpNoStrList = jhfpNoList.stream().map(EntryIdDeclareInfo :: getJhfpNo).distinct().collect(Collectors.toList());
                if(!CollectionUtils.isEmpty(jhfpNoStrList)){
                    //以逗号隔开
                    recordFirst.setJhfpNo( SnippetUtils.cutStringByU8(jhfpNoStrList.stream().collect(Collectors.joining(",")),TlConstUtil.MAX_LENGTH_3000));
                }
            }

            //业务类型代码
            if(!CollectionUtils.isEmpty(ywlxCodeList)){
                //去重
                List<String> ywlxCodeStrList = ywlxCodeList.stream().map(EntryIdDeclareInfo :: getYwlxCode).distinct().collect(Collectors.toList());
                if(!CollectionUtils.isEmpty(ywlxCodeStrList)){
                    //以逗号隔开
                    recordFirst.setYwlxCode(SnippetUtils.cutStringByU8(ywlxCodeStrList.get(0),TlConstUtil.MAX_LENGTH_30));
                }
            }

            //业务类型名称
            if(!CollectionUtils.isEmpty(ywlxNameList)){
                //去重
                List<String> ywlxNameStrList = ywlxCodeList.stream().map(EntryIdDeclareInfo :: getYwlxName).distinct().collect(Collectors.toList());
                if(!CollectionUtils.isEmpty(ywlxNameStrList)){
                    //以逗号隔开
                    recordFirst.setYwlxName(SnippetUtils.cutStringByU8(ywlxNameStrList.get(0),TlConstUtil.MAX_LENGTH_50));
                }
            }

            // 申报序号
            if (!CollectionUtils.isEmpty(sbxhList)){
                // 获取最小的申报序号
                recordFirst.setSbxh((sbxhList.stream().min(Comparator.comparing(EntryIdDeclareInfo::getSbxh)).get()).getSbxh());
            }

            //金额、税额求和
            recordFirst.setJe(entryIdDeclareInfos.stream().map(EntryIdDeclareInfo :: getJe).reduce(BigDecimal.ZERO,BigDecimal :: add));
            recordFirst.setSe(entryIdDeclareInfos.stream().map(EntryIdDeclareInfo :: getSe).reduce(BigDecimal.ZERO,BigDecimal :: add));

            //获取报关单相关信息
            HgbgdInfo hgbgdInfo = SpringContextUtil.getBean(RecordTriggerServiceImpl.class).getBgdData4(djxh,item);

            //备案业务数据增加报关单信息
            if(hgbgdInfo != null){
                SpringContextUtil.getBean(RecordTriggerServiceImpl.class).recordFirstAddHgbgdInfo(recordFirst,hgbgdInfo);
            }
            recordFirsts.add(recordFirst);
        });
        return recordFirsts;
    }

    @Override
    public List<InspectAvailableListVO> inspectAvailableList(InspectAvailableListDTO dto, String sbywbDm) {
        //处理申报批次
        String sbpc = dto.getSbpc();
        if(!StringUtils.isEmpty(sbpc)){
            dto.setSbpcI(Integer.parseInt(dto.getSbpc()));
        }
        SbywbEnum sbbdmEnum = SbywbEnum.getMapperNameBySbbdm(sbywbDm);
        if (sbbdmEnum == null){
            throw new BusinessException(ResultCode.VALID_SBBDM);
        }
        String mapperName = sbbdmEnum.getMapperName();
        return ((CatalogDataAccess)SpringContextUtil.getBean("catalogDataAccess")).inspectAvailableListBjts4Js(dto,(CatalogBaseMapper) SpringContextUtil.getBean(mapperName));
    }

    @Override
    public List<RecordFirst> generateCatalogFirstV2(InspectAvailableListDTO dto, String sbywbDm, String includeGcb, String includeDlzm) {
        List<RecordFirst> recordFirsts = new ArrayList<>();
        // 数据库中获取核查业务数据
        List<InspectBusinessDB> inspectBusinessDBS = listInspectBusiness(dto,sbywbDm,includeGcb,includeDlzm);
        if (inspectBusinessDBS != null && !CollectionUtils.isEmpty(inspectBusinessDBS)){
            //  校验并处理字典表中文长度
            for (InspectBusinessDB businessDB : inspectBusinessDBS){
                RecordFirst recordFirst = new RecordFirst();
                SpringContextUtil.getBean(RecordTriggerServiceImpl.class).correctDictNameLength(businessDB);
                BeanUtils.copyProperties(businessDB,recordFirst);
                recordFirsts.add(recordFirst);
            }
        }
        return recordFirsts;
    }

    @Override
    public List<RecordFirst> generateCatalogFirstV2(String jsCombo, String sbywbDm, String includeGcb, String includeDlzm) {
        InspectAvailableListDTO dto = new InspectAvailableListDTO();
        // 金三查询参数组合(命名规范：登记序号|所属时期|申报批次)
        String [] jsComboArr = jsCombo.split("\\|");
        dto.setDjxh(jsComboArr[0]);
        dto.setSssq(jsComboArr[1]);
        dto.setSbpc(jsComboArr[2]);
        return generateCatalogFirstV2(dto,sbywbDm,includeGcb,includeDlzm);
    }

    @Override
    public List<InspectAvailableListVO> inspectAvailableListV2(InspectAvailableListDTO dto, String sbywbDm, String includeGcb, String includeDlzm) {
        List<InspectAvailableListVO> availableListVOS = new ArrayList<>();
        // 获取数据库中获取核查业务数据
        List<InspectBusinessDB> inspectBusinessDBS = listInspectBusiness(dto,sbywbDm,includeGcb,includeDlzm);
        if (inspectBusinessDBS != null && !CollectionUtils.isEmpty(inspectBusinessDBS)){
            //  处理出口日期
            for (InspectBusinessDB businessDB : inspectBusinessDBS){
                InspectAvailableListVO availableListVO = new InspectAvailableListVO();
                BeanUtils.copyProperties(businessDB,availableListVO);
                availableListVO.setCkrq(businessDB.geteDate());
                availableListVOS.add(availableListVO);
            }
            // 根据出口日期进行倒序
            availableListVOS = availableListVOS.stream().sorted(Comparator.comparing(InspectAvailableListVO :: getCkrq).reversed()).collect(Collectors.toList());
        }
        return availableListVOS;
    }

    /**
     *  数据库中获取核查业务数据
     *   处理逻辑
     * @param dto InspectAvailableListDTO
     * @param sbywbDm 申报业务表代码
     * @param includeGcb 获取的数据是否包含过程表中的数据，年度单证核查不包含，其他的核查包含
     * @param includeDlzm 获取的数据是否包含代理证明，年度单证核查不包含，其他的核查包含
     * @return
     */
    public List<InspectBusinessDB> listInspectBusiness(InspectAvailableListDTO dto, String sbywbDm, String includeGcb, String includeDlzm){
        //处理申报批次
        String sbpc = dto.getSbpc();
        if(!StringUtils.isEmpty(sbpc)){
            dto.setSbpcI(Integer.parseInt(dto.getSbpc()));
        }
        SbywbEnum sbbdmEnum = SbywbEnum.getMapperNameBySbbdm(sbywbDm);
        if (sbbdmEnum == null){
            throw new BusinessException(ResultCode.VALID_SBBDM);
        }
        String mapperName = sbbdmEnum.getMapperName();
        // 查询结果是否包含过程表
        dto.setIncludeGcb(includeGcb);

        // 依据报关单号获取出口业务明细
        List<InspectBusinessDB> businessBgdh =  ((CatalogDataAccess)SpringContextUtil.getBean("catalogDataAccess")).
                listBusinessBasedBgdh(dto,(CatalogBaseMapper) SpringContextUtil.getBean(mapperName));

        // 依据代理证明号获取出口业务明细
        List<InspectBusinessDB> businessDlzmh =  ((CatalogDataAccess)SpringContextUtil.getBean("catalogDataAccess")).
                listBusinessBasedDlzmh(dto,(CatalogBaseMapper) SpringContextUtil.getBean(mapperName));

        // 返回的数据
        List<InspectBusinessDB> inspectBusinessDBS = new ArrayList<>();
        if (TlConstUtil.SBYWBDM_WM_MTS.equals(sbywbDm)){ // 外贸免退税
            // 处理依据报关单号获取出口业务明细
            if (businessBgdh != null && !CollectionUtils.isEmpty(businessBgdh)){
                List<InspectBusinessDB> businessTarget = dealInspectBusinessOriginalWm(businessBgdh);
                inspectBusinessDBS.addAll(businessTarget);
            }

            if (TlConstUtil.WHETHER_YES.equals(includeDlzm)){
                // 依据代理证明号获取出口业务明细
                if (businessDlzmh != null && !CollectionUtils.isEmpty(businessDlzmh)){
                    List<InspectBusinessDB> businessTarget = dealInspectBusinessOriginalWm(businessDlzmh);
                    inspectBusinessDBS.addAll(businessTarget);
                }
            }
        } else if (TlConstUtil.SBYWBDM_SC_MDT.equals(sbywbDm)){ // 生产免抵退
            // 处理依据报关单号获取出口业务明细
            if (businessBgdh != null && !CollectionUtils.isEmpty(businessBgdh)){
                inspectBusinessDBS.addAll(businessBgdh);
            }

            if (TlConstUtil.WHETHER_YES.equals(includeDlzm)){
                // 依据代理证明号获取出口业务明细
                if (businessDlzmh != null && !CollectionUtils.isEmpty(businessDlzmh)){
                    inspectBusinessDBS.addAll(businessDlzmh);
                }
            }
        }
        return inspectBusinessDBS;
    }

    /**
     * 拼接进货发票号码：增值税和消费税分别去重后以逗号拼接，增值税在前，消费税在后，中间用分号分隔
     * 如果只有一种税种，则直接用逗号拼接，不加分号
     * 格式示例：增值税发票1,增值税发票2;消费税发票1,消费税发票2
     * @param vList 增值税进货发票列表
     * @param cList 消费税进货发票列表
     * @return 拼接后的进货发票号码字符串
     */
    private String buildJhfpNoCombined(List<String> vList, List<String> cList) {
        // 增值税部分去重后逗号拼接
        String vPart = vList.stream().distinct().collect(Collectors.joining(","));
        // 消费税部分去重后逗号拼接
        String cPart = cList.stream().distinct().collect(Collectors.joining(","));

        String combined;
        if (!StringUtils.isEmpty(vPart) && !StringUtils.isEmpty(cPart)) {
            // 同时存在增值税和消费税，用分号分隔，增值税在前消费税在后
            combined = vPart + ";" + cPart;
        } else if (!StringUtils.isEmpty(vPart)) {
            // 只有增值税，不需要分号
            combined = vPart;
        } else if (!StringUtils.isEmpty(cPart)) {
            // 只有消费税，不需要分号
            combined = cPart;
        } else {
            combined = "";
        }
        return SnippetUtils.cutStringByU8(combined, TlConstUtil.MAX_LENGTH_3000);
    }

    /**
     *  外贸时对获取的原始业务数据处理
     *    RN1=1时，产生一份新18位报关单，取出口明细及报关单属性, ywlxCode,spdm列表清空后加入本行、se重置为本行值，
     *    RN1>1时(ywlxCode,spdm列表加入本行，se累加）
     *    RN2=1时（je累加）
     * @param businessOriginal 18位报关单原始业务数据
     * @return
     */
    public List<InspectBusinessDB> dealInspectBusinessOriginalWm(List<InspectBusinessDB> businessOriginal){
        List<InspectBusinessDB> businessTarget = new ArrayList<>();
        // 18位报关单出口业务{key=18位报关单号，value:出口业务}
        LinkedHashMap<String,InspectBusinessDB> businessMap = new LinkedHashMap ();
        //分别获取不为空的业务类型、出口发票、进货发票、申报序号、业务关键字的列表
        List<String> ywlxCodeList = new ArrayList<>();
        List<String> ywlxNameList = new ArrayList<>();
        List<String> ckfpNoList =  new ArrayList<>();
        // 进货发票按税种分别收集：增值税(V)和消费税(C)，分别去重后各自以逗号拼接，增值税在前消费税在后，中间用分号分隔
        List<String> jhfpNoVList = new ArrayList<>(); // 增值税进货发票
        List<String> jhfpNoCList = new ArrayList<>(); // 消费税进货发票
        List<String> sbxhList = new ArrayList<>();
        List<String> ywgjzList = new ArrayList<>();

        for (InspectBusinessDB item : businessOriginal){
            String entryId = item.getEntryId();
            InspectBusinessDB businessDB = null;
            if (item.getRN1() == 1){
                businessDB = new InspectBusinessDB();
                BeanUtils.copyProperties(item,businessDB);
                // fob价置为0
                businessDB.setJe(BigDecimal.ZERO);

                ywlxCodeList.clear();
                if (!StringUtils.isEmpty(item.getYwlxCode())){
                    ywlxCodeList.add(item.getYwlxCode());
                }

                ywlxNameList.clear();
                if (!StringUtils.isEmpty(item.getYwlxName())){
                    ywlxNameList.add(item.getYwlxName());
                }

                ckfpNoList.clear();
                if (!StringUtils.isEmpty(item.getCkfpNo())){
                    ckfpNoList.add(item.getCkfpNo());
                }

                jhfpNoVList.clear();
                jhfpNoCList.clear();
                if (!StringUtils.isEmpty(item.getJhfpNo())){
                    // 根据税种将进货发票放入对应的列表
                    if ("C".equals(item.getSz())){
                        jhfpNoCList.add(item.getJhfpNo());
                    } else {
                        jhfpNoVList.add(item.getJhfpNo());
                    }
                    businessDB.setJhfpNo(buildJhfpNoCombined(jhfpNoVList, jhfpNoCList));
                }

                sbxhList.clear();
                if (!StringUtils.isEmpty(item.getSbxh())){
                    sbxhList.add(item.getSbxh());
                }

                ywgjzList.clear();
                if (!StringUtils.isEmpty(item.getYwgjz())){
                    ywgjzList.add(item.getYwgjz());
                }

                // 获取最小的申报序号和最小的业务关联号
                if (!CollectionUtils.isEmpty(sbxhList)){
                    businessDB.setSbxh(sbxhList.stream().collect(Collectors.joining(",")));
                }

                if (!CollectionUtils.isEmpty(ywgjzList)){
                    businessDB.setYwgjz(ywgjzList.stream().collect(Collectors.joining(",")));
                }
            } else {
                businessDB = businessMap.get(entryId);
                if (businessDB == null){
                    continue;
                }
                if (item.getRN1() > 1) {
                    // 税额叠加
                    businessDB.setSe(businessDB.getSe().add(item.getSe()));
                    // 存在新的业务类型加入
                    if (!StringUtils.isEmpty(item.getYwlxCode())){
                        if (!ywlxCodeList.contains(item.getYwlxCode())){
                            ywlxCodeList.add(item.getYwlxCode());
                            // 出口业务类型
                            if(!CollectionUtils.isEmpty(ywlxCodeList)){
                                //去重
                                List<String> ywlxCodeStrList = ywlxCodeList.stream().distinct().collect(Collectors.toList());
                                if(!CollectionUtils.isEmpty(ywlxCodeStrList)){
                                    //以逗号隔开
                                    businessDB.setYwlxCode( SnippetUtils.cutStringByU8(ywlxCodeStrList.stream().collect(Collectors.joining(",")),TlConstUtil.MAX_LENGTH_30));
                                }
                            }
                        }
                    }

                    if (!StringUtils.isEmpty(item.getYwlxName())){
                        // 存在新的业务类型名称加入
                        if (!ywlxNameList.contains(item.getYwlxName())){
                            ywlxNameList.add(item.getYwlxName());
                            // 出口业务类型名称
                            if(!CollectionUtils.isEmpty(ywlxNameList)){
                                //去重
                                List<String> ywlxNameStrList = ywlxNameList.stream().distinct().collect(Collectors.toList());
                                if(!CollectionUtils.isEmpty(ywlxNameStrList)){
                                    //以逗号隔开
                                    businessDB.setYwlxName( SnippetUtils.cutStringByU8(ywlxNameStrList.stream().collect(Collectors.joining(",")),TlConstUtil.MAX_LENGTH_50));
                                }
                            }
                        }
                    }

                    if (!StringUtils.isEmpty(item.getCkfpNo())){
                        // 存在新的出口发票加入
                        if (!ckfpNoList.contains(item.getCkfpNo())){
                            ckfpNoList.add(item.getCkfpNo());
                            //出口发票
                            if(!CollectionUtils.isEmpty(ckfpNoList)){
                                //去重
                                List<String> ckfpNoStrList = ckfpNoList.stream().distinct().collect(Collectors.toList());
                                if(!CollectionUtils.isEmpty(ckfpNoStrList)){
                                    //以逗号隔开
                                    businessDB.setCkfpNo( SnippetUtils.cutStringByU8(ckfpNoStrList.stream().collect(Collectors.joining(",")),TlConstUtil.MAX_LENGTH_3000));
                                }
                            }
                        }
                    }

                    // 进货发票按税种分别处理：增值税和消费税分别去重拼接，增值税在前，消费税在后，用分号分隔
                    if (!StringUtils.isEmpty(item.getJhfpNo())){
                        List<String> targetJhfpList = "C".equals(item.getSz()) ? jhfpNoCList : jhfpNoVList;
                        if (!targetJhfpList.contains(item.getJhfpNo())){
                            targetJhfpList.add(item.getJhfpNo());
                            // 按税种分别去重后拼接，增值税在前消费税在后，中间用分号分隔
                            businessDB.setJhfpNo(buildJhfpNoCombined(jhfpNoVList, jhfpNoCList));
                        }
                    }
                }
            }

            //  RN2=1时（je累加）
            if (item.getRN2() == 1){
                // FOB美元离岸价叠加
                businessDB.setJe(businessDB.getJe().add(item.getJe()));
            }
            businessMap.put(entryId,businessDB);
        }

        // 处理18位报关单出口业务
        if (!businessMap.isEmpty()){
            for (Map.Entry<String, InspectBusinessDB> entry : businessMap.entrySet()) {
                businessTarget.add(entry.getValue());
            }
        }
        return businessTarget;
    }

}
