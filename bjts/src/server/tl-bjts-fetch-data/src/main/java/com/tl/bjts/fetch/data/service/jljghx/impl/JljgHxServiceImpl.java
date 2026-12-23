package com.tl.bjts.fetch.data.service.jljghx.impl;

import com.tl.bjts.fetch.data.dao.JsxtMapper;
import com.tl.bjts.fetch.data.dao.TlHistoryMxDataMapper;
import com.tl.bjts.fetch.data.dao.scjljg.JljgHxMapper;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import com.tl.bjts.fetch.data.datasource.TargetDataSource;
import com.tl.bjts.fetch.data.exception.BusinessException;
import com.tl.bjts.fetch.data.model.domain.jljghx.HxSbbUpdate;
import com.tl.bjts.fetch.data.model.domain.jljghx.Rwtxb;
import com.tl.bjts.fetch.data.service.CommonServiceImpl;
import com.tl.bjts.fetch.data.service.jljghx.IJljgHxService;
import com.tl.bjts.fetch.data.utils.DateUtils;
import com.tl.bjts.fetch.data.utils.ParamUtils;
import com.tl.bjts.fetch.data.utils.SnippetUtils;
import javautil.NumberUtil;
import javautil.XMLHandler;
import javautil.Zip;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.w3c.dom.Element;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.*;

/**
 * @描述: 进料加工核销服务实现类
 * @作者: likun
 * @时间: 2020/12/3 10:13
 */
@Service
public class JljgHxServiceImpl implements IJljgHxService{
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    private static final DecimalFormat sbnoDecimalFormat_8 = new DecimalFormat("00000000"); // 申报表序号数值格式化(8位)。
    public BigDecimal Hundred = new BigDecimal(100);

    @Autowired
    CommonServiceImpl commonService;
    @Autowired
    JljgHxMapper jljgHxMapper;
    @Autowired
    JsxtMapper jsxtMapper;
    @Autowired
    TlHistoryMxDataMapper tlHistoryMxDataMapper;

    /**
     * 反馈申请执行者
     * @param rwtxb  任务提醒表
     * @param nsrMap 纳税人信息
     */
    public void executeFksq(Rwtxb rwtxb, Map nsrMap) {
        JljgHxServiceImpl proxy=(JljgHxServiceImpl) AopContext.currentProxy();
        String qyhgdm = (String)nsrMap.get("qyhgdm");
        String djxh = proxy.getDjxhByQyhgdm(qyhgdm); //登记序号
        String ywqx = rwtxb.getYwqx();//存加工贸易手册号数据，以逗号隔开
        Long sbid = rwtxb.getYwgjz();//业务关键字（这里是申报id）
        try {
            String jgmyschArr = ""; //以逗号隔开的加工贸易手册号
//            String ssyearArr = ""; //以逗号隔开的实际分配率
            String hxBeginArr = "";  //以逗号隔开的核销起始日期
            String hxEndArr = ""; //以逗号隔开的核销截止日期
            if(StringUtils.isNotBlank(ywqx)){
                JSONObject obj = new JSONObject(ywqx);
                if(!obj.isNull("jgmysch")){
                    jgmyschArr = obj.getString("jgmysch");
                    hxBeginArr = obj.getString("begin");
                    hxEndArr = obj.getString("end");
                }
            }
            Map<String, byte[]> sjbw = hxSjfkProcess(jgmyschArr,hxBeginArr,hxEndArr,djxh);
            if(sjbw.isEmpty()){
                rwtxb.setRwzt_dm(ParamUtils.RWZTDM_FINAL);//任务状态：成功
                return;
            }
            if (!sjbw.isEmpty()){
                rwtxb.setRwzt_dm(ParamUtils.RWZTDM_COMPLETE);//任务状态：数据处理中，等待云平台云平台进行入库操作
                // 申报报文压缩成zip
                ByteArrayOutputStream bos = new ByteArrayOutputStream();
                Zip zip = new Zip(bos);
                for (Map.Entry<String, byte[]> e : sjbw.entrySet()) {
                    zip.makeZip(e.getValue(), e.getKey());
                    // 超过1M换个压缩包
                    if (bos.size() > 1000000) {
                        // 插入一条sb_his_sjfk记录
                        insertHxfk(qyhgdm, sbid, bos.toByteArray());
                        bos.reset();
                    }
                }
                zip.close();
                // 最后一个sb_his_sjfk记录入库
                if (bos.size() > 0) {
                    insertHxfk(qyhgdm, sbid, bos.toByteArray());
                }
            }
        }catch (BusinessException e){
            throw e;
        }catch (Exception e) {
            String retMessage = e.getMessage();
            if(retMessage == null && e instanceof InvocationTargetException){
                retMessage = ((InvocationTargetException) e).getTargetException().getMessage();
            }
            throw new BusinessException(retMessage);
        }
    }

    /**
     * 生成核销表执行者
     * 1.根据sbid删除sb_jljg_hx_sbb表中的数据
     * 2.入库sb_jljg_hx_sbb数据
     * 3.调用生成核销表调整数数据的核心方法
     * 4.插入待同步数据
     * @param rwtxb  任务提醒表
     * @param nsrMap 纳税人信息
     */
    public void executeSchxb(Rwtxb rwtxb, Map nsrMap) {
        BigDecimal HUNDRED = new BigDecimal(100);
        JljgHxServiceImpl proxy=(JljgHxServiceImpl) AopContext.currentProxy();
        String qyhgdm = (String)nsrMap.get("qyhgdm");
        String djxh = proxy.getDjxhByQyhgdm(qyhgdm); //登记序号
        String ywqx = rwtxb.getYwqx();//存加工贸易手册号数据，以逗号隔开
        Long sbid = rwtxb.getYwgjz();//业务关键字（这里是申报id）
        int xh = 0;//序号起始为0
        try {
            String jgmyschStr = ""; //以逗号隔开的加工贸易手册号
            String fplvSjStr = ""; //以逗号隔开的实际分配率
            String hxBeginStr = "";  //以逗号隔开的核销起始日期
            String hxEndStr = ""; //以逗号隔开的核销截止日期
            if(StringUtils.isNotBlank(ywqx)){
                JSONObject obj = new JSONObject(ywqx);
                if(!obj.isNull("jgmysch")){
                    jgmyschStr = obj.getString("jgmysch");
                    hxBeginStr = obj.getString("begin");
                    hxEndStr = obj.getString("end");
                    fplvSjStr = obj.getString("fplvSj");
                }
            }

            if(StringUtils.isBlank(jgmyschStr)){
                throw new BusinessException("已核销手（账）册号取数为空");
            }
            if(StringUtils.isBlank(fplvSjStr)){
                throw new BusinessException("实际分配率取数为空");
            }

            String [] jgmyschArr = jgmyschStr.split(",");
            String [] fplvSjArr = fplvSjStr.split(",");
            String[] hxBeginArr = hxBeginStr.split(","); //核销起始日期
            String[] hxEndArr = hxEndStr.split(","); //核销截止日期

            //1.根据sbid删除sb_jljg_hx_sbb表中的数据
            jljgHxMapper.deleteJljgHxsbbBySbid(sbid);

            //2.入库sb_jljg_hx_sbb数据
            for(int i = 0; i < jgmyschArr.length; i++){
                String ssyear = hxEndArr[i].substring(0,4); //核销年度（取核销截止日期的年度）
                Date hxBgein = DateUtils.strToDateTime(hxBeginArr[i],DateUtils.YMD);//核销起始日期
                Date hxEnd = DateUtils.strToDateTime(hxEndArr[i],DateUtils.YMD); //核销截止日期
                String jgmysch = jgmyschArr[i];//加工贸易手册号
                BigDecimal fplvSj = new BigDecimal(fplvSjArr[i]);//实际分配率
                //将实际分配率调整在0-100之间
                if (fplvSj.compareTo(HUNDRED)==1) {
                    fplvSj = HUNDRED;
                }else if(fplvSj.compareTo(BigDecimal.ZERO)==-1){
                    fplvSj=BigDecimal.ZERO;
                }
                Map<String,Object> paramMap = new HashMap<String,Object>();
                xh = xh + 1;
                paramMap.put("sbid", sbid);
                paramMap.put("xh", xh);
                paramMap.put("sbno", getSbno_8(xh));
                paramMap.put("jgmysch",jgmysch);
                paramMap.put("ssyear",ssyear);
                paramMap.put("hx_begin", hxBgein);
                paramMap.put("hx_end",hxEnd);
                paramMap.put("fplv_sj",fplvSj);
                jljgHxMapper.insertJljgHxsbb(paramMap);

                //3.调用生成核销表申报额、调整额的核心方法
                schxbCoreData(sbid,djxh,ssyear,hxBgein,hxEnd,jgmysch,fplvSj);
            }

            //4.插入待同步数据（核销申报表数据）
            commonService.insertDtbsj(sbid,ParamUtils.TBLX_JLJG_HXSBBTOYUN);
        } catch (BusinessException e){
            throw e;
        }catch (Exception e) {
            logger.error("djxh={}-sbid={}-生成核销表执行者错误-{}",djxh,sbid,e);
            String retMessage = e.getMessage();
            if(retMessage == null && e instanceof InvocationTargetException){
                retMessage = ((InvocationTargetException) e).getTargetException().getMessage();
            }
            throw new BusinessException( retMessage);
        }
    }

    /**
     * 根据海关代码获取登记序号
     * @param qhhgdm 企业海关代码
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public String  getDjxhByQyhgdm(String qhhgdm){
        String djxh = tlHistoryMxDataMapper.selectCpcodeByQyhgdm(qhhgdm);
        if(StringUtils.isBlank(djxh)){
            throw new BusinessException("未查询到企业海关代码，"+ qhhgdm +"的纳税人登记信息");
        }
       return djxh;
    }

    /**
     * 核销数据反馈处理服务
     * @param jgmyschStr  加工贸易手册号
     * @param hxBeginArr 以逗号隔开的核销起始日期
     * @param hxEndArr 以逗号隔开的核销截止日期
     * @param djxh 登记序号
     * @return
     * @throws IOException
     * @throws TransformerException
     * @throws ParserConfigurationException
     */
    private  Map<String, byte[]> hxSjfkProcess(String jgmyschStr,String hxBeginArr,String hxEndArr,String djxh) throws IOException, TransformerException, ParserConfigurationException {
        if(StringUtils.isBlank(jgmyschStr)){
            return null;
        }
        Map<String, byte[]> sjbw = new HashMap();
        try {
            //获取需要核销反馈的业务表（目前只反馈核销的报关单数据）
            List<Map<String, Object>> xmlTblList = jljgHxMapper.selectHxFkTbl();
            // 查询数据，生成报文XML(采用分包)
            for (Map<String, Object> xmlTbl : xmlTblList) {//''0306001913'
                xmlTbl = SnippetUtils.transformUpperCase(xmlTbl);
                List<byte[]> xmlSjList = genSjfkTblFb(jgmyschStr,hxBeginArr,hxEndArr,djxh,xmlTbl);
                if (xmlSjList != null && xmlSjList.size() > 0) {
                    for (int i = 0; i < xmlSjList.size(); i++) {
                        sjbw.put(((String)xmlTbl.get("sbbdm")).concat(ParamUtils.IDENTIFIER_UNDERLINE).concat(String.format("%04d", i)), xmlSjList.get(i));
                    }
                }
            }
        } catch (BusinessException e) {
            logger.error("登记序号[{}]的加工贸易手册号[{}]反馈数据出错:{},", djxh, jgmyschStr, e);
           throw e;
        }catch (Exception e) {
            logger.error("登记序号[{}]的加工贸易手册号[{}]反馈数据出错2:{},", djxh, jgmyschStr, e);
            String retMessage = e.getMessage();
            if(retMessage == null && e instanceof InvocationTargetException){
                retMessage = ((InvocationTargetException) e).getTargetException().getMessage();
            }
            throw new BusinessException(retMessage);
        }
        return sjbw;
    }

    /**
     * 生成核销数据反馈数据并同步到云端
     * @param jgmyschStr  以逗号隔开的加工贸易手册号
     * @param hxBeginStr 以逗号隔开的核销起始日期
     * @param hxEndStr 以逗号隔开的核销截止日期
     * @param djxh 登记序号
     * @param xmlTbl  核销反馈对应的表
     * @return
     * @throws IOException
     * @throws TransformerException
     * @throws ParserConfigurationException
     */
    private  List<byte[]> genSjfkTblFb(String jgmyschStr,String hxBeginStr,String hxEndStr,String djxh,Map<String, Object> xmlTbl)
            throws IOException,TransformerException, ParserConfigurationException {
        List<byte[]> bwList = new ArrayList<byte[]>();
        // 组装参数map
        Map<String, Object> param = new HashMap<String, Object>();
        param.put("djxh", djxh); //加入登记序号
        String[] jgmyschArr = jgmyschStr.split(","); //申请的加工贸易手册号
        String[] hxBeginArr = hxBeginStr.split(","); //核销起始日期
        String[] hxEndArr = hxEndStr.split(","); //核销截止日期
        for(int i = 0; i < jgmyschArr.length; i++){//海关核销数据(需要参数cpcode、ba_no、last_year)
            param.put("ba_no", jgmyschArr[i]);
            param.put("hxBegin", hxBeginArr[i]);
            param.put("hxEnd", hxEndArr[i]);
            genBw(param,bwList,xmlTbl);
        }
        return bwList;
    }

    /**
     * 生成报文
     * @param param  sql需要的参数
     * @param bwList  报文list
     * @param xmlTbl  数据库表
     * @throws ParserConfigurationException
     * @throws IOException
     * @throws TransformerException
     */
    private  void genBw(Map param, List<byte[]> bwList,Map<String, Object> xmlTbl) throws ParserConfigurationException, IOException, TransformerException{
        JljgHxServiceImpl proxy=(JljgHxServiceImpl) AopContext.currentProxy();
        int fbMaxRows = ParamUtils.MAX_FBROWS; // 每个包的记录最大数
        int fbno = 0;
//        String sqlid = (String) xmlTbl.get("sqlid"); // 使用的SQL(由于反馈的数据只有一种业务-核销报关单，这里不采用sqlid的方式)
        String tblname = (String) xmlTbl.get("tblname"); // 主要的工作表
        String gridtag = (String) xmlTbl.get("gridtag"); // XML Grid标签

        // 查询生成XML标签与字段对应关系 (todo 采用缓存)
        List<Map<String, Object>> xmlFieldList = SnippetUtils.transformUpperCase4List(jljgHxMapper.selectFieldByTblname(tblname));

        // 一次性取所有数据
        List<Map<String, Object>> allList = SnippetUtils.transformUpperCase4List(proxy.getJljgHxbgd(param));

        // 如果没有数据，终止循环
        if (allList == null || allList.size() == 0) {
            return;
        }
        while (true) {
            //每次按每个包的记录最大数取子集
            int fromIndex = fbno * fbMaxRows;
            if(fromIndex > allList.size()) break;
            fbno = fbno + 1;
            int toIndex = fbno * fbMaxRows;
            if(toIndex>allList.size()) toIndex = allList.size();
            List<Map<String, Object>> sbsjList =allList.subList(fromIndex, toIndex);
            //生成XML
            XMLHandler xh = new XMLHandler();
            Element taxMLNode = xh.addElement(null, "taxML", null);
            Element gridNode = xh.addElement(taxMLNode, gridtag, null);
            String gridlbtag = gridtag + "lb";
            for (Map<String, Object> sbsj : sbsjList) {
                // 对单条记录Map的处理
                Element gridlbNode = xh.addElement(gridNode, gridlbtag, null);
                for (Map<String, Object> xmlField : xmlFieldList) {
                    String fname = (String) xmlField.get("fname");
                    if (fname != null && !fname.trim().equals("")) {
                        Object v = sbsj.get(fname);
                        if (v instanceof Date) { // 日期型，默认都转换为"yyyy-MM-dd"格式。如果需要其他格式，需要设置fmt。
                            String fmt = (String) xmlField.get("fmt");
                            if (StringUtils.isBlank(fmt)) {
                                fmt = "yyyy-MM-dd";
                            }
                            v = DateFormatUtils.format((Date) v, fmt);
                        } else if (v == null) { // 空值时，转换为默认值
                            String nullval = (String) xmlField.get("nullval");
                            if (StringUtils.isNotBlank(nullval)) {
                                v = nullval;
                            }
                        }
                        xh.addElement(gridlbNode, (String) xmlField.get("xmltag"), v);
                    }
                }
            }
            // 将xml报文加入List
            bwList.add(xh.toByteArray("UTF-8"));
        }
    }

    /**
     * 核销反馈	海关报关单核销数据表
     * @param paramMap
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public List<Map<String,Object>> getJljgHxbgd(Map paramMap){
        return jsxtMapper.getJljgHxbgd(paramMap);
    }

    /**
     * 表中插入历史数据反馈记录
     * @param cpcode 企业海关代码
     * @param sbid 申报id
     * @param sjbw  申报报文
     */
    public  void insertHxfk(String cpcode, long sbid, byte[] sjbw) {
        try {
            Map<String, Object> param = new HashMap<String, Object>();
            long id = commonService.nextVal(ParamUtils.TABLE_SBHISSJFK);
            param.put("id", id);
            param.put("rwid", sbid);
            param.put("bwgs", ParamUtils.BWGS_HXFK);
            param.put("sjbw", sjbw);
            param.put("clbz", "0");
            param.put("qyhgdm", cpcode);
            int rows = jljgHxMapper.insertHisSjfk(param);
            // 向待同步数据库中插入记录
            if (rows > 0) {
                commonService.insertDtbsj(id,ParamUtils.TBLX_HISSJFKTOYUN);
            }
        } catch (Exception e) {
            logger.error("海关代码={}-sbid={}-写入反馈报文出错-{}",cpcode,sbid,e);
        }
    }

    /**
     * 生成核销表 核心数据（申报额、调整额）
     * 1、 将核销申报表中实际分配率调整在0-100之间
     * 2、设置核销申报表中手册号ssyear为' '
     * 3、计算销售额、调整免抵退抵减额、调整不得免征和抵扣抵减额
     * 4、回写申报数和新的调整数
     * @param sbid 申报id
     * @param djxh 登记序号
     * @param ssyear 核销年度
     * @param hxBegin 核销起始日期
     * @param hxEnd 核销截止日期
     * @param jgmysch 加工贸易手册号
     * @param fplvSj 实际分配率
     */
    private void schxbCoreData(Long sbid,String djxh,String ssyear,Date hxBegin,Date hxEnd,String jgmysch,BigDecimal fplvSj){
        JljgHxServiceImpl proxy=(JljgHxServiceImpl) AopContext.currentProxy();
        //1、将核销申报表中实际分配率调整在0-100之间
        //2021.4.28，ygp，写数据库之前已经做了判断
        //jljgHxMapper.updateHxsbbFplv(sbid);

        //2、设置核销申报表中手册号ssyear为' '，账册号改为ssyear
        jljgHxMapper.updateHxsbbSsyear(sbid,ssyear);

        //销售额、调整免抵退抵减额、调整不得免征和抵扣抵减额
        BigDecimal rmbAmt = BigDecimal.ZERO,tzmdtdje = BigDecimal.ZERO,tzbmzdkdje = BigDecimal.ZERO;
        Map paramMap = new HashMap();
        paramMap.put("djxh",djxh);
        paramMap.put("jgmysch",jgmysch);
        paramMap.put("fplvSj",fplvSj);
        paramMap.put("hxBegin",hxBegin);
        paramMap.put("hxEnd",hxEnd);
        paramMap.put("schType",jgmysch.substring(0,1));//手册号首字母C、E、H、T (C代表手册，其他为账册)
        //3、获取销售额、调整免抵退抵减额、调整不得免征和抵扣抵减额
        Map retHxData = SnippetUtils.transformUpperCase(proxy.getJljgHxData(paramMap));
        if(retHxData != null){
            logger.info("登记序号={}-sbid={}-获取到进料加工数据为-{}",djxh,sbid,retHxData.toString());
            rmbAmt = nullToZero((BigDecimal) retHxData.get("rmblaj"));
            tzmdtdje = nullToZero((BigDecimal) retHxData.get("tzmdtdje"));
            tzbmzdkdje = nullToZero((BigDecimal) retHxData.get("tzbmzdkdje"));
        }

        // 4、回写申报数和新的调整数
        HxSbbUpdate hxSbbUpdate = new HxSbbUpdate();
        hxSbbUpdate.setSbid(sbid);
        hxSbbUpdate.setJgmysch(jgmysch);
        hxSbbUpdate.setSsyear(ssyear);
        hxSbbUpdate.setHxBegin(hxBegin);
        hxSbbUpdate.setHxEnd(hxEnd);
        hxSbbUpdate.setSchType(jgmysch.substring(0,1));
        hxSbbUpdate.setLjRmb(rmbAmt);
        hxSbbUpdate.setTzmdtdje(tzmdtdje);
        hxSbbUpdate.setTzbmzdkdje(tzbmzdkdje);
        jljgHxMapper.updateHxsbbJe(hxSbbUpdate);

        try{
            // 如果为手册的时候,核销起止日期设置为空
            if ("C".equals(jgmysch.substring(0,1)) || "c".equals(jgmysch.substring(0,1))){
                jljgHxMapper.updateBeginEndNull(hxSbbUpdate);
            }
        }catch (Exception e){
            logger.error("生成核销表，更新手册核销起始时间、截止时间为空出错-{}",e);
        }
    }

    /**
     * 获取销售额、调整免抵退抵减额、调整不得免征和抵扣抵减额
     * @param paramMap
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHXT)
    public Map getJljgHxData(Map paramMap){
        return jsxtMapper.getJljgHxData(paramMap);
    }


    /**
     * 生成8位sbno
     * @param xh  序号
     * @return 8位sbno
     */
    public static String getSbno_8(int xh){
        String sbno = sbnoDecimalFormat_8.format(xh);
        return sbno;
    }

    /**
     * 如果参数为null，返回0。否则返回BigDecimal值。
     * @param n 必须是Number值
     * @return 转换后的数值
     */
    public static BigDecimal nullToZero(Object n) {
        if(n == null) {
            return BigDecimal.ZERO;
        }
        return NumberUtil.toBigDecimal((Number)n);
    }
}
