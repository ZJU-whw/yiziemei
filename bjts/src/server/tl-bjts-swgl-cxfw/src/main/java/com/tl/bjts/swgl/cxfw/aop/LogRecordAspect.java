package com.tl.bjts.swgl.cxfw.aop;

import com.tl.bjts.swgl.cxfw.interceptor.DzInterfaceLogInterceptor;
import com.tl.bjts.swgl.cxfw.interceptor.InterfaceLogInterceptor;
import com.tl.bjts.swgl.cxfw.model.dto.dzka.ReponseData;
import com.tl.bjts.swgl.cxfw.model.dto.tzapi.DzReponseData;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.context.annotation.Configuration;


@Aspect
@Configuration
public class LogRecordAspect {


    @Pointcut("execution(* com.tl.bjts.swgl.cxfw.controller.DzjkInterfaceController.*(..))")
    public void executeService(){}

    @Pointcut("execution(* com.tl.bjts.swgl.cxfw.controller.DzbaInterfaceController.*(..))")
    public void dzbaExecuteService(){}

    @Around("executeService()")
    public Object doAfter (ProceedingJoinPoint pjp) throws Throwable {
        Object[] args = pjp.getArgs();
        ReponseData result = (ReponseData)pjp.proceed(args);

        String name = pjp.getSignature().getName();
        if("forward".equals(name)){
            return result;
        }
        //获取controller返回值
        InterfaceLogInterceptor.responceThreadLocal.set(result);
        return result;
    }

    // 处理DzbaInterfaceController
    @Around("dzbaExecuteService()")
    public Object doDzbaAfter(ProceedingJoinPoint pjp) throws Throwable {
        Object[] args = pjp.getArgs();
        DzReponseData result = (DzReponseData) pjp.proceed(args);

        String name = pjp.getSignature().getName();
        if("forward".equals(name)){
            return result;
        }
        // 获取controller返回值
        DzInterfaceLogInterceptor.responceThreadLocal.set(result);
        return result;
    }
}
