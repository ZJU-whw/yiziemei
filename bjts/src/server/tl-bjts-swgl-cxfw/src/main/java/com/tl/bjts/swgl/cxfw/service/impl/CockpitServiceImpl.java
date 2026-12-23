package com.tl.bjts.swgl.cxfw.service.impl;

import com.tl.bjts.swgl.cxfw.dao.CockpitMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.dto.cockpit.CockpitDTO;
import com.tl.bjts.swgl.cxfw.model.vo.cockpit.*;
import com.tl.bjts.swgl.cxfw.service.CockpitService;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.common.ext.utils.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @Author whg
 * @create 2022/12/16 10:56
 * @description：
 */
@Service
public class CockpitServiceImpl implements CockpitService {

    private static final Logger logger = LoggerFactory.getLogger(CockpitServiceImpl.class);

    @Autowired
    private CockpitMapper cockpitMapper;

    @Autowired
    private CommonService commonService;

    /**
     * 查询办理出口退（免）税情况
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.JDGL)
    public CockpitMapVO mapData(CockpitDTO dto) {
        handleDTO(dto);
        CockpitMapVO vo = new CockpitMapVO();
        List<CockpitMapDataVO> list = null;
        List<CockpitTitleDataVO> titleList = null;
        try{
            //地图信息
            list = cockpitMapper.mapData(dto);
            list.forEach(obj -> {
                if(obj.getArea().endsWith("小计")){
                    obj.setArea(obj.getArea().replace("小计",""));
                }
                if(obj.getArea().endsWith("合计")){
                    obj.setArea(obj.getArea().replace("合计",""));
                }
            });
            //标题信息
            titleList = cockpitMapper.titleData(dto);
            vo.setMapList(list);
            vo.setTitleList(titleList);
        }catch (Exception e){
            logger.error("查询办理出口退（免）税情况出错：",e);
            throw new BusinessException("查询办理出口退（免）税情况出错");
        }
        return vo;
    }

    /**
     * 查询出口退税整体情况
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.JDGL)
    public CockpitSbInfoVO sbInfo(CockpitDTO dto) {
        handleDTO(dto);
        CockpitSbInfoVO vo = null;
        try{
            vo = cockpitMapper.sbInfo(dto);
            //累计申报退免税额、累计核准退税额 转为亿元
            if (null != vo){
                if (null != vo.getSbTmse()){
                    vo.setSbTmse(divideWan(vo.getSbTmse()));
                }
                if (null != vo.getHzTmse()){
                    vo.setHzTmse(divideWan(vo.getHzTmse()));
                }
            }
        }catch (Exception e){
            logger.error("查询出口退税整体情况出错：",e);
            throw new BusinessException("查询出口退税整体情况出错");
        }
        return vo;
    }

    /**
     * 查询出口退税单笔业务办理进度
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<CockpitHandleProVO> handlePro(CockpitDTO dto) {
        handleDTO(dto);
        List<CockpitHandleProVO> list = null;
        try{
            list = cockpitMapper.handlePro(dto);
        }catch (Exception e){
            logger.error("查询出口退税单笔业务办理进度出错：",e);
            throw new BusinessException("查询出口退税单笔业务办理进度出错");
        }
        return list;
    }

    /**
     * 查询三三智检风险预警信息
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public CockpitYjInfoVO yjInfo(CockpitDTO dto) {
        handleDTO(dto);
        CockpitYjInfoVO vo = null;
        try{
            dto.setSwjgDm(TlUtils.getPreSwjgdm(dto.getSwjgDm()));
            vo = cockpitMapper.jkmInfo(dto);
            if(null == vo){
                vo = new CockpitYjInfoVO();
            }
            List<Long> list = cockpitMapper.yjInfo(dto);
            if(null != list && list.size() == 6){
                vo.setFxCkYjNum(list.get(0));
                vo.setFxGhYjNum(list.get(1));
                vo.setFxYwyYjNum(list.get(2));
                vo.setZhSxXmNum(list.get(3));
                vo.setGxSxFaNum(list.get(4));
                vo.setQyHxBgNum(list.get(5));
            }
        }catch (Exception e){
            logger.error("查询三三智检风险预警信息出错：",e);
            throw new BusinessException("查询三三智检风险预警信息出错");
        }
        return vo;
    }

    /**
     * 查询出口企业退免税排名
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.JDGL)
    public List<CockpitRankInfoVO> rankInfo(CockpitDTO dto) {
        handleDTO(dto);
        List<CockpitRankInfoVO> list = null;
        try{
            list = cockpitMapper.rankInfo(dto);
        }catch (Exception e){
            logger.error("查询出口企业退免税排名出错：",e);
            throw new BusinessException("查询出口企业退免税排名出错");
        }
        return list;
    }

    /**
     * 查询数字化单证备案信息
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.JDGL)
    public CockpitDzbaInfoVO dzbaInfo(CockpitDTO dto) {
        handleDTO(dto);
        CockpitDzbaInfoVO vo = new CockpitDzbaInfoVO();
        try{
            dto.setSwjgDm(TlUtils.getPreSwjgdm(dto.getSwjgDm()));
            CockpitDzbaInfoVO vo1 = cockpitMapper.dzbaInfoOne(dto);
            CockpitDzbaInfoVO vo2 = cockpitMapper.dzbaInfoTwo(dto);
            CockpitDzbaInfoVO vo3 = cockpitMapper.dzbaInfoThree(dto);
            if(null != vo2){
                vo.setBahs(vo2.getBahs());
            }
            if(null != vo1){
                vo.setKths(vo1.getKths());
                vo.setSbhs(vo1.getSbhs());
                //计算开通户数占比、备案户数占比
                if(null != vo1.getSbhs() && 0 != vo1.getSbhs()){
                    //开通户数占比=min（开通户数/申报户数,1）*100
                    if(null != vo1.getKths()){
                        if(vo1.getKths() >= vo1.getSbhs()){
                            vo.setKthsZb(new BigDecimal(100));
                        }else {
                            vo.setKthsZb(new BigDecimal(vo1.getKths())
                                    .divide(new BigDecimal(vo1.getSbhs()),
                                            3, RoundingMode.HALF_UP)
                                    .multiply(new BigDecimal(100)).setScale(1));
                        }
                    }
                    //备案户数占比=备案过户数/开通户数*100
                    if(null != vo2 && null != vo2.getBahs() &&
                            null != vo1.getKths() && 0 != vo1.getKths()){
                        vo.setBahsZb(new BigDecimal(vo2.getBahs())
                                .divide(new BigDecimal(vo1.getKths()),
                                        3, RoundingMode.HALF_UP)
                                .multiply(new BigDecimal(100)).setScale(1));
                    }

                }
            }
            if(null != vo3){
                vo.setHcbs(vo3.getHcbs());
                vo.setHcTse(vo3.getHcTse());
                vo.setWtbs(vo3.getWtbs());
                vo.setWtTse(vo3.getWtTse());
            }
        }catch (Exception e){
            logger.error("查询数字化单证备案信息出错：",e);
            throw new BusinessException("查询数字化单证备案信息出错");
        }
        return vo;
    }

    /**
     * 查询出口退税分类统计信息
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.JDGL)
    public List<CockpitHgckInfoSpVO> hgckInfo(CockpitDTO dto) {
        handleDTO(dto);
        List<CockpitHgckInfoSpVO> list = null;
        try{
            list = hgckInfoSp(dto,10);
        }catch (Exception e){
            logger.error("查询出口退税分类统计信息出错：",e);
            throw new BusinessException("查询出口退税分类统计信息出错");
        }
        return list;
    }

    /**
     * 获取查询参数信息
     * @return
     */
    private void handleDTO(CockpitDTO dto){
        //发布生产前需要删除
        /*if (!StringUtils.isEmpty(dto.getSsq())){
            if ("202302".equals(dto.getSsq())){
                dto.setSsq("202211");
            }
        }else {
            dto.setSsq("202211");
        }*/
        if(StringUtils.isEmpty(dto.getSwjgDm())){
            dto.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
        }
        dto.setSwjgDmPre(TlUtils.getPreSwjgdm(dto.getSwjgDm()));
        //计算上年所属期
        String ssq = dto.getSsq();
        if (ssq.length() == 6){
            LocalDate localDate = LocalDate.of(
                    Integer.parseInt(ssq.substring(0,4)),
                    Integer.parseInt(ssq.substring(4)),1);
            DateTimeFormatter df = DateTimeFormatter.ofPattern("YYYYMM");
            dto.setSnSsq(df.format(localDate.plusMonths(-12)));
        }
    }

    /**
     * 出口退税申报总体情况下钻信息
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public CockpitSbInfoXzVO sbInfoXz(CockpitDTO dto) {
        handleDTO(dto);
        CockpitSbInfoXzVO vo = new CockpitSbInfoXzVO();
        try{
            //申报情况
            List<CockpitSbInfoSbVO> sbList = cockpitMapper.sbInfoSb(dto);
            dto.setSwjgDm(TlUtils.getPreSwjgdm(dto.getSwjgDm()));
            //备案情况
            CockpitSbInfoBaVO baVO = cockpitMapper.sbInfoBa(dto);
            vo.setBaInfo(baVO);
            vo.setSbList(sbList);
        }catch (Exception e){
            logger.error("查询出口退税申报总体情况下钻信息出错：",e);
            throw new BusinessException("查询出口退税申报总体情况下钻信息出错");
        }
        return vo;
    }

    /**
     * 单笔业务办理进度下钻查询
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<CockpitHandleProXzVO> handleProXz(CockpitDTO dto) {
        handleDTO(dto);
        List<CockpitHandleProXzVO> list = null;
        try{
            list = cockpitMapper.handleProXz(dto);
        }catch (Exception e){
            logger.error("单笔业务办理进度下钻查询出错：",e);
            throw new BusinessException("单笔业务办理进度下钻查询出错");
        }
        return list;
    }

    /**
     * 出口企业退免税排名下钻信息
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<CockpitRankInfoVO> rankInfoXz(CockpitDTO dto) {
        handleDTO(dto);
        //设置年月为2021年9月，升级生产时需要去掉
        //dto.setSsq("202109");
        List<CockpitRankInfoVO> list = new ArrayList<>();
        try{
            //查询生产企业退免税排名
            dto.setQylx("1");
            List<CockpitRankInfoXzVO> scList = cockpitMapper.rankInfoXz(dto);
            //查询外贸企业退免税排名
            dto.setQylx("2");
            List<CockpitRankInfoXzVO> wmList = cockpitMapper.rankInfoXz(dto);
            //list转map
            Map<String,CockpitRankInfoXzVO> scMap = scList.stream()
                    .collect(Collectors.toMap(CockpitRankInfoXzVO::getXh,Function.identity()));
            Map<String,CockpitRankInfoXzVO> wmMap = wmList.stream()
                    .collect(Collectors.toMap(CockpitRankInfoXzVO::getXh,Function.identity()));
            CockpitRankInfoVO vo = null;
            CockpitRankInfoXzVO scVo = null;
            CockpitRankInfoXzVO wmVo = null;
            String xh = "";
            for (int i = 1; i <= 100; i++){
                xh = i + "";
                if (null != scMap.get(xh)){
                    vo = new CockpitRankInfoVO();
                    scVo = scMap.get(xh);
                    vo.setXh(xh);
                    vo.setScQymc(scVo.getQymc());
                    vo.setScArea(scVo.getArea());
                    vo.setScTmse(scVo.getTmse());
                    vo.setScTmseTb(scVo.getTmseTb());
                }
                if (null != wmMap.get(xh)){
                    if (vo == null){
                        vo = new CockpitRankInfoVO();
                    }
                    wmVo = wmMap.get(xh);
                    vo.setXh(xh);
                    vo.setWmQymc(wmVo.getQymc());
                    vo.setWmArea(wmVo.getArea());
                    vo.setWmTmse(wmVo.getTmse());
                    vo.setWmTmseTb(wmVo.getTmseTb());
                }
                if (vo != null){
                    list.add(vo);
                    vo = null;
                }
            }
        }catch (Exception e){
            logger.error("查询出口企业退免税排名下钻信息出错：",e);
            throw new BusinessException("查询出口企业退免税排名下钻信息出错");
        }
        return list;
    }

    /**
     * 海关出口退税分类统计下钻信息
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public CockpitHgckInfoXzVO hgckInfoXz(CockpitDTO dto) {
        handleDTO(dto);
        CockpitHgckInfoXzVO vo = new CockpitHgckInfoXzVO();
        try{
            //1.分商品
            List<CockpitHgckInfoSpVO> spList = hgckInfoSp(dto,null);
            //2.分分类管理等级
            //List<CockpitHgckInfoFlVO> flList = cockpitMapper.hgckInfoFl(dto);
            //3.分口岸
            //List<CockpitHgckInfoKaVO> kaList = hgckInfoKa(dto);
            //贸易方式
            List<CockpitHgckInfoMyVO> myList = cockpitMapper.hgckInfoMy(dto);
            //去重集合中的null对象
            myList.removeAll(Collections.singleton(null));
            //4.分地区
            List<CockpitHgckInfoDqVO> dqList = cockpitMapper.hgckInfoDq(dto);
            //5.分组织
            List<CockpitHgckInfoZzVO> zzList = cockpitMapper.hgckInfoZz(dto);
            //6.分国别
            List<CockpitHgckInfoGbVO> gbList = hgckInfoGb(dto);
            //7.分跨境电商
            //List<CockpitHgckInfoDsVO> dsList = cockpitMapper.hgckInfoDs(dto);
            vo.setSpList(spList);
            //vo.setFlList(flList);
            //vo.setKaList(kaList);
            vo.setMyList(myList);
            vo.setDqList(dqList);
            vo.setZzList(zzList);
            vo.setGbList(gbList);
            //vo.setDsList(dsList);
        }catch (Exception e){
            logger.error("查询出口退税分类统计下钻信息出错：",e);
            throw new BusinessException("查询出口退税分类统计下钻信息出错");
        }
        return vo;
    }

    /**
     * 分商品统计信息
     * @param dto
     * @return
     */
    private List<CockpitHgckInfoSpVO> hgckInfoSp(CockpitDTO dto,Integer num) {
        List<CockpitHgckInfoSpVO> list = new ArrayList<>();
        //查询分商品出口退税统计信息
        List<CockpitHgckInfoSpVO> infoList = cockpitMapper.hgckInfoSp(dto);
        if (null == num){
            return infoList;
        }
        num = num + 1;
        if (!CollectionUtils.isEmpty(infoList)) {
            if (infoList.size() > num) {
                //合计行
                CockpitHgckInfoSpVO hjVo = infoList.get(0);
                //按照BBLC升序排序，添加除合计行外的前十行数据
                for (int i = 0; i < num; i++) {
                    list.add(infoList.get(i));
                }
                //第12行到最后一行做合并处理
                CockpitHgckInfoSpVO otherVo = new CockpitHgckInfoSpVO();
                list.add(otherVo);
                otherVo.setSpmc("其他");
                //其他出口额总和
                BigDecimal cke = new BigDecimal(0);
                //其他上期出口额总和
                BigDecimal sqCke = new BigDecimal(0);
                //其他退税额总和
                BigDecimal tse = new BigDecimal(0);
                //其他上期退税额总和
                BigDecimal sqTse = new BigDecimal(0);
                //0值
                BigDecimal zero = new BigDecimal(0);
                //100值
                BigDecimal hundred = new BigDecimal(100);
                CockpitHgckInfoSpVO item = null;
                //统计其他行数据
                for (int i = num; i < infoList.size(); i++) {
                    item = infoList.get(i);
                    if (null != item.getCke()) {
                        cke = cke.add(item.getCke());
                    }
                    if (null != item.getSqCke()) {
                        sqCke = sqCke.add(item.getSqCke());
                    }
                    if (null != item.getTse()) {
                        tse = tse.add(item.getTse());
                    }
                    if (null != item.getSqTse()) {
                        sqTse = sqTse.add(item.getSqTse());
                    }
                }
                otherVo.setCke(cke);
                otherVo.setSqCke(sqCke);
                //ckeZb=cke/(合计行的cke)*100
                if (null != hjVo.getCke() && !zero.equals(hjVo.getCke())) {
                    otherVo.setCkeZb(cke.divide(hjVo.getCke(),
                            3, RoundingMode.HALF_UP)
                            .multiply(hundred).setScale(1));
                }
                otherVo.setTse(tse);
                otherVo.setSqTse(sqTse);
                //tseZb=tse/(合计行的tse)*100
                if (null != hjVo.getTse() && !zero.equals(hjVo.getTse())) {
                    otherVo.setTseZb(cke.divide(hjVo.getTse(),
                            3, RoundingMode.HALF_UP)
                            .multiply(hundred).setScale(1));
                }
                //出口额同比=(出口额-上期出口额)/上期出口额*100
                if (!zero.equals(sqCke)) {
                    otherVo.setCkeTb(cke.subtract(sqCke)
                            .divide(sqCke, 3, RoundingMode.HALF_UP)
                            .multiply(hundred).setScale(1));
                }
                //退税额同比=(退税额-上期退税额)/上期退税额*100
                if (!zero.equals(sqTse)) {
                    otherVo.setTseTb(tse.subtract(sqTse)
                            .divide(sqTse, 3, RoundingMode.HALF_UP)
                            .multiply(hundred).setScale(1));
                }
            } else {
                //按照BBLC升序排序，添加除合计行外的所有数据
                for (int i = 0; i < infoList.size(); i++) {
                    list.add(infoList.get(i));
                }
            }
        }
        return list;
    }

    /**
     * 分口岸统计信息
     * @param dto
     * @return
     */
    private List<CockpitHgckInfoKaVO> hgckInfoKa(CockpitDTO dto){
        List<CockpitHgckInfoKaVO> list = new ArrayList<>();
        //查询分口岸出口退税统计信息
        List<CockpitHgckInfoKaVO> infoList = cockpitMapper.hgckInfoKa(dto);
        if (!CollectionUtils.isEmpty(infoList)) {
            if (infoList.size() > 11) {
                //合计行
                CockpitHgckInfoKaVO hjVo = infoList.get(0);
                //按照BBLC升序排序，添加除合计行外的前十行数据
                for (int i = 1; i < 11; i++) {
                    list.add(infoList.get(i));
                }
                //第12行到最后一行做合并处理
                CockpitHgckInfoKaVO otherVo = new CockpitHgckInfoKaVO();
                list.add(otherVo);
                otherVo.setHgmc("其他");
                //其他出口额总和
                BigDecimal cke = new BigDecimal(0);
                //其他上期出口额总和
                BigDecimal sqCke = new BigDecimal(0);
                //0值
                BigDecimal zero = new BigDecimal(0);
                //100值
                BigDecimal hundred = new BigDecimal(100);
                CockpitHgckInfoKaVO item = null;
                //统计其他行数据
                for (int i = 11; i < infoList.size(); i++) {
                    item = infoList.get(i);
                    if (null != item.getCke()) {
                        cke = cke.add(item.getCke());
                    }
                    if (null != item.getSqCke()) {
                        sqCke = sqCke.add(item.getSqCke());
                    }
                }
                otherVo.setCke(cke);
                otherVo.setSqCke(sqCke);
                //ckeZb=cke/(合计行的cke)*100
                if (null != hjVo.getCke() && !zero.equals(hjVo.getCke())) {
                    otherVo.setCkeZb(cke.divide(hjVo.getCke(),
                            3, RoundingMode.HALF_UP)
                            .multiply(hundred).setScale(1));
                }
                //出口额同比=(出口额-上期出口额)/上期出口额*100
                if (!zero.equals(sqCke)) {
                    otherVo.setCkeTb(cke.subtract(sqCke)
                            .divide(sqCke, 3, RoundingMode.HALF_UP)
                            .multiply(hundred).setScale(1));
                }
            } else {
                //按照BBLC升序排序，添加除合计行外的所有数据
                for (int i = 1; i < infoList.size(); i++) {
                    list.add(infoList.get(i));
                }
            }
        }
        return list;
    }

    /**
     * 分国别统计信息
     * @param dto
     * @return
     */
    private List<CockpitHgckInfoGbVO> hgckInfoGb(CockpitDTO dto){
        List<CockpitHgckInfoGbVO> list = new ArrayList<>();
        //查询分口岸出口退税统计信息
        List<CockpitHgckInfoGbVO> infoList = cockpitMapper.hgckInfoGb(dto);
        if (!CollectionUtils.isEmpty(infoList)) {
            if (infoList.size() > 21) {
                //合计行
                CockpitHgckInfoGbVO hjVo = infoList.get(0);
                //按照BBLC升序排序，添加包括合计行的前二十一行数据
                for (int i = 0; i < 21; i++) {
                    list.add(infoList.get(i));
                }
                //第22行到最后一行做合并处理
                CockpitHgckInfoGbVO otherVo = new CockpitHgckInfoGbVO();
                list.add(otherVo);
                otherVo.setGbMc("其他");
                //其他出口额总和
                BigDecimal cke = new BigDecimal(0);
                //其他上期出口额总和
                BigDecimal sqCke = new BigDecimal(0);
                //其他退税额总和
                BigDecimal tmse = new BigDecimal(0);
                //其他上期退税额总和
                BigDecimal sqTmse = new BigDecimal(0);
                //0值
                BigDecimal zero = new BigDecimal(0);
                //100值
                BigDecimal hundred = new BigDecimal(100);
                CockpitHgckInfoGbVO item = null;
                //统计其他行数据
                for (int i = 21; i < infoList.size(); i++) {
                    item = infoList.get(i);
                    if (null != item.getCke()) {
                        cke = cke.add(item.getCke());
                    }
                    if (null != item.getSqCke()) {
                        sqCke = sqCke.add(item.getSqCke());
                    }
                    if (null != item.getTmse()) {
                        tmse = tmse.add(item.getTmse());
                    }
                    if (null != item.getSqTmse()) {
                        sqTmse = sqTmse.add(item.getSqTmse());
                    }
                }
                otherVo.setCke(cke);
                otherVo.setSqCke(sqCke);
                //ckeZb=cke/(合计行的cke)*100
                if (null != hjVo.getCke() && !zero.equals(hjVo.getCke())) {
                    otherVo.setCkeZb(cke.divide(hjVo.getCke(),
                            3, RoundingMode.HALF_UP)
                            .multiply(hundred).setScale(1));
                }
                otherVo.setTmse(tmse);
                otherVo.setSqTmse(sqTmse);
                //tseZb=tse/(合计行的tse)*100
                if (null != hjVo.getTmse() && !zero.equals(hjVo.getTmse())) {
                    otherVo.setTmseZb(cke.divide(hjVo.getTmse(),
                            3, RoundingMode.HALF_UP)
                            .multiply(hundred).setScale(1));
                }
                //出口额同比=(出口额-上期出口额)/上期出口额*100
                if (!zero.equals(sqCke)) {
                    otherVo.setCkeTb(cke.subtract(sqCke)
                            .divide(sqCke, 3, RoundingMode.HALF_UP)
                            .multiply(hundred).setScale(1));
                }
                //退税额同比=(退税额-上期退税额)/上期退税额*100
                if (!zero.equals(sqTmse)) {
                    otherVo.setTmseTb(tmse.subtract(sqTmse)
                            .divide(sqTmse, 3, RoundingMode.HALF_UP)
                            .multiply(hundred).setScale(1));
                }
            } else {
                //按照BBLC升序排序，添加除合计行外的所有数据
                for (int i = 0; i < infoList.size(); i++) {
                    list.add(infoList.get(i));
                }
            }
        }
        return list;
    }

    /**
     * 查询函调情况
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    public CockpitHdInfoVO hdInfo(CockpitDTO dto) {
        handleDTO(dto);
        CockpitHdInfoVO vo = new CockpitHdInfoVO();
        try{
            //发出核实函总数、发出核实函退税额、已收到复函总数、已收到复函退税额
            CockpitHdInfoVO clientVo = cockpitMapper.hdInfoCli(dto);
            //接收核实函总数、接收核实函退税额、已复函总数、已复函退税额
            CockpitHdInfoVO serverVo = cockpitMapper.hdInfoSer(dto);
            //即将逾期的未复（接收）函份数
            CockpitService cockpitService = (CockpitService) AopContext.currentProxy();
            CockpitHdInfoVO yqVo = cockpitService.yqInfo(dto);
            if (null != clientVo){
                vo.setFahnum(clientVo.getFahnum());
                vo.setFahtse(divideWan(clientVo.getFahtse()));
                vo.setFuhnum(clientVo.getFuhnum());
                vo.setFuhtse(divideWan(clientVo.getFuhtse()));
            }
            if (null != serverVo){
                vo.setFahnum2(serverVo.getFahnum2());
                vo.setFahtse2(divideWan(serverVo.getFahtse2()));
                vo.setFuhnum2(serverVo.getFuhnum2());
                vo.setFuhtse2(divideWan(serverVo.getFuhtse2()));
            }
            if (null != yqVo){
                vo.setYqnum(yqVo.getYqnum());
            }
        }catch (Exception e){
            logger.error("查询函调情况出错：",e);
            throw new BusinessException("查询函调情况出错");
        }
        return vo;
    }

    /**
     * 查询逾期情况
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public CockpitHdInfoVO yqInfo(CockpitDTO dto) {
        CockpitHdInfoVO yqVo = cockpitMapper.hdInfoYq(dto);
        return yqVo;
    }

    /**
     * 查询函调情况下钻信息
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.JSXT)
    public List<CockpitHdInfoXzVO> hdInfoXz(CockpitDTO dto,List<CockpitHdInfoXzVO> yqList) {
        List<CockpitHdInfoXzVO> list = null;
        try{
            //发出核实函总数、发出核实函退税额、已收到复函总数、已收到复函退税额
            list = cockpitMapper.hdInfoCliXz(dto);
            //接收核实函总数、接收核实函退税额、已复函总数、已复函退税额
            List<CockpitHdInfoXzVO> serverList = cockpitMapper.hdInfoSerXz(dto);
            //list转map
            Map<String,CockpitHdInfoXzVO> serverMap = serverList.stream().collect(
                    Collectors.toMap(CockpitHdInfoXzVO::getPreDm, Function.identity()));
            Map<String,CockpitHdInfoXzVO> yqMap = yqList.stream().collect(
                    Collectors.toMap(CockpitHdInfoXzVO::getPreDm, Function.identity()));
            String preDm = null;
            CockpitHdInfoXzVO serverVo = null;
            CockpitHdInfoXzVO yqVo = null;
            for (CockpitHdInfoXzVO item : list){
                preDm = item.getPreDm();
                if (null != serverMap.get(preDm)){
                    serverVo = serverMap.get(preDm);
                    item.setFahnum2(serverVo.getFahnum2());
                    item.setFahtse2(serverVo.getFahtse2());
                    item.setFuhnum2(serverVo.getFuhnum2());
                    item.setFuhtse2(serverVo.getFuhtse2());
                }
                if (null != yqMap.get(preDm)){
                    item.setYqnum(yqMap.get(preDm).getYqnum());
                }
            }
        }catch (Exception e){
            logger.error("查询函调情况下钻信息出错：",e);
            throw new BusinessException("查询函调情况下钻信息出错");
        }
        return list;
    }

    /**
     * 查询逾期情况下钻信息
     * @param dto
     * @return
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<CockpitHdInfoXzVO> yqInfoXz(CockpitDTO dto) {
        handleDTO(dto);
        //查询需要截取的税务机关代码位数
        int subNum = cockpitMapper.getSubNum(dto);
        dto.setSubNum(subNum);
        //即将逾期的未复（接收）函份数
        List<CockpitHdInfoXzVO> yqList = cockpitMapper.hdInfoYqXz(dto);
        return yqList;
    }

    /**
     * 处理数据除以一万
     * @param num
     * @return
     */
    private BigDecimal divideWan(BigDecimal num){
        if (null == num){
            return null;
        }else {
            return num.divide(new BigDecimal(10000),2,RoundingMode.HALF_UP);
        }
    }
}
