package com.tl.bjts.swgl.cxfw.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 说明：${DESCRIPTION}
 * 作者：王兆阳
 * 日期：2017-08-16
 **/
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface NeedAuth {
    String[] value() default {};
}
