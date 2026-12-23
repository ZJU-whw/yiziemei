package com.tl.bjts.swgl.dzba.exception;

import com.tl.bjts.swgl.dzba.model.ResultCode;
import com.tl.bjts.swgl.dzba.model.SimpleResult;
import com.tl.bjts.swgl.dzba.service.impl.CommonService;
import com.tl.common.ext.exception.TlBusinessException;
import com.tl.common.utils.SpringContextUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.authz.UnauthorizedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;


import javax.servlet.http.HttpServletRequest;
import java.io.BufferedReader;
import java.io.IOException;
import java.sql.SQLException;

/**
 * 说明：控制器增强 此处用作全局异常处理
 * 作者：王兆阳
 * 日期：2017-05-18
 **/

@ControllerAdvice
public class GlobalExceptionHandler {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    private static final String uriBjts = "/dzba/bjts/"; // 与便捷退税交互，不需要登录
    private static final String uriTsgz = "/dzba/tsgz/"; // 态势感知，不需要登录
    private static final String uriGateway = "/dzba/gateway.do"; // 登录，不需要登录

    private String getRequestBody(HttpServletRequest request) {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader reader = request.getReader()) {
            char[] buf = new char[128];
            int len;
            while ((len = reader.read(buf)) > 0) {
                sb.append(buf, 0, len);
            }
        } catch (Exception e) {
            // ignore
        }
        return sb.toString();
    }

    @ExceptionHandler(SQLException.class)
    public
    @ResponseBody
    SimpleResult  handleSQLException(HttpServletRequest request, Exception ex) {
        String body = getRequestBody(request);
        String uri = request.getRequestURI();
        String czryMc = null;
        if (StringUtils.isNotBlank(uri) && !uri.contains(uriBjts) && !uri.contains(uriTsgz) && !uri.contains(uriGateway)){
            czryMc = SpringContextUtil.getBean(CommonService.class).getCurrentUser().getCzryMc();
        }
        logger.error("Sql Error:operator={}-uri={}-param={}-errMsg={}",czryMc,uri,body,ex);
        SimpleResult rtn = new SimpleResult();
        rtn.setResultCode(ResultCode.REQ_DATA_ERROR);
        return rtn;
    }

    @ExceptionHandler(IOException.class)
    public
    @ResponseBody
    SimpleResult handleIOException( HttpServletRequest request,Exception ex){
        logger.error("Io Error:"+ex.getMessage());
        SimpleResult rtn = new SimpleResult();
        rtn.setResultCode(ResultCode.REQ_FORMAT_ERROR);
        return rtn;
    }

    @ExceptionHandler(Exception.class)
    public
    @ResponseBody
    SimpleResult handleException( HttpServletRequest request,Exception ex){
        String body = getRequestBody(request);
        String uri = request.getRequestURI();
        String czryMc = null;
        if (StringUtils.isNotBlank(uri) && !uri.contains(uriBjts) && !uri.contains(uriTsgz) && !uri.contains(uriGateway)){
            czryMc = SpringContextUtil.getBean(CommonService.class).getCurrentUser().getCzryMc();
        }
        logger.error("Sys Exception Msg:operator={}-uri={}-param={}-errMsg={}",czryMc,uri,body,ex);
        SimpleResult rtn = new SimpleResult();
        rtn.setResultCode(ResultCode.SERVICE_ERROR);
        return rtn;
    }

    @ExceptionHandler(UnauthorizedException.class)
    @ResponseBody
    public SimpleResult processUnauthorizedException( HttpServletRequest request,Exception ex) {
        logger.error("UnauthorizedException Error",ex);
        SimpleResult rtn = new SimpleResult();
        rtn.setResultCode(ResultCode.PERMISSION_DENIED);
        return rtn;
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    @ResponseBody
    public SimpleResult processUnauthorizedException(HttpServletRequest request, HttpRequestMethodNotSupportedException ex) {
        logger.error("HttpRequestMethodNotSupportedException Error",ex);
        SimpleResult rtn = new SimpleResult();
        rtn.setResultCode(ResultCode.PERMISSION_DENIED);
        return rtn;
    }

    @ExceptionHandler(BusinessException.class)
    public
    @ResponseBody
    SimpleResult handleBusinessException(HttpServletRequest request,BusinessException ex){
        String body = getRequestBody(request);
        String uri = request.getRequestURI();
        String czryMc = null;
        if (StringUtils.isNotBlank(uri) && !uri.contains(uriBjts) && !uri.contains(uriTsgz) && !uri.contains(uriGateway)){
            czryMc = SpringContextUtil.getBean(CommonService.class).getCurrentUser().getCzryMc();
        }
        logger.error("Biz Error:operator={}-uri={}-param={}-errCode={}-errMsg={}",czryMc,uri,body,ex.getCode(),ex.getMsg());
        SimpleResult rtn = new SimpleResult();
        rtn.setCode(ex.getCode());
        rtn.setMsg(ex.getMsg());
        return rtn;
    }

    @ExceptionHandler(TlBusinessException.class)
    public
    @ResponseBody
    SimpleResult handleTlBusinessException(HttpServletRequest request,TlBusinessException ex){
        String body = getRequestBody(request);
        String uri = request.getRequestURI();
        String czryMc = null;
        if (StringUtils.isNotBlank(uri) && !uri.contains(uriBjts) && !uri.contains(uriTsgz) && !uri.contains(uriGateway)){
            czryMc = SpringContextUtil.getBean(CommonService.class).getCurrentUser().getCzryMc();
        }
        logger.error("TlBusinessException Error:operator={}-uri={}-param={}-errCode={}-errMsg={}-errSubMsg",czryMc,uri,body,ex.getCode(),ex.getMsg(),ex.getSubMsg());
        SimpleResult rtn = new SimpleResult();
        rtn.setCode(ex.getCode());
        rtn.setMsg((StringUtils.isBlank(ex.getSubMsg())) ? ex.getMsg() : ex.getSubMsg());
        return rtn;
    }
}
