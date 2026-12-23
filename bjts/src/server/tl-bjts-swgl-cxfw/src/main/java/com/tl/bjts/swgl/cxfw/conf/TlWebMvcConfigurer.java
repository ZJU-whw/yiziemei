package com.tl.bjts.swgl.cxfw.conf;

import com.tl.bjts.swgl.cxfw.biz.InitApp;
import com.tl.bjts.swgl.cxfw.biz.InterfaceParamArgumentResolver;
import com.tl.bjts.swgl.cxfw.biz.TLParamArgumentResolver;
import com.tl.bjts.swgl.cxfw.interceptor.*;

import com.tl.common.rpc.RpcAuthInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurationSupport;

import java.util.List;

/**
 * 说明：注册过滤器
 * 作者：王兆阳
 * 日期：2017-05-22
 **/
@Configuration
public class TlWebMvcConfigurer extends WebMvcConfigurationSupport {

    @Autowired
    private RecordInterceptor recordInterceptor;

    @Autowired
    private AuthInterceptor authInterceptor;

    @Autowired
    private InterfaceLogInterceptor interfaceLogInterceptor;

    @Autowired
    private DzAuthInterceptor dzAuthInterceptor;

    @Autowired
    private DzInterfaceLogInterceptor dzInterfaceLogInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 多个拦截器组成一个拦截器链
        // addPathPatterns 用于添加拦截规则
        // excludePathPatterns 用户排除拦截
        registry.addInterceptor(new BaseInterceptor()).addPathPatterns("/**");
        registry.addInterceptor(interfaceLogInterceptor).addPathPatterns("/interface.do");
        registry.addInterceptor(authInterceptor).addPathPatterns("/interface.do");
        registry.addInterceptor(dzInterfaceLogInterceptor).addPathPatterns("/apiService.do");
        registry.addInterceptor(dzAuthInterceptor).addPathPatterns("/apiService.do");
        registry.addInterceptor(new RpcAuthInterceptor()).addPathPatterns("/**/rpc/**");
        registry.addInterceptor(recordInterceptor).addPathPatterns("/**/export/**");
        super.addInterceptors(registry);
    }
    /**
     * 初始化应用
     * @return
     */
    @Bean(initMethod = "init")
    public InitApp initializeService(){
        return new InitApp();
    }

     @Override
    public void addArgumentResolvers(List<HandlerMethodArgumentResolver> argumentResolvers) {
        argumentResolvers.add(new TLParamArgumentResolver());
        argumentResolvers.add(new InterfaceParamArgumentResolver());
    }

    /*@Override
    public void configureMessageConverters(List<HttpMessageConverter<?>> converters) {
        //在json转换之前先进行string转换
        converters.add(new StringHttpMessageConverter());
        //添加json转换
        MappingJackson2HttpMessageConverter jackson2HttpMessageConverter = new MappingJackson2HttpMessageConverter();
        jackson2HttpMessageConverter.setObjectMapper(new TlJsonMapper());
        converters.add(jackson2HttpMessageConverter);
        //5、追加默认转换器
        super.addDefaultHttpMessageConverters(converters);
    }*/

}
