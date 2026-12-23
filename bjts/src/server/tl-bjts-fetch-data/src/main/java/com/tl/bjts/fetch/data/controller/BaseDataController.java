package com.tl.bjts.fetch.data.controller;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tl.bjts.fetch.data.model.SimpleResult;
import com.tl.bjts.fetch.data.model.TLITEListInfo;
import com.tl.bjts.fetch.data.service.basedata.*;
import com.tl.bjts.fetch.data.service.hisdata.HisAllDataMxService;
import com.tl.bjts.fetch.data.utils.TPGsonUtils;
import com.tl.common.rpc.TLRpcAuth;
import com.tl.common.utils.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-05-23
 * 描述：基础数据-税务数据下
 */
@RestController
@RequestMapping("basedata")
public class  BaseDataController {

    private Logger logger = LoggerFactory.getLogger(this.getClass());


    @Autowired
    TsBgdService tsBgdService;

    @Autowired
    TsSpService tsSpService;

    @Autowired
    TsFpService tsFpService;

    @Autowired
    TsHgjksService tsHgjksService;
    @Autowired
    TsDlzmService tsDlzmService;



    @Autowired
    TsthsSerivce tsthsSerivce;

    @Autowired
    HisAllDataMxService hisAllDataMxService;

    @Autowired
    SimpleQueryService simpleQueryService;

    /**
     * 未退税报关单查询
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/tsbgd")
//    @TLRpcAuth
    public SimpleResult getTsBgd(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Gson tpGson = TPGsonUtils.getDefaultGson();
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result=tsBgdService.getITEList(pramMap);
        res.setData(result);
        return res;
    }

    /**
     * 未退税代理证明
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/tsdlzm")
//    @TLRpcAuth
    public SimpleResult getTsDlzm(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Gson tpGson = TPGsonUtils.getDefaultGson();
        Map<String,Object> pramMap =tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result=tsDlzmService.getITEList(pramMap);
        res.setData(result);
        return res;
    }

    /**
     * 未退税发票电子信息
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/tsfp")
//    @TLRpcAuth
    public SimpleResult getTsfp(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Gson tpGson = TPGsonUtils.getDefaultGson();
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result=tsFpService.getITEList(pramMap);
        res.setData(result);
        return res;
    }

    /**
     * 未退税税票电子信息
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/tssp")
//    @TLRpcAuth
    public SimpleResult getTssp(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Gson tpGson = TPGsonUtils.getDefaultGson();
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result=tsSpService.getITEList(pramMap);
        res.setData(result);
        return res;
    }

    /**
     * 未退税海关进口缴款书
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/tshgjks")
//    @TLRpcAuth
    public SimpleResult getTshgjks(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Gson tpGson = TPGsonUtils.getDefaultGson();
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result=tsHgjksService.getITEList(pramMap);
        res.setData(result);
        return res;
    }

    /**
     *退税退还书
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/tsths")
//    @TLRpcAuth
    public SimpleResult getTsths(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Gson tpGson = TPGsonUtils.getDefaultGson();
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result=tsthsSerivce.getITEList(pramMap);
        res.setData(result);
        return res;
    }


    @RequestMapping("rpc/tsthsdetail")
//    @TLRpcAuth
    public SimpleResult getTsthsdetail(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result=tsthsSerivce.getDetailList(pramMap);
        res.setData(result);
        return res;
    }


    /**
     * 卷烟计划查询
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/jyjhcx")
//    @TLRpcAuth
    public SimpleResult getJyjhcx(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result=simpleQueryService.getJyjhDetailList(pramMap);
        res.setData(result);
        return res;
    }

    /**
     * 进料加工手册号
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/jljgsc")
//    @TLRpcAuth
    public SimpleResult getJljgsc(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result=simpleQueryService.getJljgscDetailList(pramMap);
        res.setData(result);
        return res;
    }


    /**
     * 进料加工账册查询
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/jljgzc")
//    @TLRpcAuth
    public SimpleResult getJljgzc(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result=simpleQueryService.getJljgzcDetailList(pramMap);
        res.setData(result);
        return res;
    }


    /**
     * 生产企业委托代办退税备案结果查询
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/scqyba")
//    @TLRpcAuth
    public SimpleResult queryScqybaList(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Gson tpGson = TPGsonUtils.getDefaultGson();
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result=simpleQueryService.queryScqybaList(pramMap);
        res.setData(result);
        return res;
    }


    /**
     * 外贸企业代办退税备案结果查询
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/zfqyba")
//    @TLRpcAuth
    public SimpleResult queryZfqybaList(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Gson tpGson = TPGsonUtils.getDefaultGson();
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result=simpleQueryService.queryZfqybaList(pramMap);
        res.setData(result);
        return res;
    }

    /**
     * 免抵退税申报汇总表及对审情况历史查询
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/scmdthzbDsqk")
    public SimpleResult queryScmdthzbDsqkList(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Gson tpGson = TPGsonUtils.getDefaultGson();
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result=simpleQueryService.queryScmdthzbDsqkList(pramMap);
        res.setData(result);
        return res;
    }
}
