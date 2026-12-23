package com.tl.bjts.swgl.cxfw.service.impl;

import com.tl.bjts.swgl.cxfw.dao.NkglMapper;
import com.tl.bjts.swgl.cxfw.dao.TsgzMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.ResultCode;
import com.tl.bjts.swgl.cxfw.model.dto.nkgl.*;
import com.tl.bjts.swgl.cxfw.model.vo.collect.CollectSwjgInfo;
import com.tl.bjts.swgl.cxfw.model.vo.nkgl.*;
import com.tl.bjts.swgl.cxfw.service.NkglService;
import com.tl.bjts.swgl.cxfw.utils.TlConst;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.CommonUtils;
import com.tl.common.ext.utils.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Author whg
 * @create 2024/3/28 11:04
 * @description：
 */
@Service
public class NkglServiceImpl implements NkglService {

    private static final Logger logger = LoggerFactory.getLogger(NkglServiceImpl.class);

    @Autowired
    private NkglMapper nkglMapper;

    @Autowired
    private CommonUtils commonUtils;

    @Autowired
    private TsgzMapper tsgzMapper;


    /**
     * 查询内控风险指标
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<NkglZbConfigVO> zbConfig(NkglZbConfigDTO dto) {
        List<NkglZbConfigVO> list = null;
        try{
            commonUtils.setPageParam(dto);
            list = nkglMapper.zbConfig(dto);
        }catch (Exception e){
            logger.error("查询内控风险指标出错：{}",e.getMessage(),e);
            throw new BusinessException("查询内控风险指标出错");
        }
        return list;
    }

    /**
     * 事前提醒信息查询
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<NkglSqQueryVO> sqQuery(NkglSqQueryDTO dto) {
        List<NkglSqQueryVO> list = null;
        try{
            if (dto.getZbbh().equals(TlConst.TREE_ROOT)){
                dto.setNkzblb(null);
                dto.setNkzbbh(null);
            }else if (TlUtils.isContainsChinese(dto.getZbbh())){
                dto.setNkzblb(dto.getZbbh());
                dto.setNkzbbh(null);
            }else {
                dto.setNkzblb(null);
                dto.setNkzbbh(dto.getZbbh());
            }
            commonUtils.setPageParam(dto);
            list = nkglMapper.sqQuery(dto);
        }catch (Exception e){
            logger.error("事前提醒信息查询出错：{}",e.getMessage(),e);
            throw new BusinessException("事前提醒信息查询出错");
        }
        return list;
    }

    /**
     * 事中预警信息查询
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<NkglSzQueryVO> szQuery(NkglSzQueryDTO dto) {
        List<NkglSzQueryVO> list = null;
        try{
            if (dto.getZbbh().equals(TlConst.TREE_ROOT)){
                dto.setNkzblb(null);
                dto.setNkzbbh(null);
            }else if (TlUtils.isContainsChinese(dto.getZbbh())){
                dto.setNkzblb(dto.getZbbh());
                dto.setNkzbbh(null);
            }else {
                dto.setNkzblb(null);
                dto.setNkzbbh(dto.getZbbh());
            }
            commonUtils.setPageParam(dto);
            list = nkglMapper.szQuery(dto);
        }catch (Exception e){
            logger.error("事中预警信息查询出错：{}",e.getMessage(),e);
            throw new BusinessException("事中预警信息查询出错");
        }
        return list;
    }

    /**
     * 修改事前提醒信息
     * @param dto
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public void sqUpdate(NkglSqUpdateDTO dto) {
        try{
            //只有区县级税务机关可以修改事前提醒信息
            if (!"13300910000".equals(dto.getSwjgDm()) && TsgzServiceImpl.PROVINCE_CITY.contains(dto.getSwjgDm())){
                throw new BusinessException(ResultCode.AUTH_ERROR);
            }
            dto.setQxsj(new Date());
            nkglMapper.sqUpdate(dto);
        }catch (BusinessException e){
            throw e;
        }catch (Exception e){
            logger.error("修改事前提醒信息出错：{}",e.getMessage(),e);
            throw new BusinessException("修改事前提醒信息出错");
        }
    }

    /**
     * 查询内控风险指标树形结构
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public NkglZbTreeVO zbTree() {
        NkglZbTreeVO root = new NkglZbTreeVO();
        root.setZbbh(TlConst.TREE_ROOT);
        root.setZbmc(TlConst.TREE_ROOT);
        List<NkglZbTreeVO> rootItems = new ArrayList<>();
        root.setItems(rootItems);
        try{
            //查询所有指标信息
            List<NkglZbTreeVO> list = nkglMapper.allZbQuery();
            //按照指标类别进行分组
            Map<String, List<NkglZbTreeVO>> map = list.stream().collect(Collectors.groupingBy(NkglZbTreeVO::getZblb));
            for (Map.Entry<String,List<NkglZbTreeVO>> entry : map.entrySet()){
                NkglZbTreeVO zblb = new NkglZbTreeVO();
                zblb.setZbmc(entry.getKey());
                zblb.setZbbh(entry.getKey());
                zblb.setItems(entry.getValue());
                rootItems.add(zblb);
            }
        }catch (Exception e){
            logger.error("查询内控风险指标树形结构出错：{}",e.getMessage(),e);
            throw new BusinessException("查询内控风险指标树形结构出错");
        }
        return root;
    }

    /**
     * 内控管理成果统计
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public NkglStatisticVO statistic(NkglStatisticDTO dto) {
        NkglStatisticVO vo = new NkglStatisticVO();
        try{
            changeDto2SqlParam(dto);
            //1.查询符合筛选条件的内控明细
            //事前明细
            List<NkglMxInfo> sqList = nkglMapper.sqMxQuery(dto);
            //事中明细
            List<NkglMxInfo> szList = nkglMapper.szMxQuery(dto);
            //事后明细
            List<NkglMxInfo> shList = nkglMapper.shMxQuery(dto);
            //总明细
            List<NkglMxInfo> totalList = new ArrayList<>();
            totalList.addAll(Optional.ofNullable(sqList).orElse(new ArrayList<>()));
            totalList.addAll(Optional.ofNullable(szList).orElse(new ArrayList<>()));
            totalList.addAll(Optional.ofNullable(shList).orElse(new ArrayList<>()));
            //2.按照时间趋势进行统计
            vo.setSqList(getResultByTime(sqList,dto));
            vo.setSzList(getResultByTime(szList,dto));
            vo.setShList(getResultByTime(shList,dto));
            //3.占比分析
            //环节占比
            Map<String,Integer> hjMap = getHjZbMap(sqList,szList,shList);
            //税务机关占比
            Map<String,Integer> swjgMap = getSwjgZbMap(totalList,dto.getSwjgDmPre());
            //指标占比
            List<NkglZbZbInfo> zbList = getZbZbList(totalList, dto.getNkzblb(), dto.getNkzbbh());
            vo.setHjMap(hjMap);
            vo.setSwjgMap(swjgMap);
            vo.setZbList(zbList);
        }catch (Exception e){
            logger.error("内控管理成果统计出错：{}",e.getMessage(),e);
            throw new BusinessException("内控管理成果统计出错");
        }
        return vo;
    }

    /**
     * 转换入参为sql参数
     * @param dto
     */
    private void changeDto2SqlParam(NkglStatisticDTO dto){
        //处理指标范围
        if (!CollectionUtils.isEmpty(dto.getZbbh())){
            List<String> zbbhList = dto.getZbbh();
            List<String> nkzblb = new ArrayList<>();
            List<String> nkzbbh = new ArrayList<>();
            dto.setNkzblb(nkzblb);
            dto.setNkzbbh(nkzbbh);
            for (String zbbh : zbbhList){
                if (TlUtils.isContainsChinese(zbbh)){
                    nkzblb.add(zbbh);
                }else {
                    nkzbbh.add(zbbh);
                }
            }
        }
    }

    /**
     * 按照时间趋势分组得到统计结果
     * @param list
     * @return
     */
    private List<List<NkglTimeRange>> getResultByTime(List<NkglMxInfo> list,NkglStatisticDTO dto){
        String startDate = dto.getStartDate();
        String endDate = dto.getEndDate();
        List<List<NkglTimeRange>> result = new ArrayList<>();
        List<NkglTimeRange> yearList = new ArrayList<>();
        List<NkglTimeRange> seasonList = new ArrayList<>();
        List<NkglTimeRange> monthList = new ArrayList<>();
        result.add(yearList);
        result.add(seasonList);
        result.add(monthList);
        //获取按年统计的区间范围
        int startYear = Integer.valueOf(startDate.substring(0,4));
        int endYear = Integer.valueOf(endDate.substring(0,4));
        for (int i = startYear; i <= endYear; i++) {
            NkglTimeRange range = new NkglTimeRange();
            range.setRangeName(i+"");
            range.setRangeStart(TlUtils.getFirstDay(i));
            range.setRangeEnd(TlUtils.getLastDay(i));
            yearList.add(range);
        }
        //获取按季统计的区间范围
        int startMonth = Integer.valueOf(startDate.substring(5,7));
        int endMonth = Integer.valueOf(endDate.substring(5,7));
        for (int i = startYear,j = startMonth;
             i < endYear || (i == endYear && j <= endMonth);) {
            NkglTimeRange range = new NkglTimeRange();
            if (j >= 1 && j <= 3){
                range.setRangeName(i + "一季");
                range.setRangeStart(TlUtils.localDate2Date(LocalDate.of(i,1,1)));
                range.setRangeEnd(TlUtils.localDate2Date(LocalDate.of(i,3,31)));
                j = 4;
            }else if (j >= 4 && j <= 6){
                range.setRangeName(i + "二季");
                range.setRangeStart(TlUtils.localDate2Date(LocalDate.of(i,4,1)));
                range.setRangeEnd(TlUtils.localDate2Date(LocalDate.of(i,6,30)));
                j = 7;
            }else if (j >= 7 && j <= 9){
                range.setRangeName(i + "三季");
                range.setRangeStart(TlUtils.localDate2Date(LocalDate.of(i,7,1)));
                range.setRangeEnd(TlUtils.localDate2Date(LocalDate.of(i,9,30)));
                j = 10;
            }else {
                range.setRangeName(i + "四季");
                range.setRangeStart(TlUtils.localDate2Date(LocalDate.of(i,10,1)));
                range.setRangeEnd(TlUtils.localDate2Date(LocalDate.of(i,12,31)));
                i = i + 1;
                j = 1;
            }
            seasonList.add(range);
        }
        //获取按月统计的区间范围
        for (int i = startYear,j = startMonth;
             i < endYear || (i == endYear && j <= endMonth);) {
            NkglTimeRange range = new NkglTimeRange();
            range.setRangeName(i + String.format("%02d",j));
            range.setRangeStart(TlUtils.localDate2Date(LocalDate.of(i,j,1)));
            range.setRangeEnd(TlUtils.localDate2Date(TlUtils.getLastDayOfMonth(range.getRangeStart())));
            if (j != 12){
                j++;
            }else {
                i = i + 1;
                j = 1;
            }
            monthList.add(range);
        }
        countRangeNum(list,yearList);
        countRangeNum(list,seasonList);
        countRangeNum(list,monthList);
        return result;
    }

    /**
     * 统计分组数量
     * @param list
     * @param rangeList
     * @return
     */
    private void countRangeNum(List<NkglMxInfo> list,List<NkglTimeRange> rangeList){
        for (NkglMxInfo item : list){
            for (NkglTimeRange range : rangeList){
                if (item.getCrtime().compareTo(range.getRangeStart()) >= 0 &&
                        item.getCrtime().compareTo(range.getRangeEnd()) <= 0){
                    range.setNumber(range.getNumber() + 1);
                    break;
                }
            }
        }
    }

    /**
     * 获取各环节占比结果
     * @param sqList
     * @param szList
     * @param shList
     * @return
     */
    private Map<String,Integer> getHjZbMap(List<NkglMxInfo> sqList,
                                           List<NkglMxInfo> szList,
                                           List<NkglMxInfo> shList){
        Map<String,Integer> hjMap = new HashMap<>();
        if (null == sqList){
            hjMap.put("事前",0);
        }else {
            hjMap.put("事前",sqList.size());
        }
        if (null == szList){
            hjMap.put("事中",0);
        }else {
            hjMap.put("事中",szList.size());
        }
        if (null == shList){
            hjMap.put("事后",0);
        }else {
            hjMap.put("事后",shList.size());
        }
        return hjMap;
    }

    /**
     * 获取各税务机关占比结果
     * @param list
     * @param swjgDmPre
     * @return
     */
    private Map<String,Integer> getSwjgZbMap(List<NkglMxInfo> list,List<String> swjgDmPre){
        Map<String,Integer> map = new HashMap<>();
        //税务机关代码前缀和简称的map
        Map<String,String> areaMap = getAreaMap();
        if (CollectionUtils.isEmpty(list)){
            for (String pre : swjgDmPre){
                map.put(areaMap.get(pre),0);
            }
        }else {
            for (NkglMxInfo item : list){
                for (String pre : swjgDmPre){
                    if (item.getSwjgDm().startsWith(pre)){
                        if (null == map.get(areaMap.get(pre))){
                            map.put(areaMap.get(pre),1);
                        }else {
                            map.put(areaMap.get(pre),map.get(areaMap.get(pre)) + 1);
                        }
                        break;
                    }
                }
            }
        }
        return map;
    }

    /**
     * 获取各指标占比结果
     * @param list
     * @param nkzblb
     * @param nkzbbh
     * @return
     */
    private List<NkglZbZbInfo> getZbZbList(List<NkglMxInfo> list,List<String> nkzblb,List<String> nkzbbh){
        List<NkglZbZbInfo> result = new ArrayList<>();
        //查询所有的指标配置信息
        List<NkglZbTreeVO> zbList = nkglMapper.allZbQuery();
        //单项指标编号与指标名称的映射map
        Map<String, String> zbMcMap = zbList.stream().collect(Collectors.toMap(NkglZbTreeVO::getZbbh, NkglZbTreeVO::getZbmc));
        if (CollectionUtils.isEmpty(list)){
            if (!CollectionUtils.isEmpty(nkzblb)){
                for (String zblb : nkzblb){
                    result.add(new NkglZbZbInfo(zblb,zblb,0));
                }
            }else if (!CollectionUtils.isEmpty(nkzbbh)){
                for (String zbbh : nkzbbh){
                    result.add(new NkglZbZbInfo(zbbh,zbMcMap.get(zbbh),0));
                }
            }
        }else {
            //指标编码与数量的映射map
            Map<String,Integer> zbNumMap = new HashMap<>();
            if (!CollectionUtils.isEmpty(nkzblb)){
                for (NkglMxInfo item : list){
                    if (null == zbNumMap.get(item.getNkzblb())){
                        zbNumMap.put(item.getNkzblb(),1);
                    }else {
                        zbNumMap.put(item.getNkzblb(),zbNumMap.get(item.getNkzblb()) + 1);
                    }
                }
                for (Map.Entry<String,Integer> entry : zbNumMap.entrySet()){
                    result.add(new NkglZbZbInfo(entry.getKey(),entry.getKey(),entry.getValue()));
                }
            }else if (!CollectionUtils.isEmpty(nkzbbh)){
                for (NkglMxInfo item : list){
                    if (null == zbNumMap.get(item.getNkzbbh())){
                        zbNumMap.put(item.getNkzbbh(),1);
                    }else {
                        zbNumMap.put(item.getNkzbbh(),zbNumMap.get(item.getNkzbbh()) + 1);
                    }
                }
                for (Map.Entry<String,Integer> entry : zbNumMap.entrySet()){
                    result.add(new NkglZbZbInfo(entry.getKey(),zbMcMap.get(entry.getKey()),entry.getValue()));
                }
            }

        }
        return result;
    }

    /**
     * 获取税务机关代码前缀和简称的map
     *
     * @return
     */
    private Map<String, String> getAreaMap() {
        List<CollectSwjgInfo> list = tsgzMapper.getAllSwjgDm();
        Map<String, String> map = list.stream().collect(
                Collectors.toMap(obj -> TlUtils.getPreSwjgdm(obj.getSwjgDm()),
                        CollectSwjgInfo::getArea));
        return map;
    }

    /**
     * 查询短信关联业务的业务类型
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<MsgYwlxDmVO> msgYwlxDm() {
        List<MsgYwlxDmVO> list = null;
        try{
            list = nkglMapper.queryMsgYwlxDm();
        }catch (Exception e){
            logger.error("查询短信关联业务的业务类型出错：{}",e.getMessage(),e);
            throw new BusinessException("查询短信关联业务的业务类型出错");
        }
        return list;
    }
}
