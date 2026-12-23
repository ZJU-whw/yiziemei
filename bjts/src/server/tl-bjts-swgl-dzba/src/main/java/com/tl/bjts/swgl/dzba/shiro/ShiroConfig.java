package com.tl.bjts.swgl.dzba.shiro;

import com.tl.bjts.swgl.dzba.utils.TlConstUtil;
import com.tl.redis.shiro.TLAuthenticationFilter;
import org.apache.shiro.authc.credential.HashedCredentialsMatcher;
import org.apache.shiro.spring.web.ShiroFilterFactoryBean;
import org.apache.shiro.web.mgt.DefaultWebSecurityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

import javax.servlet.Filter;
import java.util.HashMap;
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
        realm.setName(TlConstUtil.AUTHORCACHE);
        return realm;
    }

    @Autowired
    Environment evn;

    @Bean
    public ShiroFilterFactoryBean getShiroFilterFactoryBean(DefaultWebSecurityManager securityManager) {

        ShiroFilterFactoryBean shiroFilterFactoryBean = new ShiroFilterFactoryBean();

        securityManager.setRealm(getMyRealm());
        shiroFilterFactoryBean.setSecurityManager(securityManager);

        //使用自定义的过滤器
        Map<String,Filter> filters = new HashMap<>();
        filters.put("authc",new TLAuthenticationFilter(evn.getProperty("spring.application.name")));

        shiroFilterFactoryBean.setFilters(filters);

        Map<String,String> filterChainDefinitionMap = new LinkedHashMap<>();
        filterChainDefinitionMap.put("/favicon.ico", "anon");
        filterChainDefinitionMap.put("/error", "anon");
        filterChainDefinitionMap.put("/bjts/**", "anon");
        filterChainDefinitionMap.put("/tsgz/**", "anon");
        filterChainDefinitionMap.put("/rpc/**", "anon");
        filterChainDefinitionMap.put("/static/**", "anon");
        filterChainDefinitionMap.put("/gateway.do", "anon");
        filterChainDefinitionMap.put("/**", "authc");



        shiroFilterFactoryBean.setFilterChainDefinitionMap(filterChainDefinitionMap);

        return shiroFilterFactoryBean;
    }
}