package com.tl.bjts.swgl.glfw.service.impl;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.general.util.TPDateUtils;
import com.tl.bjts.swgl.glfw.conf.AppProperties;
import com.tl.bjts.swgl.glfw.dao.FlglpdzbMapper;
import com.tl.bjts.swgl.glfw.dao.RbacMapper;
import com.tl.bjts.swgl.glfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.glfw.model.domain.flglpdzb.FgFlglpdzbDtbhtx;
import com.tl.bjts.swgl.glfw.model.domain.flglpdzb.FgFlglpdzbJcxxtj;
import com.tl.bjts.swgl.glfw.model.dto.flglpdzb.FlglpdzbDTO;
import com.tl.bjts.swgl.glfw.model.vo.flglpdzb.FlglpdzbDtbhtxVO;
import com.tl.bjts.swgl.glfw.model.vo.flglpdzb.FlglpdzbJcxxtjVO;
import com.tl.bjts.swgl.glfw.service.CommonQuerySevice;
import com.tl.bjts.swgl.glfw.service.FlglpdzbService;
import com.tl.bjts.swgl.glfw.utils.TlUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.util.*;

/**
 * 说明：分类管理评定指标服务实现类
 * 作者：李坤
 * 时间：2/11/20
 */
@Service
public class FlglpdzbServiceImpl implements FlglpdzbService{
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    FlglpdzbMapper flglpdzbMapper;

    @Autowired
    CommonService commonService;

    @Autowired
    @Qualifier("jdbcCommonQuerySevice")
    CommonQuerySevice jdbcCommonQuerySevice;

    @Autowired
    RbacMapper rbacMapper;

    public static String lastYearLastDay = "";//系统时间的上一年的最后一天
    public static String lastYearFirstDay = "";//系统时间的上一年的第一天
    public static String thisYearFirstDay = "";//系统时间的今年的第一天
    public static String lastYear = "";//系统时间的上一年

    @Override
    public List<FlglpdzbJcxxtjVO> queryJcxxtj(FlglpdzbDTO dto) {
        if(StringUtils.isBlank(dto.getSwjg_dm())){
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(dto.getSwjg_dm()));
        }
        return flglpdzbMapper.queryJcxxtj(dto);
    }

    @Override
    public Long queryJcxxtjCount(FlglpdzbDTO dto) {
        if(StringUtils.isBlank(dto.getSwjg_dm())){
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(dto.getSwjg_dm()));
        }
        return flglpdzbMapper.queryJcxxtj_Stat(dto);
    }

    @Override
    public List<FlglpdzbDtbhtxVO> queryDtbhtx(FlglpdzbDTO dto) {
        if(StringUtils.isBlank(dto.getSwjg_dm())){
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(dto.getSwjg_dm()));
        }
        return flglpdzbMapper.queryDtbhtx(dto);
    }

    @Override
    public Long queryDtbhtxCount(FlglpdzbDTO dto) {
        if(StringUtils.isBlank(dto.getSwjg_dm())){
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(commonService.getQxdm()));
        }else {
            dto.setSwjg_dm(TlUtils.getPreSwjgdm(dto.getSwjg_dm()));
        }
        return flglpdzbMapper.queryDtbhtx_Stat(dto);
    }

    //    @Transactional
    public void dealJcxxtjDtbhtx(String swjgdm) {
        //查询所有备案的企业
        List<Map> epList = flglpdzbMapper.queryAllEnterprise(swjgdm);
        if(CollectionUtils.isEmpty(epList)){
            return;
        }
        String ssny = TPDateUtils.dateToString(new Date(),"yyyyMM");//当前所属年月
        String preSsny = TPDateUtils.dateToString(DateUtils.addMonths(new Date(),-1),"yyyyMM");//上一个所属年月
        //处理每一个企业
        for(Map map : epList){
            String cpcode = (String)map.get("cpcode");
            String swjg_dm = (String)map.get("swjg_dm");
            String nsrsbh = (String)map.get("nsrsbh");
            String djxh = (String)map.get("djxh");//获取登记序号(金三系统)
            FgFlglpdzbJcxxtj jcxxtj = new FgFlglpdzbJcxxtj();

            String flglcd = getFlglcdByCpcode(cpcode);//获取评定前分类管理等级
            String slqyfrNew = getSlqyfrNew(cpcode); //获取四类出口企业的法定代表人新成立的出口企业
            List<String> jcajList = getJcajByDjxh(djxh); //获取稽查案件请情况
            Short jcajNum = new Short("0"); //稽查案件数量
            String jcajWh = null; //稽查案件文号
            if(!CollectionUtils.isEmpty(jcajList)){
                jcajNum = new Integer(jcajList.size()).shortValue();
                jcajWh = String.join(",", jcajList);
            }
            String nsxydj = null;//todo 纳税信用登记（金三系统）
            String flglHg = null;//todo  (海关数据)
            String flglWg = null; //todo（外汇局）
            String Lhcjsxqy = null; ////todo(单一窗口)

            jcxxtj.setId(commonService.nextVal("fg_flglpdzb_jcxxtj"));
            jcxxtj.setNsrsbh(nsrsbh);
            jcxxtj.setSsny(ssny);
            jcxxtj.setSwjgDm(swjg_dm);
            jcxxtj.setQylx(getQylxByCpcode(cpcode));
            jcxxtj.setShxtbazt(getShxtBaztByCpcode(cpcode));
            jcxxtj.setJsxtqyzt(getJsxtQyztByDjxh(djxh));
            jcxxtj.setFlglcd(flglcd);
            jcxxtj.setSndQmjzc(getSndQmjzcByDjxh(djxh));
            jcxxtj.setSndCktse(getSndCktseByCpcode(cpcode));
            jcxxtj.setNsxydj(nsxydj);
            jcxxtj.setFlglHg(flglHg);
            jcxxtj.setFlglWg(flglWg);
            jcxxtj.setScsbzjljys(getScsbzjljysByCpcode(cpcode).shortValue());
            jcxxtj.setSwdjrq(getSwdjrqByDjxh(djxh));
            jcxxtj.setJcajNum(jcajNum);
            jcxxtj.setJcajWh(jcajWh);
            jcxxtj.setSlqyfrAll(null);//todo(目前无脚本)
            jcxxtj.setSlqyfrNew(slqyfrNew);
            jcxxtj.setLhcjsxqy(Lhcjsxqy);
            jcxxtj.setLrrq(new Date());
            jcxxtj.setClbz(null);
            jcxxtj.setClrq(new Date());
            jcxxtj.setCpcode(cpcode);
            jcxxtj.setSndLjlgywsb(getSndLjlgywsbByCpcode(cpcode).shortValue());
            try{
                flglpdzbMapper.insertJcxxtj(jcxxtj);
            }catch (Exception e){
                logger.error("执行insertJcxxtj出错{}：{}",nsrsbh,e);
                try {
                    //根据纳税人识别号和所属年月更新
                    flglpdzbMapper.updateJcxxtj(jcxxtj);
                }catch (Exception e2){
                    logger.error("执行updateJcxxtj出错{}：{}",nsrsbh,e2);
                }
            }

            //满足某个条件，写入动态变化提醒表
            //根据nsrsbh+ssny(上个月)查找fg_flglpdzb_jcxxtj报
            FlglpdzbJcxxtjVO jcxxtjVO = flglpdzbMapper.queryByNsrsbhSsny(nsrsbh,preSsny);
            boolean insertFlag = false; //是否写入查找fg_flglpdzb_dtbhtx表
            if(jcxxtjVO == null){
                continue;
            }
            //处理记录是否有变化
            //纳税信用登记发生改变
            if(nsxydj != null && jcxxtjVO.getNsxydj() != null && !nsxydj.equals(jcxxtjVO.getNsxydj())){
                insertFlag = true;
            }
            //海关企业信用管理类别发生改变
            if(flglHg != null && jcxxtjVO.getFlgl_hg() != null && !flglHg.equals(jcxxtjVO.getFlgl_hg())){
                insertFlag = true;
            }

            //外汇管理的分类管理等级发生改变
            if(flglWg != null && jcxxtjVO.getFlgl_wg() != null && !flglWg.equals(jcxxtjVO.getFlgl_wg())){
                insertFlag = true;
            }

            //被列为国家联合惩戒对象的失信企业发生改变
            if(Lhcjsxqy != null && jcxxtjVO.getLhcjsxqy() != null && !Lhcjsxqy.equals(jcxxtjVO.getLhcjsxqy())){
                insertFlag = true;
            }

            if(insertFlag){
                FgFlglpdzbDtbhtx dtbhtx = new FgFlglpdzbDtbhtx();
                dtbhtx.setId(commonService.nextVal("fg_flglpdzb_dtbhtx"));
                dtbhtx.setNsrsbh(nsrsbh);
                dtbhtx.setSwjgDm(swjg_dm);
                dtbhtx.setSsny(ssny);
                dtbhtx.setNsxydjBy(nsxydj);
                dtbhtx.setNsxydjSy(jcxxtjVO.getNsxydj());
                dtbhtx.setHgflglBy(flglHg);
                dtbhtx.setHgflglSy(jcxxtjVO.getFlgl_hg());
                dtbhtx.setWgflglBy(flglWg);
                dtbhtx.setWgflglSy(jcxxtjVO.getFlgl_wg());
                dtbhtx.setSxqyBy(Lhcjsxqy);
                dtbhtx.setSxqySy(jcxxtjVO.getLhcjsxqy());
                dtbhtx.setJcajNum(jcajNum);
                dtbhtx.setJcajWh(jcajWh);
                dtbhtx.setSlqyfrNew(slqyfrNew);
                dtbhtx.setFlglcd(flglcd);
                dtbhtx.setLrrq(new Date());
                dtbhtx.setCpcode(cpcode);
                try{
                    flglpdzbMapper.insertDtbhtx(dtbhtx);
                }catch (Exception e){
                    logger.error("执行insertDtbhtx出错{}：{}",nsrsbh,e);
                    try {
                        flglpdzbMapper.updateDtbhtx(dtbhtx);
                    }catch (Exception e2){
                        logger.error("执行updateDtbhtx出错{}：{}",nsrsbh,e2);
                    }
                }
            }
        }
    }

    /**
     * 根据cpcode获取企业类型
     * @param cpcode
     * @return
     */
    public String getQylxByCpcode(String cpcode){
        String sqid="getQylxByCpcode";
        return (String)jdbcCommonQuerySevice.commonQuery(cpcode,sqid,MultipleDataSourceHolder.SHXT);
    }

    /**
     * 据根据cpcode查询企业备案状态
     * @param cpcode
     * @return
     */
    public String getShxtBaztByCpcode(String cpcode){
        String sqid="getBaztByCpcode";
        return (String)jdbcCommonQuerySevice.commonQuery(cpcode,sqid,MultipleDataSourceHolder.SHXT);
    }

    /**
     * 根据cpcode查询评定前分类管理等级
     * @param cpcode
     * @return
     */
    public String getFlglcdByCpcode(String cpcode){
        String sqid="getFlglcdByCpcode";
        return (String)jdbcCommonQuerySevice.commonQuery(cpcode,sqid,MultipleDataSourceHolder.SHXT);
    }

    /**
     * 根据cpcode查询自首笔申报出口退（免）税之日起至评定时未满12个月
     * @param cpcode
     * @return
     */
    public Integer getScsbzjljysByCpcode(String cpcode){
        String sqid="getScsbzjljysByCpcode";
        Integer cs = (Integer) jdbcCommonQuerySevice.commonQuery(cpcode,sqid,MultipleDataSourceHolder.SHXT);
        return cs == null ? 0 : cs;
    }

    /**
     * 根据cpcode查询上一年度累计未申报的月份数
     * @param cpcode
     * @return
     */
    public Integer getSndLjlgywsbByCpcode(String cpcode){
        Map paramMap = new HashMap();
        paramMap.put("cpcode",cpcode);
        paramMap.put("slrqq",getLastYearFirstDay()); //受理日期起
        paramMap.put("slrqz",getThisYearFirstDay()); //受理日期止
        Integer cs =  rbacMapper.getSndLjlgywsbByCpcode(paramMap);
        return cs == null ? 0 : cs;
    }

    /**
     * 根据cpcode查询四类出口企业的法定代表人新成立的出口企业
     *  注意：从tl_tssh用户下取数
     * @param cpcode
     * @return
     */
    public String getSlqyfrNew(String cpcode){
        if(StringUtils.isBlank(cpcode)){
            return null;
        }
        try {
            return flglpdzbMapper.getSlqyfrNew(cpcode);
        }catch (Exception e){
            logger.error("根据cpcode查询四类出口企业的法定代表人新成立的出口企业出错{}",e);
            return null;
        }
    }

    /**
     * 根据登记序号查询上年度出口退税额
     * @param cpcode
     * @return
     */
    public BigDecimal getSndCktseByCpcode(String cpcode){
        if(!commonService.supportDb()){ //开发环境、测试环境不支持
            return null;
        }
        if(StringUtils.isBlank(cpcode)){
            return null;
        }
        String sqid="getSeTksByCpcode";
        try {
            Map paramMap = new HashMap();
            paramMap.put("cpcode",cpcode);
            paramMap.put("ssyear",getLastYear());
            BigDecimal seTks = (BigDecimal)jdbcCommonQuerySevice.commonQuery(paramMap,sqid,MultipleDataSourceHolder.SHXT);
            if(seTks == null){
                seTks = BigDecimal.ZERO;
            }

            sqid="getSeFnsByCpcode";
            BigDecimal seFns = (BigDecimal)jdbcCommonQuerySevice.commonQuery(paramMap,sqid,MultipleDataSourceHolder.SHXT);
            if(seFns == null){
                seFns = BigDecimal.ZERO;
            }
            return  seTks.subtract(seFns);
        }catch (Exception e){
            logger.error("根据登记序号查询上年度出口退税额出错{}",e);
            return null;
        }
    }

    /**
     * 根据纳税人识别号查询登记序号
     * @param nsrsbh
     * @return
     */
    public String getDjxhByNsrsbh(String nsrsbh){
        if(!commonService.supportDb()){ //开发环境、测试环境不支持
            return null;
        }
        String sqid="selectDjxhByNsrsbh";
        try {
            return (String)jdbcCommonQuerySevice.commonQuery(nsrsbh,sqid,MultipleDataSourceHolder.JSXT);
        }catch (Exception e){
            logger.error("根据纳税人识别号查询登记序号{}",e);
            return null;
        }
    }

    /**
     * 据根据djxh查询企业状态
     * @param djxh 登记序号
     * @return
     */
    public String getJsxtQyztByDjxh(String djxh){
        if(!commonService.supportDb()){ //开发环境、测试环境不支持
            return null;
        }
        if(StringUtils.isBlank(djxh)){
            return null;
        }
        String sqid="getJsxtQyztByDjxh";
        try {
            return  (String)jdbcCommonQuerySevice.commonQuery(djxh,sqid,MultipleDataSourceHolder.JSXT);
        }catch (Exception e){
            logger.error("据根据djxh查询企业状态出错{}",e);
            return null;
        }
    }

    /**
     * 根据登记序号查询上年度期末净资产
     * @param djxh
     * @return
     */
    public BigDecimal getSndQmjzcByDjxh(String djxh){
        if(!commonService.supportDb()){ //开发环境、测试环境不支持
            return null;
        }
        if(StringUtils.isBlank(djxh)){
            return null;
        }
        String sqid="getSndQmjzcByDjxh";
        try {
            Map paramMap = new HashMap();
            paramMap.put("djxh",djxh);
            paramMap.put("ssqz",getLastYearLastDay());
            return  (BigDecimal)jdbcCommonQuerySevice.commonQuery(paramMap,sqid,MultipleDataSourceHolder.JSXT);
        }catch (Exception e){
            logger.error("根据登记序号查询上年度期末净资产出错{}",e);
            return null;
        }
    }

    /**
     * 获取系统时间的上一个年度的最后一天(以yyyy-MM-dd表示)
     * @return
     */
    public static String getLastYearLastDay() {
        if(StringUtils.isNotBlank(lastYearLastDay)){
            return lastYearLastDay;
        }
        Calendar date = Calendar.getInstance();
        lastYearLastDay  = String.valueOf(date.get(Calendar.YEAR) - 1) + "-12-31";
        return lastYearLastDay;
    }

    /**
     * 获取系统时间的上一个年度的最后一天(以yyyy-MM-dd表示)
     * @return
     */
    public static String getLastYearFirstDay() {
        if(StringUtils.isNotBlank(lastYearFirstDay)){
            return lastYearFirstDay;
        }
        Calendar date = Calendar.getInstance();
        lastYearFirstDay  = String.valueOf(date.get(Calendar.YEAR) - 1) + "-01-01";
        return lastYearFirstDay;
    }

    /**
     * 获取系统时间的上一个年度的最后一天(以yyyy-MM-dd表示)
     * @return
     */
    public static String getThisYearFirstDay() {
        if(StringUtils.isNotBlank(thisYearFirstDay)){
            return thisYearFirstDay;
        }
        Calendar date = Calendar.getInstance();
        thisYearFirstDay  = String.valueOf(date.get(Calendar.YEAR)) + "-01-01";
        return thisYearFirstDay;
    }

    /**
     * 获取系统时间的上一个年度
     * @return
     */
    public static String getLastYear() {
        if(StringUtils.isNotBlank(lastYear)){
            return lastYear;
        }
        Calendar date = Calendar.getInstance();
        lastYear  = String.valueOf(date.get(Calendar.YEAR) - 1);
        return lastYear;
    }

    /**
     * 根据登记序号查询税务登记日期
     * @param djxh
     * @return
     */
    public Date getSwdjrqByDjxh(String djxh){
        if(!commonService.supportDb()){ //开发环境、测试环境不支持
            return null;
        }
        if(StringUtils.isBlank(djxh)){
            return null;
        }
        String sqid="getSwdjrqByDjxh";
        try {
            return  (Date)jdbcCommonQuerySevice.commonQuery(djxh,sqid,MultipleDataSourceHolder.JSXT);
        }catch (Exception e){
            logger.error("根据登记序号查询税务登记日期出错{}",e);
            return null;
        }
    }

    /**
     * 根据登记序号查询近3年稽查案件情况
     * @param djxh  登记序号
     * @return
     */
    public List<String> getJcajByDjxh(String djxh){
        if(!commonService.supportDb()){ //开发环境、测试环境不支持
            return null;
        }
        if(StringUtils.isBlank(djxh)){
            return null;
        }
        String sqid="getJcajByDjxh";
        try {
            List<Map > list =  (List<Map>)jdbcCommonQuerySevice.commonQueryList(djxh,sqid,MultipleDataSourceHolder.JSXT);
            if(CollectionUtils.isEmpty(list)){
                return null;
            }
            List<String> whList = new ArrayList<>();
            for(Map map : list){
                whList.add((String)map.get("jcajbh"));
            }
            return  whList;
        }catch (Exception e){
            logger.error("根据登记序号查询近3年稽查案件情况出错{}",e);
            return null;
        }
    }

}
