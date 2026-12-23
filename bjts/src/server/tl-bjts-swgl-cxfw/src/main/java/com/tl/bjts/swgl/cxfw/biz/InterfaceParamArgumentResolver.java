package com.tl.bjts.swgl.cxfw.biz;

import com.tl.bjts.swgl.cxfw.annotation.InterfaceParam;
import com.tl.bjts.swgl.cxfw.interceptor.DzInterfaceLogInterceptor;
import com.tl.bjts.swgl.cxfw.interceptor.InterfaceLogInterceptor;
import com.tl.bjts.swgl.cxfw.model.dto.dzka.ApiBizMsg;
import org.springframework.core.MethodParameter;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;


public class InterfaceParamArgumentResolver implements HandlerMethodArgumentResolver {

    @Override
    public boolean supportsParameter(MethodParameter methodParameter) {
        return methodParameter.hasParameterAnnotation(InterfaceParam.class);
    }

    @Override
    public Object resolveArgument(MethodParameter methodParameter, ModelAndViewContainer modelAndViewContainer, NativeWebRequest nativeWebRequest, WebDataBinderFactory webDataBinderFactory) throws Exception {
        //返回业务数据
        ApiBizMsg apiBizMsg = InterfaceLogInterceptor.msgThreadLocal.get();
        if(apiBizMsg==null){
            apiBizMsg =  DzInterfaceLogInterceptor.msgThreadLocal.get();
        }
        return apiBizMsg;
    }
}
