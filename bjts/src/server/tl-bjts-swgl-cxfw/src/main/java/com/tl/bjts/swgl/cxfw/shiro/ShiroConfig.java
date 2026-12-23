package com.tl.bjts.swgl.cxfw.shiro;

import com.tl.bjts.swgl.cxfw.utils.TlConst;
import com.tl.redis.shiro.TLAuthenticationFilter;
import org.apache.shiro.authc.credential.HashedCredentialsMatcher;
import org.apache.shiro.spring.web.ShiroFilterFactoryBean;
import org.apache.shiro.web.mgt.DefaultWebSecurityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

import javax.servlet.Filter;
import java.util.LinkedHashMap;
import java.util.Map;


/**
 * 说明：${DESCRIPTION}
 * 作者：王兆阳
 * 日期：2017-06-01
 **/

@Configuration
public class ShiroConfig {


    @Bean
    public MyRealm getMyRealm() {
        MyRealm realm = new MyRealm();
        HashedCredentialsMatcher matcher = new HashedCredentialsMatcher();
        matcher.setHashAlgorithmName("md5");
        matcher.setHashIterations(2);
        realm.setCredentialsMatcher(matcher);
        realm.setName(TlConst.AUTHORCACHE);
        return realm;
    }

    @Autowired
    Environment evn;

    @Bean
    public ShiroFilterFactoryBean getShiroFilterFactoryBean(DefaultWebSecurityManager securityManager) {

        ShiroFilterFactoryBean shiroFilterFactoryBean = new ShiroFilterFactoryBean();

        securityManager.setRealm(getMyRealm());
        shiroFilterFactoryBean.setSecurityManager(securityManager);
        // shiroFilterFactoryBean.setLoginUrl("/login");
        //使用自定义的过滤器
        Map<String,Filter> filters = new LinkedHashMap<>();
        filters.put("authc",new TLAuthenticationFilter(evn.getProperty("spring.application.name")));

        shiroFilterFactoryBean.setFilters(filters);

        // 说明：必须使用 LinkedHashMap，保证过滤规则按书写顺序匹配，/** 放最后
        Map<String, String> filterChainDefinitionMap = new LinkedHashMap<>();
        filterChainDefinitionMap.put("/favicon.ico", "anon");
        filterChainDefinitionMap.put("/error", "anon");
        filterChainDefinitionMap.put("/interface.do","anon");
        filterChainDefinitionMap.put("/apiService.do","anon");
        // 业务员备案企业端 RPC 入口：数据交换服务系统对系统调用，无登录态，放行
        filterChainDefinitionMap.put("/bjts/rpc/**","anon");
        filterChainDefinitionMap.put("/**", "authc");

        shiroFilterFactoryBean.setFilterChainDefinitionMap(filterChainDefinitionMap);

        return shiroFilterFactoryBean;
    }
}