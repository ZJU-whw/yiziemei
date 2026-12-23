package com.tl.bjts.fetch.data.controller;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tl.bjts.fetch.data.model.SimpleResult;
import com.tl.bjts.fetch.data.model.TLITEListInfo;
import com.tl.bjts.fetch.data.service.dzzmkj.*;
import com.tl.bjts.fetch.data.service.hisdata.HisAllDataMxService;
import com.tl.bjts.fetch.data.utils.TPGsonUtils;
import com.tl.common.rpc.TLRpcAuth;
import com.tl.common.utils.CommonUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

/**
 * 作者:     likun
 * 创建时间： 2019-09-10
 * 描述：电子证明开具服务控制器
 */
@RestController
@RequestMapping("dzzmkj")
public class DzzmkjController {
    @Autowired
    DlckzmSerivce dlckzmSerivce;

    @Autowired
    DljkzmSerivce dljkzmSerivce;

    @Autowired
    WtckhwzmSerivce wtckhwzmSerivce;

    @Autowired
    CkznxzmSerivce ckznxzmSerivce;

    @Autowired
    LljgmszmSerivce lljgmszmSerivce;

    @Autowired
    MsgjckyyzmSerivce msgjckyyzmSerivce;

    @Autowired
    CkjyymszmSerivce ckjyymszmSerivce;

    @Autowired
    TybszmSerivce tybszmSerivce;

    @Autowired
    HisAllDataMxService hisAllDataMxService;

    @RequestMapping("rpc/dlckzm/main")
//    @TLRpcAuth
    public SimpleResult dzzmkjDlckzmSelectMain(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result=dlckzmSerivce.getDetailList(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/dlckzm/sub")
//    @TLRpcAuth
    public SimpleResult dzzmkjDlckzmSelectSub(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        TLITEListInfo result=dlckzmSerivce.getDetailSubList(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/dlckzm/mainOne")
//    @TLRpcAuth
    public SimpleResult dzzmkjDlckzmSelectMainOne(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        TLITEListInfo result=dlckzmSerivce.getDetailMainOne(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/dljkzm/main")
//    @TLRpcAuth
    public SimpleResult dzzmkjDljkzmSelectMain(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result=dljkzmSerivce.getDetailList(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/dljkzm/sub")
//    @TLRpcAuth
    public SimpleResult dzzmkjDljkzmSelectSub(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        TLITEListInfo result=dljkzmSerivce.getDetailSubList(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/dljkzm/mainOne")
//    @TLRpcAuth
    public SimpleResult dzzmkjDljkzmSelectMainOne(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        TLITEListInfo result=dljkzmSerivce.getDetailMainOne(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/wtckhwzm/main")
//    @TLRpcAuth
    public SimpleResult dzzmkjWtckhwzmSelectMain(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result=wtckhwzmSerivce.getDetailList(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/wtckhwzm/sub")
//    @TLRpcAuth
    public SimpleResult dzzmkjWtckhwzmSelectSub(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        TLITEListInfo result=wtckhwzmSerivce.getDetailSubList(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/wtckhwzm/mainOne")
//    @TLRpcAuth
    public SimpleResult dzzmkjWtckhwzmSelectMainOne(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        TLITEListInfo result=wtckhwzmSerivce.getDetailMainOne(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/ckznxzm/main")
//    @TLRpcAuth
    public SimpleResult dzzmkjCkznxzmSelectMain(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result=ckznxzmSerivce.getDetailList(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/ckznxzm/sub")
//    @TLRpcAuth
    public SimpleResult dzzmkjCkznxzmSelectSub(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        TLITEListInfo result=ckznxzmSerivce.getDetailSubList(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/ckznxzm/subTotal")
//    @TLRpcAuth
    public SimpleResult dzzmkjCkznxzmSelectSubTotal(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        TLITEListInfo result=ckznxzmSerivce.getDetailSubTotal(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/ckznxzm/mainOne")
//    @TLRpcAuth
    public SimpleResult dzzmkjCkznxzmSelectMainOne(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        TLITEListInfo result=ckznxzmSerivce.getDetailMainOne(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/lljgmszm/main")
//    @TLRpcAuth
    public SimpleResult dzzmkjLljgmszmSelectMain(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result = lljgmszmSerivce.getDetailList(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/lljgmszm/sub")
//    @TLRpcAuth
    public SimpleResult dzzmkjLljgmszmSelectSub(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        TLITEListInfo result = lljgmszmSerivce.getDetailSubList(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/lljgmszm/mainOne")
//    @TLRpcAuth
    public SimpleResult dzzmkjLljgmszmSelectMainOne(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        TLITEListInfo result = lljgmszmSerivce.getDetailMainOne(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/msgjckyyzm/main")
//    @TLRpcAuth
    public SimpleResult dzzmkjMsgjckyyzmSelectMain(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result = msgjckyyzmSerivce.getDetailList(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/msgjckyyzm/sub")
//    @TLRpcAuth
    public SimpleResult dzzmkjMsgjckyyzmSelectSub(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        TLITEListInfo result = msgjckyyzmSerivce.getDetailSubList(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/msgjckyyzm/mainOne")
//    @TLRpcAuth
    public SimpleResult dzzmkjMsgjckyyzmSelectMainOne(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        TLITEListInfo result = msgjckyyzmSerivce.getDetailMainOne(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/ckjyymszm/main")
//    @TLRpcAuth
    public SimpleResult dzzmkjCkjyymszmSelectMain(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result = ckjyymszmSerivce.getDetailList(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/ckjyymszm/sub")
//    @TLRpcAuth
    public SimpleResult dzzmkjCkjyymszmSelectSub(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        TLITEListInfo result = ckjyymszmSerivce.getDetailSubList(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/ckjyymszm/mainOne")
//    @TLRpcAuth
    public SimpleResult dzzmkjCkjyymszmSelectMainOne(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        TLITEListInfo result = ckjyymszmSerivce.getDetailMainOne(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/tybszm/main")
//    @TLRpcAuth
    public SimpleResult dzzmkjTybszmSelectMain(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        hisAllDataMxService.addCpcode(pramMap);
        TLITEListInfo result = tybszmSerivce.getDetailList(pramMap);
        res.setData(result);
        return res;
    }

    @RequestMapping("rpc/tybszm/mainOne")
//    @TLRpcAuth
    public SimpleResult dzzmkjTybszmSelectMainOne(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        Map<String,Object> pramMap = tpGson.fromJson(reqStr,new TypeToken<Map<String,Object>>(){}.getType());
        TLITEListInfo result = tybszmSerivce.getDetailMainOne(pramMap);
        res.setData(result);
        return res;
    }

}
