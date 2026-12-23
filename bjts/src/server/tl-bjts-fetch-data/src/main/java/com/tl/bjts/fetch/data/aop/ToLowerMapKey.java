package com.tl.bjts.fetch.data.aop;

import java.lang.annotation.*;

/**
 *  解决Mybaits 使用Oracle数据库查询结果用map
 *  接收时 Key均为大写
 */
@Target({ ElementType.METHOD, ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface ToLowerMapKey {
}
