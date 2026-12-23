package com.tl.bjts.swgl.glfw.service.impl;

import com.tl.bjts.swgl.glfw.dao.DcbTszbcsTjProfileMapper;
import com.tl.bjts.swgl.glfw.dao.ExtraMapper;
import com.tl.bjts.swgl.glfw.dao.TlMapper;
import com.tl.bjts.swgl.glfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.domain.extra.DcbTszbcsTjProfile;
import com.tl.bjts.swgl.glfw.model.domain.extra.TszbcsStatData;
import com.tl.bjts.swgl.glfw.model.dto.extra.TszbcsDTO;
import com.tl.bjts.swgl.glfw.model.vo.CktmsdabVO;
import com.tl.bjts.swgl.glfw.model.vo.extra.*;
import com.tl.bjts.swgl.glfw.model.vo.shfhfz.FztsNsrxxVO;
import com.tl.bjts.swgl.glfw.service.CommonQuerySevice;
import com.tl.bjts.swgl.glfw.service.ExtraService;
import com.tl.bjts.swgl.glfw.utils.*;
import javautil.Pair;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Stream;

/**
 * 描述:附加功能实现服务
 *     包括退税指标测算
 * 作者 likun
 * 时间 2020-06-04 14:26
 */
@Service
public class ExtraServiceImpl implements ExtraService{
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    CommonService commonService;

    @Autowired
    ExtraMapper extraMapper;

    @Autowired
    TlMapper tlMapper;

    @Autowired
    DcbTszbcsTjProfileMapper dcbTszbcsTjProfileMapper;

    @Autowired
    @Qualifier("jdbcCommonQuerySevice")
    CommonQuerySevice jdbcCommonQuerySevice;

    public static String currentYear = "";//系统时间对应的当前年份

    public static String currentMonth = "";//系统时间对应的当前月份

    public static String currentYMD = ""; //获取系统当前年月的首日日期 yyyy-MM-dd

    String monthFormat = "%02d"; //月份显示格式 如果月份为1，则展示为01

    @Override
    public List<TszbcsListVO> queryTszbcsList(TszbcsDTO dto) {
        return extraMapper.queryTszbcsList(dto);
    }

    @Override
    public Map queryTszbcsListSum(TszbcsDTO dto) {
        return extraMapper.queryTszbcsListSum(dto);
    }

    @Override
    public List<TszbcsSbztVO> queryTszbcsSbzt(TszbcsDTO dto) {
        return  extraMapper.queryTszbcsSbzt(dto);
    }

    @Override
    public List<TszbcsTjDdbdVO> statTszbcsDdbz(TszbcsDTO dto) {
        //设置上报状态为已上报
        dto.setSbbz(TlConstUtil.TSZBCS_SBBZ_YSB);
        return extraMapper.statTszbcsDdbz(dto);
    }

    @Override
    public List<TszbcsTjTsxqVO> statTszbcsTsxq(TszbcsDTO dto) {
        //设置上报状态为已上报
        dto.setSbbz(TlConstUtil.TSZBCS_SBBZ_YSB);
        return extraMapper.statTszbcsTsxq(dto);
    }

    @Override
    /**
     * 退税指标测算局端数据统计获取服务
      一、获取dcb_nsr_ysbqc的有效企业并对其进行循环处理
      二、统计处理
         统计1：【全部】审核系统，统计上个月实际申报出口销售额和免抵额、应退税额。SYSB_CKE、SYSB_MDE、SYSB_TSE
         统计2：【全部】审核系统，统计截止到月初前近六个月内出口的未申报报关单KSB_CKE
         统计3：【外贸】审核系统，截止到月初，近六个月内收到的未申报进项发票WSB_JXFPSE
         统计4：【生产】底帐系统，上月的专票销项税额SYKP_XXSE
         统计5：【生产】底帐系统，上月的专票进项税额SYKP_JXSE
         统计6：【生产】底帐系统，所属期为上月的已认证抵扣税额SYKP_RZDK
         统计7：【生产】审核系统，上个月已审批的免抵退已退税额MDTYTSE
         统计8：【生产】金三系统，上个征期增值税报表的期末留抵税额SQLDSE
      三、写入统计结果表dcb_tszbcs_tj表
     */
    public void scheduleTszbcsStat() {
         //一、获取dcb_nsr_ysbqc的有效企业并对其进行循环处理
        List nsrYsbqcList = extraMapper.getNsrYsbqcList();
        if(CollectionUtils.isEmpty(nsrYsbqcList)){
            logger.info("退税指标测算局端数据统计,没有待统计的企业信息");
            return;
        }
        logger.info("退税指标测算局端数据统计,待统计企业信息【" + nsrYsbqcList.size() + "】条。") ;
        //循环处理待统计的数据
        Stream<Map> dtjStream = nsrYsbqcList.stream();
        dtjStream.forEach( item ->{
            Long startTime = System.currentTimeMillis();
            item = SnippetUtils.transformUpperCase(item);
            BigDecimal nsrdzdah = (BigDecimal) item.get("nsrdzdah"); //纳税人电子档案号
            String tsjsfsDm = (String)item.get("tsjsfs_dm"); //退税计算方式代码
            String bz = ""; //备注
            if(StringUtils.isBlank(tsjsfsDm)){
                return;
            }
            //获取系统当前年月的上一个年月（真正需要处理的年月）
            //统计数据对象
            DcbTszbcsTjProfile tjProfile = new DcbTszbcsTjProfile();
            tjProfile.setNsrdzdah(nsrdzdah);
            tjProfile.setTjnd(getCurrentYear());
            tjProfile.setTjyf(getCurrentMonth());
            tjProfile.setTsjsfsDm(tsjsfsDm);
            tjProfile.setTjstime(new Date());

            //系统当前年月
            String currentYm = getCurrentYMD(); //记录的当前年月日  yyyy-MM-dd
            //2、根据nsrdzdah到tl_bjts.gs_dj_cktmsdab表获得cpcode
            CktmsdabVO cktmsdabVO = tlMapper.getNsrxxByNsrdzdah(nsrdzdah);
            if(cktmsdabVO == null){
                logger.warn("退税指标测算局端数据统计,nsrdzdah=" + nsrdzdah + "在gs_dj_cktmsdab中不存在。");
                throw new BusinessException("退税指标测算局端数据统计,nsrdzdah=" + nsrdzdah + "在gs_dj_cktmsdab中不存在。");
            }
            String cpcode = cktmsdabVO.getCpcode();
            if(StringUtils.isBlank(cpcode)){
                logger.warn("退税指标测算局端数据统计,nsrdzdah=" + nsrdzdah + "在gs_dj_cktmsdab中不存在cpcode。");
                throw new BusinessException("退税指标测算局端数据统计,nsrdzdah=" + nsrdzdah + "在gs_dj_cktmsdab中不存在cpcode。");
            }
            //企业海关代码-为后面获取登记序号使用
            String qyhgdm = cktmsdabVO.getQyhgdm();
            //纳税人识别号
            String nsrsbh = cktmsdabVO.getNsrsbh();
            try {
                //统计1：【全部】审核系统，统计上个月实际申报出口销售额和免抵额、应退税额
                getSbckeSbmdeSbtse4Tszbcs(cpcode,currentYm,tjProfile);
                //统计2、【全部】审核系统，统计截止到月初前近六个月内出口的未申报报关单
                getKsbtse4Tszbcs(cpcode,currentYm,tjProfile);
                if(TlConst.TSJSFS_WM.equals(tsjsfsDm)){ //外贸
                    //统计3：【外贸】审核系统，截止到月初，近六个月内收到的未申报进项发票WSB_JXFPSE
                    getWsbJxfpse4Tszbcs(cpcode,currentYm,tjProfile);
                }else{
                  //统计4：【生产】底帐系统，上月的专票销项税额SYKP_XXSE
                    getSykpXxse4Tszbcs(nsrsbh,currentYm,tjProfile);
                  //统计5：【生产】底帐系统，上月的专票进项税额SYKP_JXSE
                    getSykpJxse4Tszbcs(nsrsbh,currentYm,tjProfile);
                  //统计6：【生产】底帐系统，所属期为上月的已认证抵扣税额SYKP_RZDK
                    getSykpRzdk4Tszbcs(nsrsbh,currentYm,tjProfile);
                    //统计7：【生产】审核系统，上个月已审批的免抵退已退税额MDTYTSE
                    getMdtytse4Tszbcs(cpcode,currentYm,tjProfile);
                   //统计8：【生产】金三系统，上个征期增值税报表的期末留抵税额SQLDSE
                    getSqldse4Tszbcs(qyhgdm,currentYm,tjProfile);
                }
                Long endTime = System.currentTimeMillis();
                bz = "共耗时" + SnippetUtils.formattime(endTime - startTime);
            }catch (BusinessException e){
                logger.error(e.getMsg());
                bz = e.getMsg();
            }catch(Exception e){
                logger.error("退税指标测算统计-数据获取可申报出口额出错{}",e);
                bz = e.toString();
            }finally {
                tjProfile.setTjetime(new Date());
                tjProfile.setBz(SnippetUtils.getStrByLength(bz,200));
                try{
                    dcbTszbcsTjProfileMapper.insertSelective(tjProfile);
                }catch(Exception e){
                    dcbTszbcsTjProfileMapper.updateByPrimaryKeySelective(tjProfile);
                }
            }
        });
    }

    @Override
    /**
     * 使用情况统计
     *  1、根据登录用户权限查询出需要统计的税务机关列表
     *  2、循环税务机关列表
     *      申报户数关联sb_sbxx_hz表在当前所属期并且为TSSB的户数
     *      使用户数、企业填报退税额合计关联dcb_tszbcs_ddbdckxq表
     */
    public List<TszbcsTjSyqkVO> statTszbcsSyqk(TszbcsDTO dto) {
        //根据登录用户权限查询出需要统计的税务机关列表
        List<TszbcsTjSyqkVO> tjSyqkVOS = extraMapper.swjgTjlistBySwjgdm(dto.getSwjgdm());
        if(CollectionUtils.isEmpty(tjSyqkVOS)){
            return null;
        }
        tjSyqkVOS.forEach(item ->{
            Integer sbhs = 0 ,syhs = 0;
            BigDecimal tsehj = BigDecimal.ZERO,syhszb;
            //权限税务机关代码
            String qxswjgdm = TlUtils.getPreSwjgdm(item.getSwjgdm());
            //如果退税机关为省局或市局，额外加上说明
            if(qxswjgdm.length() == 3){
                item.setSwjgmc("全省合计");
            }else if(qxswjgdm.length() == 5){
                item.setSwjgmc(item.getSwjgmc().concat("小计"));
            }
            //查询申报户数
            sbhs = extraMapper.getTjSyqkSbhs(qxswjgdm,dto.getTjnd()+dto.getTjyf());
            //查询使用户数和退税额合计
            Map syhsMap = SnippetUtils.transformUpperCase(extraMapper.getTjSyqkSyhsTseHj(qxswjgdm,dto.getTjnd(),dto.getTjyf()));
            if(syhsMap != null){
                syhs = ((BigDecimal) syhsMap.get("syhs")).intValue();
                tsehj = (BigDecimal)syhsMap.get("tsehj");
            }
            if(tsehj == null){
                tsehj = BigDecimal.ZERO;
            }
            //使用户数占比
            if(sbhs != 0){
                syhszb = new BigDecimal((float)syhs / sbhs).setScale(2, BigDecimal.ROUND_HALF_UP);
            }else{
                syhszb = BigDecimal.ZERO;
            }

            item.setSbhs(sbhs);
            item.setSyhs(syhs);
            item.setSyhszb(syhszb);
            item.setTsehj(tsehj);
        });
        return tjSyqkVOS;
    }

    /**
     * 获取申报出口额、申报免抵额、申报退税额（来源为审核系统）
     * @param cpcode
     * @param currentYm 处理记录的统计年月
     * @return
     */
    public void getSbckeSbmdeSbtse4Tszbcs(String cpcode,String currentYm,DcbTszbcsTjProfile tjProfile){
        if(StringUtils.isBlank(cpcode)){
            return ;
        }
        if(StringUtils.isBlank(currentYm)){
            return ;
        }
        BigDecimal jdtjSbcke = null; //申报出口额
        BigDecimal jdtjMde = null; //申报免抵额
        BigDecimal jdtjTse = null; //申报退税额
        String sqid="getSbckeSbmdeSbtse4Tszbcs";
        try {
            Map paramMap = new HashMap();
            paramMap.put("cpcode",cpcode);
            paramMap.put("currentYm",currentYm);
            Map retMap = (Map)jdbcCommonQuerySevice.commonQuery(paramMap,sqid, MultipleDataSourceHolder.SHXT);
            if(retMap != null){
                retMap = SnippetUtils.transformUpperCase(retMap);
                jdtjSbcke = (BigDecimal)retMap.get("jdtj_sbcke");
                jdtjMde = (BigDecimal)retMap.get("jdtj_mde");
                jdtjTse = (BigDecimal)retMap.get("jdtj_tse");
            }
        }catch (Exception e){
            logger.error("统计数据-cpcode={}-统计年月={}-统计【全部】获取申报出口额、申报免抵额、申报退税额出错:{}",cpcode,currentYm,e);
            throw new BusinessException("获取申报出口额、申报免抵额、申报退税额出错" + e.toString());
        }finally {
            tjProfile.setSysbCke(jdtjSbcke);
            tjProfile.setSysbMde(jdtjMde);
            tjProfile.setSysbTse(jdtjTse);
        }
    }

    /**
     * 获取可申报出口额（来源为审核系统）
     * @param cpcode
     * @param currentYm 处理记录的统计年月
     * @return
     */
    public void getKsbtse4Tszbcs(String cpcode,String currentYm,DcbTszbcsTjProfile tjProfile){
        if(StringUtils.isBlank(cpcode)){
            return ;
        }
        if(StringUtils.isBlank(currentYm)){
            return ;
        }
        BigDecimal jdtjKsbcke = null; //可申报出口额
        String sqid="getKsbtse4Tszbcs";
        try {
            Map paramMap = new HashMap();
            paramMap.put("cpcode",cpcode);
            paramMap.put("currentYm",currentYm);
            jdtjKsbcke = (BigDecimal)jdbcCommonQuerySevice.commonQuery(paramMap,sqid, MultipleDataSourceHolder.SHXT);
            //可申报出口额 = 上述获取的金额 + 申报出口额
            BigDecimal jdtjSbcke = tjProfile.getSysbCke();
            if((jdtjKsbcke == null && jdtjSbcke != null) || (jdtjKsbcke != null && jdtjSbcke == null)) {
                if(jdtjKsbcke == null){
                    jdtjKsbcke = BigDecimal.ZERO;
                }
                if(jdtjSbcke == null){
                    jdtjSbcke = BigDecimal.ZERO;
                }
                jdtjKsbcke = jdtjSbcke.add(jdtjKsbcke);
            }
        }catch (Exception e){
            logger.error("统计数据-cpcode={}-统计年月={}-统计【全部】获取可申报出口额出错:{}",cpcode,currentYm,e);
            throw new BusinessException("获取可申报出口额出错出错" + e.toString());
        }finally {
            tjProfile.setKsbCke(jdtjKsbcke);
        }
    }

    /**
     * 【外贸】审核系统，截止到月初，近六个月内收到的未申报进项发票
     * @param cpcode
     * @param currentYm 处理记录的统计年月
     * @return
     */
    public void getWsbJxfpse4Tszbcs(String cpcode,String currentYm,DcbTszbcsTjProfile tjProfile){
        if(StringUtils.isBlank(cpcode)){
            return ;
        }
        if(StringUtils.isBlank(currentYm)){
            return ;
        }
        BigDecimal wsbJxfpse = null; //未申报进项发票税额
        String sqid="getWsbJxfpse4Tszbcs";
        try {
            Map paramMap = new HashMap();
            paramMap.put("cpcode",cpcode);
            paramMap.put("currentYm",currentYm);
            wsbJxfpse = (BigDecimal)jdbcCommonQuerySevice.commonQuery(paramMap,sqid, MultipleDataSourceHolder.SHXT);
        }catch (Exception e){
            logger.error("统计数据-cpcode={}-统计年月={}-统计【外贸】近六个月内收到的未申报进项发票出错:{}",cpcode,currentYm,e);
            throw new BusinessException("近六个月内收到的未申报进项发票出错：" + e.toString());
        }finally {
            tjProfile.setWsbJxfpse(wsbJxfpse);
        }
    }

    /**
     * 【生产】审核系统，上个月已审批的免抵退已退税额
     * @param cpcode
     * @param currentYm 处理记录的统计年月
     * @return
     */
    public void getMdtytse4Tszbcs(String cpcode,String currentYm,DcbTszbcsTjProfile tjProfile){
        if(StringUtils.isBlank(cpcode)){
            return ;
        }
        if(StringUtils.isBlank(currentYm)){
            return ;
        }
        BigDecimal mdtytse = null;
        String sqid="getMdtytse4Tszbcs";
        try {
            Map paramMap = new HashMap();
            paramMap.put("cpcode",cpcode);
            paramMap.put("currentYm",currentYm);
            mdtytse = (BigDecimal)jdbcCommonQuerySevice.commonQuery(paramMap,sqid, MultipleDataSourceHolder.SHXT);
        }catch (Exception e){
            logger.error("统计数据-cpcode={}-统计年月={}-统计【生产】上个月已审批的免抵退已退税额出错:{}",cpcode,currentYm,e);
            throw new BusinessException("上个月已审批的免抵退已退税额出错：" + e.toString());
        }finally {
            tjProfile.setMdtytse(mdtytse);
        }
    }

    /**
     * 【生产】金三系统，上个征期增值税报表的期末留抵税额
     * @param qyhgdm
     * @param currentYm 处理记录的统计年月
     * @return
     */
    public void getSqldse4Tszbcs(String qyhgdm,String currentYm,DcbTszbcsTjProfile tjProfile){
        if(!commonService.supportDb()){ //开发环境、测试环境不支持
            return;
        }
        if(StringUtils.isBlank(qyhgdm)){
            return ;
        }
        if(StringUtils.isBlank(currentYm)){
            return ;
        }
        //根据海关代码从tl_tssh用户的登记表中获取登记序号
        FztsNsrxxVO nsrxxVO = tlMapper.getNsrxxByQyhgdmFromTssh(qyhgdm);
        if(nsrxxVO == null){
            return;
        }
        //登记序号
        String djxh = nsrxxVO.getDjxh();
        //上期留抵税额
        BigDecimal sqldse = null;
        String sqid="getSqldse4Tszbcs";
        try {
            Map paramMap = new HashMap();
            paramMap.put("djxh",djxh);
            paramMap.put("currentYm",currentYm);
            sqldse = (BigDecimal)jdbcCommonQuerySevice.commonQuery(paramMap,sqid, MultipleDataSourceHolder.JSXT);
        }catch (Exception e){
            logger.error("统计数据-qyhgdm={}-统计年月={}-统计【生产】上个征期增值税报表的期末留抵税额出错:{}",qyhgdm,currentYm,e);
            throw new BusinessException("上个征期增值税报表的期末留抵税额出错：" + e.toString());
        }finally {
            tjProfile.setSqldse(sqldse);
        }
    }

    /**
     * 【生产】底帐系统，上月的专票销项税额SYKP_XXSE
     * @param nsrsbh
     * @param currentYm 处理记录的统计年月
     * @return
     */
    public void getSykpXxse4Tszbcs(String nsrsbh,String currentYm,DcbTszbcsTjProfile tjProfile){
        if(!commonService.supportDb()){ //开发环境、测试环境不支持
            return;
        }
        if(StringUtils.isBlank(nsrsbh)){
            return ;
        }
        if(StringUtils.isBlank(currentYm)){
            return ;
        }
        //上月的专票销项税额
        BigDecimal sykpXxse = null;
        String sqid="getSykpXxse4Tszbcs";
        try {
            Map paramMap = new HashMap();
            paramMap.put("nsrsbh",nsrsbh);
            paramMap.put("currentYm",currentYm);
            sykpXxse = (BigDecimal)jdbcCommonQuerySevice.commonQuery(paramMap,sqid, MultipleDataSourceHolder.DZDZ);
        }catch (Exception e){
            logger.error("nsrsbh={}-统计年月={}-统计【生产】上月的专票销项税额出错:{}",nsrsbh,currentYm,e);
            throw new BusinessException("上月的专票销项税额出错：" + e.toString());
        }finally {
            tjProfile.setSykpXxse(sykpXxse);
        }
    }

    /**
     * 【生产】底帐系统，上月的专票进项税额SYKP_JXSE
     * @param nsrsbh
     * @param currentYm 处理记录的统计年月
     * @return
     */
    public void getSykpJxse4Tszbcs(String nsrsbh,String currentYm,DcbTszbcsTjProfile tjProfile){
        if(!commonService.supportDb()){ //开发环境、测试环境不支持
            return;
        }
        if(StringUtils.isBlank(nsrsbh)){
            return ;
        }
        if(StringUtils.isBlank(currentYm)){
            return ;
        }
        //上月的专票进项税额
        BigDecimal sykpJxse = null;
        String sqid="getSykpJxse4Tszbcs";
        try {
            Map paramMap = new HashMap();
            paramMap.put("nsrsbh",nsrsbh);
            paramMap.put("currentYm",currentYm);
            sykpJxse = (BigDecimal)jdbcCommonQuerySevice.commonQuery(paramMap,sqid, MultipleDataSourceHolder.DZDZ);
        }catch (Exception e){
            logger.error("nsrsbh={}-统计年月={}-统计【生产】上月的专票进项税额出错:{}",nsrsbh,currentYm,e);
            throw new BusinessException("上月的专票进项税额出错：" + e.toString());
        }finally {
            tjProfile.setSykpJxse(sykpJxse);
        }
    }

    /**
     * 【生产】底帐系统，所属期为上月的已认证抵扣税额SYKP_RZDK
     * @param nsrsbh
     * @param currentYm 处理记录的统计年月
     * @return
     */
    public void getSykpRzdk4Tszbcs(String nsrsbh,String currentYm,DcbTszbcsTjProfile tjProfile){
        if(!commonService.supportDb()){ //开发环境、测试环境不支持
            return;
        }
        if(StringUtils.isBlank(nsrsbh)){
            return ;
        }
        if(StringUtils.isBlank(currentYm)){
            return ;
        }
        //上月的已认证抵扣税额
        BigDecimal sykpRzdk = null;
        String sqid="getSykpRzdk4Tszbcs";
        try {
            Map paramMap = new HashMap();
            paramMap.put("nsrsbh",nsrsbh);
            paramMap.put("currentYm",currentYm);
            sykpRzdk = (BigDecimal)jdbcCommonQuerySevice.commonQuery(paramMap,sqid, MultipleDataSourceHolder.DZDZ);
        }catch (Exception e){
            logger.error("nsrsbh={}-统计年月={}-统计【生产】上月的已认证抵扣税额出错:{}",nsrsbh,currentYm,e);
            throw new BusinessException("上月的专票进项税额出错：" + e.toString());
        }finally {
            tjProfile.setSykpRzdk(sykpRzdk);
        }
    }

    /**
     * 获取系统时间的当前年份
     * @return
     */
    public  String getCurrentYear() {
        if(StringUtils.isNotBlank(currentYear)){
            return currentYear;
        }
        Calendar date = Calendar.getInstance();
        currentYear  = String.valueOf(date.get(Calendar.YEAR));
        return currentYear;
    }

    /**
     * 获取系统时间的当前月份
     * @return
     */
    public  String getCurrentMonth() {
        if(StringUtils.isNotBlank(currentMonth)){
            return currentMonth;
        }
        Calendar date = Calendar.getInstance();
        currentMonth  = String.format(monthFormat, date.get(Calendar.MONTH) + 1);
        return currentMonth;
    }

    /**
     * 获取系统当前年月的首日日期
     * @return
     */
    public String getCurrentYMD(){
        if(StringUtils.isNotBlank(currentYMD)){
            return currentYMD;
        }
        currentYMD = getCurrentYear() + "-" + getCurrentMonth() + "-01";
        return currentYMD;
    }

}
