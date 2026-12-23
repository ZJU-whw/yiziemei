package com.tl.bjts.fetch.data.service;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-05-22
 * 描述：
 */
public class MyInvocationHandler implements InvocationHandler{
    private Object target;

    public MyInvocationHandler(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        return method.invoke(target,args);
    }

}
