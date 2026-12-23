package com.tl.bjts.swgl.cxfw.interceptor;


import com.google.gson.Gson;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.dto.dzka.ApiBizMsg;
import com.tl.bjts.swgl.cxfw.model.dto.dzka.DzkaResultCode;
import com.tl.bjts.swgl.cxfw.model.dto.dzka.ReponseData;
import com.tl.bjts.swgl.cxfw.service.InterfaceLogService;
import com.tl.common.ext.utils.GsonUtils;
import com.tl.common.utils.URIs;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Date;

/**
 * 说明：记录日志
 * 作者：mamf
 * 日期：2025-10-11
 **/

@Component
public class InterfaceLogInterceptor extends HandlerInterceptorAdapter {

    private static final Logger LOGGER = LoggerFactory.getLogger(InterfaceLogInterceptor.class);

    public static final ThreadLocal<ReponseData> responceThreadLocal = new ThreadLocal<>();  //记录返回结果的线程变量

    public static final ThreadLocal<ApiBizMsg> msgThreadLocal = new ThreadLocal<>();

    private final ThreadLocal<Long> startTime = new ThreadLocal<>();   //记录时间的线程变量

    private final InterfaceLogService logService;


    @Autowired
    public InterfaceLogInterceptor(InterfaceLogService logService) {
        this.logService = logService;
    }

    //插入请求的记录
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        ReponseData retData = new ReponseData();

        String host = URIs.getIp(request);

        String contentRequest = request.getParameter("content");

        LOGGER.info("【请求参数】:"+contentRequest);
        contentRequest=contentRequest.replace("&quot;", "\"");
        ApiBizMsg bizMsg = new Gson().fromJson(contentRequest, ApiBizMsg.class);
        String bizCode = bizMsg.getBizCode();
        String timestamp = bizMsg.getTimestamp();
        String appId = bizMsg.getAppId();
        String bizId = bizMsg.getBizId();
        String content = bizMsg.getContent();
        String sign = bizMsg.getSign();

        boolean isReturn =false;
        try {
            //开始时间
            startTime.set(System.currentTimeMillis());

            if (StringUtils.isBlank(appId)) {
                retData.setResultCode(DzkaResultCode.APP_ID_EMPTY);
                isReturn =true;
            }else if(StringUtils.isBlank(bizCode)) {
                retData.setResultCode(DzkaResultCode.BIZ_CODE_EMPTY);
                isReturn =true;
            }else if(StringUtils.isBlank(bizId)) {
                retData.setResultCode(DzkaResultCode.BIZ_ID_EMPTY);
                isReturn =true;
            }else if(StringUtils.isBlank(content)) {
                retData.setResultCode(DzkaResultCode.CONTENT_EMPTY);
                isReturn =true;
            }else if(StringUtils.isBlank(timestamp)) {
                retData.setResultCode(DzkaResultCode.TIMESTAMP_EMPTY);
                isReturn =true;
            }else if(StringUtils.isBlank(sign)) {
                retData.setResultCode(DzkaResultCode.SIGN_EMPTY);
                isReturn =true;
            }
            if (isReturn) {
                AuthInterceptor.saveRequestAndWriteResponse(response, retData);
                startTime.remove();
                return false;
            }

            if (bizId.length() > 50) {
                throw new BusinessException("BizId长度最大为50位");
            }
            if(!NumberUtils.isDigits(timestamp)){
                throw new BusinessException("timestamp格式不正确");
            }

            responceThreadLocal.set(retData);
            ApiBizMsg apiBizMsg = genApiBizMsg(appId,bizCode,content,bizId,sign,timestamp,host);

            logService.saveSendLog(new Date(),apiBizMsg,null);

            if (logService.exits(appId, bizId)) {
                throw new BusinessException("请求流水号已被使用，请检查");
            }
        } catch (BusinessException e) {
            LOGGER.warn("AppId:{} BizCode:{},BizId:{},请求失败,{}-{}", appId, bizCode,bizId, e.getCode(), e.getMsg());
            retData.setUndefineResultMessage(e.getMsg());
            isReturn =true;
        }catch (Exception e) {
            LOGGER.error("AppId:{} BizCode:{},BizId:{},请求失败:", appId, bizCode, bizId,e);
            retData.setUndefineResultMessage("接口调用处理异常");
            isReturn =true;
        }

        if (isReturn) {
            AuthInterceptor.saveRequestAndWriteResponse(response, retData);
            responceThreadLocal.remove();
            msgThreadLocal.remove();
            startTime.remove();
            return false;
        }

        return super.preHandle(request, response, handler);
    }


    @Override
    public void afterCompletion(
            HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex){

        ApiBizMsg apiBizMsg = msgThreadLocal.get();

        ReponseData tlResponce = responceThreadLocal.get();
        String respBodyStr = GsonUtils.getDefaultGson().toJson(tlResponce);

        LOGGER.info("【响应报文】：{}",respBodyStr);
        logService.updateLogResponseDate(apiBizMsg.getBizId(),respBodyStr,tlResponce.getStatus(),new Date());
        Long starttime = startTime.get();
        msgThreadLocal.remove();
        responceThreadLocal.remove();
        startTime.remove();
        LOGGER.info("AppId:{} BizCode:{} 请求结束共花费：{}ms", apiBizMsg.getAppId(), apiBizMsg.getBizCode(), System.currentTimeMillis() - starttime);
    }


    private ApiBizMsg genApiBizMsg(String appId, String bizCode, String content, String bizId, String sign, String timestamp, String host) {
        ApiBizMsg apiBizMsg = new ApiBizMsg();
        apiBizMsg.setAppId(appId);
        apiBizMsg.setBizCode(bizCode);
        apiBizMsg.setReqtime(new Date());
        apiBizMsg.setBizId(bizId);
        apiBizMsg.setSign(sign);
        apiBizMsg.setTimestamp(timestamp);
        apiBizMsg.setClientIp(host);

        //Base64 解码 → UTF-8 字符串
        byte[] jsonBytes = Base64.getDecoder().decode(content);
        content = new String(jsonBytes, StandardCharsets.UTF_8);
        apiBizMsg.setContent(content);

        msgThreadLocal.set(apiBizMsg);
        return apiBizMsg;
    }
}
