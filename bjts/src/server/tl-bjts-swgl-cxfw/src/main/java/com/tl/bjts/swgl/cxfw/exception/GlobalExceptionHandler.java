package com.tl.bjts.swgl.cxfw.exception;


import com.tl.bjts.swgl.cxfw.interceptor.InterfaceLogInterceptor;
import com.tl.bjts.swgl.cxfw.model.ResultCode;
import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.model.dto.dzka.ReponseData;
import com.tl.common.ext.exception.TlBusinessException;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.authz.UnauthorizedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;


import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.sql.SQLException;

/**
 * 说明：控制器增强 此处用作全局异常处理
 * 作者：王兆阳
 * 日期：2017-05-18
 **/

@ControllerAdvice
public class GlobalExceptionHandler {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @ExceptionHandler(SQLException.class)
    public
    @ResponseBody
    SimpleResult  handleSQLException(HttpServletRequest request, Exception ex) {
        logger.error("Sql Error:"+ex.getMessage());
        SimpleResult rtn = new SimpleResult();
        rtn.setResultCode(ResultCode.REQ_DATA_ERROR);
        return rtn;
    }

    @ExceptionHandler(IOException.class)
    public
    @ResponseBody
    SimpleResult handleIOException( Exception ex){
        logger.error("Io Error:"+ex.getMessage());
        SimpleResult rtn = new SimpleResult();
        rtn.setResultCode(ResultCode.REQ_FORMAT_ERROR);
        return rtn;
    }

    @ExceptionHandler(Exception.class)
    public
    @ResponseBody
    SimpleResult handleException( Exception ex){
        logger.error("Sys Exception Msg:"+ex.getMessage(),ex);
        SimpleResult rtn = new SimpleResult();
        rtn.setResultCode(ResultCode.SERVICE_ERROR);
        ReponseData reponseData = new ReponseData();
        reponseData.setUndefineResultMessage("接口调用异常");
        InterfaceLogInterceptor.responceThreadLocal.set(reponseData);
        return rtn;
    }

    @ExceptionHandler(UnauthorizedException.class)
    @ResponseBody
    public SimpleResult processUnauthorizedException( Exception ex) {
        logger.error("UnauthorizedException Error",ex);
        SimpleResult rtn = new SimpleResult();
        rtn.setResultCode(ResultCode.PERMISSION_DENIED);
        return rtn;
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    @ResponseBody
    public SimpleResult processUnauthorizedException( HttpRequestMethodNotSupportedException ex) {
        SimpleResult rtn = new SimpleResult();
        rtn.setResultCode(ResultCode.PERMISSION_DENIED);
        return rtn;
    }

    //Add your exception handler
    @ExceptionHandler(BusinessException.class)
    public
    @ResponseBody
    SimpleResult handleBusinessException(BusinessException ex){
        logger.info("Biz info Msg",ex);
        SimpleResult rtn = new SimpleResult();
        rtn.setCode(ex.getCode());
        rtn.setMsg(ex.getMsg());
        return rtn;
    }

    @ExceptionHandler(TlBusinessException.class)
    public
    @ResponseBody
    SimpleResult handleTlBusinessException(TlBusinessException ex){
        logger.info("Biz info Msg",ex);
        SimpleResult rtn = new SimpleResult();
        rtn.setCode(ex.getCode());
        rtn.setMsg(StringUtils.isBlank(ex.getSubMsg()) ? ex.getMsg() : ex.getSubMsg());
        return rtn;
    }

}
