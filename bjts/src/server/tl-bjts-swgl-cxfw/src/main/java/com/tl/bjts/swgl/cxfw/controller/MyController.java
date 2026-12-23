package com.tl.bjts.swgl.cxfw.controller;

import com.tl.bjts.swgl.cxfw.model.SimpleResult;
import com.tl.bjts.swgl.cxfw.utils.TlConst;
import org.apache.shiro.authz.annotation.RequiresRoles;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-12-11
 * 描述：
 */
@RestController
public class MyController {


    @PostMapping("test/hello")
    @RequiresRoles(TlConst.ADMIN)
    public SimpleResult addRole(HttpServletRequest request) throws Exception{

        return new SimpleResult();
    }
}
