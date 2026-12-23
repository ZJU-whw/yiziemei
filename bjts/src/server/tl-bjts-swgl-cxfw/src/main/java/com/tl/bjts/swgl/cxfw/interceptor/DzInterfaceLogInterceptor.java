package com.tl.bjts.swgl.cxfw.interceptor;


import com.google.gson.Gson;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.dto.dzka.ApiBizMsg;
import com.tl.bjts.swgl.cxfw.model.dto.dzka.DzkaResultCode;
import com.tl.bjts.swgl.cxfw.model.dto.tzapi.DzReponseData;
import com.tl.bjts.swgl.cxfw.service.InterfaceLogService;
import com.tl.common.ext.utils.AnnoUtil;
import com.tl.common.ext.utils.GsonUtils;
import com.tl.common.utils.CommonUtils;
import com.tl.common.utils.URIs;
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
 * @author: Mamf
 * @date: 2026-01-08
 * @description: 记录日志接口拦截器
 */
@Component
public class DzInterfaceLogInterceptor extends HandlerInterceptorAdapter {

    private static final Logger LOGGER = LoggerFactory.getLogger(DzInterfaceLogInterceptor.class);

    /**
     * 记录返回结果的线程变量
     */
    public static final ThreadLocal<DzReponseData> responceThreadLocal = new ThreadLocal<>();

    public static final ThreadLocal<ApiBizMsg> msgThreadLocal = new ThreadLocal<>();

    /**
     * 记录时间的线程变量
     */
    private final ThreadLocal<Long> startTime = new ThreadLocal<>();

    private final InterfaceLogService logService;


    @Autowired
    public DzInterfaceLogInterceptor(InterfaceLogService logService) {
        this.logService = logService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        boolean isReturn =false;

        DzReponseData retData = new DzReponseData();
        String host = URIs.getIp(request);


        ApiBizMsg bizMsg=null;
        try {
            //开始时间
            startTime.set(System.currentTimeMillis());

            String reqStr = CommonUtils.readStreamString(request.getInputStream());
            LOGGER.info("【请求参数】:"+reqStr);
            try {
                bizMsg = new Gson().fromJson(reqStr, ApiBizMsg.class);
                AnnoUtil.checkParam(bizMsg);
                if(!NumberUtils.isDigits(bizMsg.getTimestamp())){
                    throw new BusinessException("timestamp格式不正确");
                }
            } catch (Exception e) {
                LOGGER.info("请求参数错误："+e.getMessage());
                retData.setResultCode(DzkaResultCode.APP_PARAM_EMPTY);
                isReturn =true;
            }

            if (isReturn) {
                DzAuthInterceptor.saveRequestAndWriteResponse(response, retData);
                startTime.remove();
                return false;
            }


            responceThreadLocal.set(retData);
            ApiBizMsg apiBizMsg = genApiBizMsg(bizMsg.getAppId(),bizMsg.getBizCode(),bizMsg.getContent(),
                    bizMsg.getBizId(),bizMsg.getSign(),bizMsg.getTimestamp(),host);

            logService.saveSendLog(new Date(),apiBizMsg,null);

            if (logService.exits(bizMsg.getAppId(), bizMsg.getBizId())) {
                throw new BusinessException("请求流水号已被使用，请检查");
            }

        } catch (BusinessException e) {
            LOGGER.warn("AppId:{} BizCode:{},BizId:{},请求失败,{}-{}", bizMsg.getAppId(), bizMsg.getBizCode(),bizMsg.getBizId(), e.getCode(), e.getMsg());
            retData.setUndefineResultMessage(e.getMsg());
            isReturn =true;
        }catch (Exception e) {
            LOGGER.error("AppId:{} BizCode:{},BizId:{},请求失败:", bizMsg.getAppId(), bizMsg.getBizCode(),bizMsg.getBizId(),e);
            retData.setUndefineResultMessage("接口调用处理异常");
            isReturn =true;
        }

        if (isReturn) {
            DzAuthInterceptor.saveRequestAndWriteResponse(response, retData);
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

        DzReponseData tlResponce = responceThreadLocal.get();
        String respBodyStr = GsonUtils.getDefaultGson().toJson(tlResponce);

        // 日志截取前200字符
        String respBodyLog = respBodyStr;
        if (respBodyLog != null && respBodyLog.length() > 200) {
            respBodyLog = respBodyLog.substring(0, 200) + "...";
        }
        LOGGER.info("【响应报文】：{}", respBodyLog);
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

        apiBizMsg.setBase64Content(content);

        //Base64 解码 → UTF-8 字符串
        byte[] jsonBytes = Base64.getDecoder().decode(content);
        content = new String(jsonBytes, StandardCharsets.UTF_8);
        apiBizMsg.setContent(content);

        msgThreadLocal.set(apiBizMsg);

        return apiBizMsg;
    }
}
