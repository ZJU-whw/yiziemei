package com.tl.bjts.swgl.cxfw.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 说明：操作留痕注解
 * 说明：标注在 Controller 方法上，由 OpLogAspect 拦截，记录操作人、操作条件、导出列与条数
 * 说明：写操作（确认、回退、受理、驳回）的变更痕迹由业务变更历史表承载，本注解只用于查询与导出
 * 作者：Mamf
 * 日期：2026-11-11
 */
@Documented
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface OpLog {

    /**
     * 业务模块标识
     */
    String module();

    /**
     * 操作类型：1 查询 / 2 导出
     */
    int type() default 1;

    /**
     * 操作描述
     */
    String desc() default "";

    /**
     * 是否记录查询条件（查询与导出建议开启）
     */
    boolean saveCondition() default false;

    /**
     * 是否记录数据条数
     */
    boolean saveCount() default false;

    /**
     * 是否记录导出列（导出接口建议开启）
     */
    boolean saveExportCols() default false;
}
