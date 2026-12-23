package com.tl.bjts.swgl.cxfw.interceptor;


import com.google.gson.Gson;
import com.tl.bjts.swgl.cxfw.annotation.NeedAuth;
import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.model.domain.InterfaceServiceProfile;
import com.tl.bjts.swgl.cxfw.model.dto.dzka.ApiBizMsg;
import com.tl.bjts.swgl.cxfw.model.dto.dzka.DzkaResultCode;
import com.tl.bjts.swgl.cxfw.model.dto.dzka.ReponseData;
import com.tl.bjts.swgl.cxfw.service.dzka.PartnerAuthService;
import com.tl.common.utils.URIs;
import com.tl.common.utils.WhiteIpV4Validator;
import com.tl.redis.redis.RedisCacheManager;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.cache.Cache;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 说明：身份认证拦截器
 * 作用：校验客户端的身份信息
 * 作者：王兆阳
 * 日期：2018-01-10
 **/
@Component
public class AuthInterceptor extends HandlerInterceptorAdapter {
    private static Logger requestLogger = LoggerFactory.getLogger(AuthInterceptor.class);
    private final static Integer TRANSNO_EXPIRE_TIME = 20*60;//，transno的时间戳有效时间,设定为20分钟 单位：秒
    Cache TRANSNO_CACHE = RedisCacheManager.intance().getCache("auth", TRANSNO_EXPIRE_TIME);

    /**
     * 微妙值最大边界设置为9999999999999l（2286-11-21 01:46:39），超过此值，判定为纳秒
     */
    private final static Long MAX_Millis = 9999999999999L;//2286-11-21 01:46:39

    private final PartnerAuthService authService;

    @Autowired
    private AppProperties myAppConfig;

    @Autowired
    public AuthInterceptor(PartnerAuthService authService) {
        this.authService = authService;
    }

    private boolean checkTransno(Long timeStamp){
        boolean rtn = false;
        Long mills = timeStamp;
        if(MAX_Millis <= mills){
            //纳秒计算出微妙
            mills = mills / 1000000L ;
        }
        /**
         * 所传时间戳和当前时间戳的差值
         */
        Long span = Math.abs(mills - System.currentTimeMillis());
        /**
         * 若所传的时间戳与当前时间戳的差值大于TRANSNO_EXPIRE_TIME秒，则认定该时间戳无效
         */
        if(span <= TRANSNO_EXPIRE_TIME*1000){
            rtn = true;
        }
        return rtn;
    }

    public static void saveRequestAndWriteResponse(HttpServletResponse response, ReponseData responseData) {
        response.setContentType("application/json; charset=UTF-8");
        try {
            InterfaceLogInterceptor.responceThreadLocal.set(responseData);

            Gson gson = new Gson();

            String rspnr = gson.toJson(responseData, ReponseData.class);
            response.getWriter().write(rspnr);
            response.getWriter().flush();
        } catch (IOException var6) {
            requestLogger.error("服务端异常：", var6);
        }
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse
            response, Object handler) throws Exception {

        HandlerMethod handlerMethod = (HandlerMethod) handler;
        NeedAuth noNeedAuth = handlerMethod.getMethod().getAnnotation(NeedAuth.class);
        if(noNeedAuth==null){
            return super.preHandle(request, response, handler);
        }

        String host = URIs.getIp(request);

        String contentRequest = request.getParameter("content");
        contentRequest=contentRequest.replace("&quot;", "\"");

        ReponseData rtn = new ReponseData();
//        String partner = request.getParameter("appId");
//        String timestamp = request.getParameter("timestamp");
//        String sign = request.getParameter("sign");
//        String bizCode = request.getParameter("bizCode");
//        String bizId = request.getParameter("bizId");
//        String content = request.getParameter("content");


        ApiBizMsg bizMsg = new Gson().fromJson(contentRequest, ApiBizMsg.class);
        String bizCode = bizMsg.getBizCode();
        String timestamp = bizMsg.getTimestamp();
        String partner = bizMsg.getAppId();
        String bizId = bizMsg.getBizId();
        String content = bizMsg.getContent();
        String sign = bizMsg.getSign();


        /**
         * 拒绝访问
         */
        boolean deny = false;
        boolean transnoVaild;
        /**
         * 首先校验Transno是否有效
         */
        try {
            transnoVaild = checkTransno(Long.parseLong(timestamp));
        }catch (Exception e){
            requestLogger.error("{} Transno:{} 检验Transno错误：{}",partner,timestamp,e.toString());
            transnoVaild = false;
        }
        if(!transnoVaild){
            requestLogger.error("{} Transno:{} 已失效",partner,timestamp);
            rtn.setResultCode(DzkaResultCode.ACCESS_DENIED);
            saveRequestAndWriteResponse(response, rtn);
            return false;
        }

        /**
         * 用户信息进行缓存，缓存信息设置30分钟有效
         */
        InterfaceServiceProfile partnerResult = authService.getPartnerByAppid(partner);

        if (partnerResult == null) {
            requestLogger.error("{} 未开通服务", partner);
            rtn.setResultCode(DzkaResultCode.ACCESS_PERMISSION_INSUFFICIENT);
            deny = true;
        } else {

            String ipSet = partnerResult.getIpset();
            //IP白名单从数据库中读取
            if (!StringUtils.isBlank(ipSet) && !WhiteIpV4Validator.newInstance(ipSet).exists(host)) {
                requestLogger.error("{} 发起请求的客户端IP{}不在白名单{}", partner,host ,ipSet);
                rtn.setResultCode(DzkaResultCode.CLIENT_IP_INCORRECT);
                saveRequestAndWriteResponse(response, rtn);
                return false;
            }


            /**
             * 添加纳税人识别号进行有效期控制
             **/
            String isvalid = partnerResult.getYxbz();
            if("N".equals(isvalid)){
                requestLogger.error("{} 用户已失效,有效标志:{} ", partner,isvalid);
                rtn.setResultCode(DzkaResultCode.ACCESS_PERMISSION_INSUFFICIENT);
                deny = true;
            }else{
                //根据partner获取该客户的key
                //从数据库中获取
                String key = partnerResult.getAppkey();
                String hash = getSign(bizCode,bizId,content,timestamp,key);
                if (!hash.equals(sign)) {
                    requestLogger.error("用户{} 时间戳{} 签名值不一致{} {}", partner, timestamp, sign, hash);
                    rtn.setResultCode(DzkaResultCode.SIGN_ERROR);
                    deny = true;
                }
                if (TRANSNO_CACHE.get(partner + timestamp) != null) {
                    requestLogger.error("{} 时间戳{}重复使用", partner, timestamp);
                    rtn.setResultCode(DzkaResultCode.SIGN_ERROR);
                    deny = true;
                } else {
                    TRANSNO_CACHE.put(partner + timestamp, partner + timestamp);
                }
            }
        }

        if (deny) {
            saveRequestAndWriteResponse(response, rtn);
            return false;
        }
        return super.preHandle(request, response, handler);
    }

    private String getSign(String bizCode, String bizId, String content, String timestamp, String appKey) {
        StringBuffer buffer = new StringBuffer();
        buffer.append("bizCode");
        buffer.append("=");
        buffer.append(bizCode);
        buffer.append("&");
        buffer.append("bizId");
        buffer.append("=");
        buffer.append(bizId);
        buffer.append("&");
        buffer.append("content");
        buffer.append("=");
        buffer.append(content);
        buffer.append("&");
        buffer.append("timestamp");
        buffer.append("=");
        buffer.append(timestamp);
        buffer.append("&");
        buffer.append("appKey");
        buffer.append("=");
        buffer.append(appKey);
        return DigestUtils.shaHex(buffer.toString());
    }
}
