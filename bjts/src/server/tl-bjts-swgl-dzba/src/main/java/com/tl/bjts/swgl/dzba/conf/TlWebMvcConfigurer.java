package com.tl.bjts.swgl.dzba.conf;

import com.tl.bjts.swgl.dzba.biz.InitApp;
import com.tl.bjts.swgl.dzba.interceptor.BaseInterceptor;
import com.tl.common.resolver.TLUserArgumentResolver;
import com.tl.common.rpc.RpcAuthInterceptor;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurationSupport;

import java.util.List;

/**
 * 说明：注册过滤器
 * 作者：王兆阳
 * 日期：2017-05-22
 **/
@Configuration
public class TlWebMvcConfigurer extends WebMvcConfigurationSupport {
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private Environment env;

    @Autowired
    AppProperties appProperties;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 多个拦截器组成一个拦截器链
        // addPathPatterns 用于添加拦截规则
        // excludePathPatterns 用户排除拦截
        registry.addInterceptor(new BaseInterceptor()).addPathPatterns("/**");
        registry.addInterceptor(new RpcAuthInterceptor()).addPathPatterns("/**/rpc/**");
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

    /*
    * 增加用户信息注解解析 使用@TLUser注解
    * */
    @Override
    public void addArgumentResolvers(List<HandlerMethodArgumentResolver> argumentResolvers) {
        argumentResolvers.add(new TLUserArgumentResolver());
    }
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        String servletpath = this.env.getProperty("server.servlet.context-path");
        String urlpatern= appProperties.getUrlBase();
        if(!StringUtils.isEmpty(servletpath)){
            urlpatern = urlpatern.replace(servletpath,"");
        }
        registry.addResourceHandler(urlpatern+"**").addResourceLocations("file:"+appProperties.getFileDir());

        super.addResourceHandlers(registry);
    }
}
