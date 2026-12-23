package com.tl.bjts.fetch.data.controller;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tl.bjts.fetch.data.model.SimpleResult;
import com.tl.bjts.fetch.data.model.jdgl.dto.DzzmkjDto;
import com.tl.bjts.fetch.data.model.jdgl.dto.SbCancelDto;
import com.tl.bjts.fetch.data.service.jdgl.DzzmkjLogService;
import com.tl.bjts.fetch.data.service.jdgl.impl.SbCancelServiceImpl;
import com.tl.bjts.fetch.data.utils.TPGsonUtils;
import com.tl.common.utils.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.servlet.http.HttpServletRequest;

/**
 * 说明：局端管理（2.0）控制器
 * 作者：李坤
 * 时间：1/20/20
 */
@RestController
@RequestMapping("jdgl")
public class JdglController {
    private  final Logger logger = LoggerFactory.getLogger(JdglController.class);

    @Autowired
    DzzmkjLogService dzzmkjLogService;

    @Autowired
    SbCancelServiceImpl sbCancelService;

    /**
     * 电子证明开具日志处理
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/dzzmkj/logs")
    //@TLRpcAuth
    public SimpleResult dealDzzmkjLogCommon(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        DzzmkjDto dto = tpGson.fromJson(reqStr,new TypeToken<DzzmkjDto>(){}.getType());
        dzzmkjLogService.dealLog(dto);
        return res;
    }

    /**
     * 撤单管理-生成撤单主线表数据
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("rpc/cancel/add")
//    @TLRpcAuth
    public SimpleResult addFgSbCancel(HttpServletRequest request)throws Exception{
        SimpleResult res=new SimpleResult();
        Gson tpGson = TPGsonUtils.getDefaultGson();
        String reqStr = CommonUtils.readStreamString(request.getInputStream());
        SbCancelDto dto = tpGson.fromJson(reqStr,new TypeToken<SbCancelDto>(){}.getType());
        sbCancelService.dealSbCancel(dto);
        return res;
    }
}
