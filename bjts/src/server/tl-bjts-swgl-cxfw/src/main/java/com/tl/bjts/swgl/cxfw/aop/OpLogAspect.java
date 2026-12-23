package com.tl.bjts.swgl.cxfw.aop;

import java.util.Date;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.tl.bjts.swgl.cxfw.annotation.OpLog;
import com.tl.bjts.swgl.cxfw.biz.OpLogContext;
import com.tl.bjts.swgl.cxfw.model.domain.SysUser;
import com.tl.bjts.swgl.cxfw.model.dto.common.OpLogDTO;
import com.tl.bjts.swgl.cxfw.service.OpLogService;
import com.tl.bjts.swgl.cxfw.service.impl.CommonService;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;

/**
 * 说明：操作留痕切面
 * 说明：拦截标注了 @OpLog 的查询与导出方法，记录操作人、查询条件、条数与导出列
 * 说明：留痕写入失败只记录日志，不影响业务正常返回
 * 作者：Mamf
 * 日期：2026-11-11
 */
@Aspect
@Configuration
public class OpLogAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(OpLogAspect.class);

    @Resource
    private OpLogService opLogService;

    @Resource
    private CommonService commonService;

    @Around("@annotation(opLog)")
    public Object doAround(ProceedingJoinPoint pjp, OpLog opLog) throws Throwable {
        long start = System.currentTimeMillis();
        OpLogDTO dto = OpLogContext.create();
        dto.setModule(opLog.module());
        dto.setOptype(String.valueOf(opLog.type()));
        dto.setOpDesc(opLog.desc());
        fillRequestInfo(dto);
        fillUserInfo(dto);
        try {
            Object result = pjp.proceed();
            dto.setResultFlag("1");
            return result;
        } catch (Throwable e) {
            dto.setResultFlag("0");
            dto.setErrMsg(getErrorMsg(e));
            throw e;
        } finally {
            try {
                dto.setStartTime(new Date(start));
                dto.setEndTime(new Date());
                dto.setCostMs(System.currentTimeMillis() - start);
                opLogService.save(dto);
            } catch (Exception e) {
                LOGGER.error("操作留痕写入失败，module={}", opLog.module(), e);
            } finally {
                OpLogContext.clear();
            }
        }
    }

    /**
     * 补充请求地址与客户端 IP
     */
    private void fillRequestInfo(OpLogDTO dto) {
        ServletRequestAttributes attributes =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) {
            return;
        }
        HttpServletRequest request = attributes.getRequest();
        dto.setOpUri(request.getRequestURI());
        dto.setIpAddr(getIpAddr(request));
    }

    /**
     * 补充操作人信息
     */
    private void fillUserInfo(OpLogDTO dto) {
        try {
            SysUser user = commonService.getCurrentUser();
            if (user != null) {
                dto.setCzryDm(user.getCzryDm());
                dto.setCzryMc(user.getCzryMc());
                dto.setSwjgDm(user.getSwjgDm());
            }
        } catch (Exception e) {
            LOGGER.warn("获取当前操作员失败，操作留痕将缺少操作人信息", e);
        }
    }

    /**
     * 取异常信息，非 Exception 类型时取异常自身描述
     */
    private String getErrorMsg(Throwable e) {
        if (e instanceof Exception) {
            return TlUtils.getErrorMsg((Exception) e);
        }
        return e == null ? "" : String.valueOf(e.getMessage());
    }

    /**
     * 取客户端 IP，优先取代理头
     */
    private String getIpAddr(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip != null && !ip.isEmpty() && !"unknown".equalsIgnoreCase(ip)) {
            int idx = ip.indexOf(",");
            return idx > 0 ? ip.substring(0, idx) : ip;
        }
        ip = request.getHeader("X-Real-IP");
        if (ip != null && !ip.isEmpty() && !"unknown".equalsIgnoreCase(ip)) {
            return ip;
        }
        return request.getRemoteAddr();
    }
}
