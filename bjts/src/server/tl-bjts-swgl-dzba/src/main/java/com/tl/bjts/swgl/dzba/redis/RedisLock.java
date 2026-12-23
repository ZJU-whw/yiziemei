package com.tl.bjts.swgl.dzba.redis;

import java.lang.annotation.*;
import java.util.concurrent.TimeUnit;

/**
 * @描述: redis锁注解
 * @作者: likun
 * @时间: 2021/12/7 10:08
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD})
@Documented
public @interface RedisLock {
    String lockPrefix() default ""; // 锁前缀
    String lockKey() default ""; // 锁名
    long timeOut() default 5;  // 超时时间
    TimeUnit timeUnit() default TimeUnit.SECONDS;  // 超时时间单位
}
