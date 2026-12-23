package com.tl.bjts.swgl.glfw.shiro;


import com.tl.bjts.swgl.glfw.service.impl.AuthService;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.AuthenticationInfo;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;
import org.springframework.beans.factory.annotation.Autowired;


/**
 * Created by wzy on 2016-05-20.
 */
public class MyRealm extends AuthorizingRealm {


    @Autowired
    private AuthService authService;

    // 获取授权信息
    protected AuthorizationInfo doGetAuthorizationInfo( PrincipalCollection principals) {
        String username = (String)getAvailablePrincipal(principals);

        if( username != null ){
            //查询用户授权信息
            return authService.getAuthInfo(username);
        }
        return null;
    }

    // 获取认证信息
    protected AuthenticationInfo doGetAuthenticationInfo(
            AuthenticationToken authcToken) throws AuthenticationException {
        UsernamePasswordToken token = (UsernamePasswordToken) authcToken;
        // 通过表单接收的用户名
        String username = token.getUsername();

        return null;
    }

    @Override
    public void clearCachedAuthorizationInfo(PrincipalCollection principals) {
        super.clearCachedAuthorizationInfo(principals);
    }


    @Override
    public void clearCache(PrincipalCollection principals) {
        super.clearCache(principals);
    }


}
