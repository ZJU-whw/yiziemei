package com.tl.bjts.fetch.data.conf;

import com.tl.bjts.fetch.data.biz.InitApp;
import com.tl.bjts.fetch.data.interceptor.BaseInterceptor;
import com.tl.common.rpc.RpcAuthInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.EnvironmentAware;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurerAdapter;

/**
 * 说明：注册过滤器
 * 作者：王兆阳
 * 日期：2017-05-22
 **/
@Configuration
public class TlWebMvcConfigurer extends WebMvcConfigurerAdapter   implements EnvironmentAware {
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

    @Override
    public void setEnvironment(Environment environment) {
        this.env = environment;
    }

    /**
     * 初始化应用
     * @return
     */
    @Bean(initMethod = "init")
    public InitApp initializeService(){
        return new InitApp();
    }
}
