package com.tl.bjts.fetch.data.controller;

import com.github.pagehelper.Page;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tl.bjts.fetch.data.exception.BusinessException;
import com.tl.bjts.fetch.data.model.SimpleResult;
import com.tl.bjts.fetch.data.model.TLITEListInfo;
import com.tl.bjts.fetch.data.service.basedata.SimpleQueryService;
import com.tl.bjts.fetch.data.service.basedata.SptzdService;
import com.tl.bjts.fetch.data.service.hisdata.HisAllDataMxService;
import com.tl.bjts.fetch.data.service.hisdata.HisDataMxService;
import com.tl.bjts.fetch.data.service.hisdata.shxt.GcYwlcInfoHisService;
import com.tl.bjts.fetch.data.utils.SnippetUtils;
import com.tl.bjts.fetch.data.utils.TPGsonUtils;
import com.tl.common.rpc.TLRpcAuth;
import com.tl.common.utils.CommonUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 作者:      zhouxi
 * 创建时间： 2019-05-29
 * 描述：    历史明细数据查询
 */
@RestController
@RequestMapping("hisdata")
public class HisDataController {

    @Autowired
    HisDataMxService hisDataMxService;

    @Autowired
    HisAllDataMxService hisAllDataMxService;

    @Autowired
    GcYwlcInfoHisService gcYwlcInfoHisService;

    @Autowired
    SptzdService sptzdService;

    @Autowired
    SimpleQueryService simpleQueryService;

    /** 获取某一次审批结束的业务的历史明细数据
     *
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/historyMx")
    public SimpleResult getHismx(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = new Gson().fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        if (pramMap.get("sbbdm")==null
                || StringUtils.isBlank((String)pramMap.get("sbbdm"))){
            throw new BusinessException("申报表代码不能为空");
        }
       //处理申报表代码，适配企业端传递出来的sbbdm与局端的sbbdm
        processSbbdm(pramMap);
        //加入登记序号
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result= hisDataMxService.getITEList(pramMap);
        res.setData(result);
        return res;
    }

    /** 获取某一次审批结束的业务的历史明细数据
     * 备注： 统计主要用于ITE打印框架
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/historyMxStat")
    public SimpleResult getHismxStat(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = new Gson().fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        if (pramMap.get("sbbdm")==null
                || StringUtils.isBlank((String)pramMap.get("sbbdm"))){
            throw new BusinessException("申报表代码不能为空");
        }
        //处理申报表代码，适配企业端传递出来的sbbdm与局端的sbbdm
        processSbbdm(pramMap);
        //加入登记序号
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result= hisDataMxService.getITEListStat(pramMap);
        res.setData(result);
        return res;
    }

    /** 按条件获取指定企业的所有明细数据
     *
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/historyAllMx")
    public SimpleResult getHisAllmx(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = new Gson().fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        if (pramMap.get("sbbdm")==null || StringUtils.isBlank((String)pramMap.get("sbbdm"))){
            throw new BusinessException("申报表代码不能为空");
        }

        //处理申报表代码
        processSbbdm(pramMap);
        //加入登记序号
        hisAllDataMxService.addCpcode(pramMap);
        //对于按条件查询所有批次的历史数据并且有主从表的情况，fields需要合并主从的字段，allMx用于是否判断开启
        pramMap.put("allMx","Y");
        TLITEListInfo result= hisAllDataMxService.getITEList(pramMap);
        res.setData(result);
        return res;
    }

    /** 按条件获取指定企业的所有明细数据统计值
     * 备注： 统计主要用于ITE打印框架
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/historyAllMxStat")
    public SimpleResult getHisAllmxStat(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = new Gson().fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        if (pramMap.get("sbbdm")==null
                || StringUtils.isBlank((String)pramMap.get("sbbdm"))){
            throw new BusinessException("申报表代码不能为空");
        }
        processSbbdm(pramMap);
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result= hisAllDataMxService.getITEListStat(pramMap);
        res.setData(result);
        return res;
    }

    /**
     * 历史数据查询（历史库-从审核系统数据库ckts_ty_ywblxx表中获取）
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/hisSbDataFromShxt")
    public SimpleResult selectHisSbDataFromShxt(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = new Gson().fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        gcYwlcInfoHisService.repleaceLcid(pramMap);

        processSbbdm(pramMap);
        TLITEListInfo result= gcYwlcInfoHisService.selectHisSbDataFromShxt(pramMap);
        res.setData(result);
        return res;
    }

    /**
     * 从审核系统中获取申报表（即附表）
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/sbbdmFromShxt")
    public SimpleResult selectSbbdmFromShxt(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = new Gson().fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        Object sbywbDm = pramMap.get("lc_id");
        if(sbywbDm==null){
            return res;
        }
        hisAllDataMxService.addCpcode(pramMap);
        List<Map<String,String>> mapsList = gcYwlcInfoHisService.getGt3Tbls(sbywbDm.toString());
        TLITEListInfo result = gcYwlcInfoHisService.selectSbbdmFromShxt(pramMap,mapsList);
        res.setData(result);
        return res;
    }

    /**
     * 获取审批通知单
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/sptzd")
//    @TLRpcAuth
    public SimpleResult getSptzd(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Gson tpGson = TPGsonUtils.getDefaultGson();
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        pramMap.put("offset",0);
        pramMap.put("limit",1);

        processSbbdm(pramMap);
        TLITEListInfo result=sptzdService.getITEList(pramMap);
        res.setData(result);
        return res;
    }

    private void processSbbdm(Map<String,Object> pramMap){
        if(pramMap.get("sbbdm")==null){
            return;
        }
        if(!((String) pramMap.get("sbbdm")).startsWith("0")){
            pramMap.put("sbbdm","0"+pramMap.get("sbbdm"));
        }
    }

    /**
     * 生产企业委托代办退税备案与变更-根据海关代码查询代办的外综服企业信息
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/getWzfqy")
    public SimpleResult getWzfqyByQyhgdm(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = new Gson().fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        Map<String, Object> result= simpleQueryService.queryWzfqyByDjxh(pramMap);
        res.setData(SnippetUtils.transformUpperCase(result));
        return res;
    }
}
