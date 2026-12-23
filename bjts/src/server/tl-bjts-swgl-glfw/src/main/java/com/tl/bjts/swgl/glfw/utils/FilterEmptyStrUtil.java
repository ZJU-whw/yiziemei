package com.tl.bjts.swgl.glfw.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * 对于列表查询，前端传参，会把未输入的查询条件以空字符串的形式传递给后端，
 * 后端使用mybatis-plus进行查询时，会把空字符串作为where条件，导致查询结果不正确，
 * 因此，此工具类可以重置String类型的参数字段，将空字符串转为null
 * @param <T>
 */
public class FilterEmptyStrUtil<T> {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    public T changeEmptyStr2Null(T t){
        //获取处理类的所有属性
        Class<?> c = t.getClass();
        Field[] fields = c.getDeclaredFields();
        try{
            for(Field field : fields){
                //判断是否为String类型
                if(!field.getGenericType().toString().equals("class java.lang.String")){
                    continue;
                }
                //获取get方法
                Method getMethod = c.getMethod("get"+field.getName()
                        .substring(0,1).toUpperCase()
                        +field.getName().substring(1));
                //如果当前属性值为空字符串，则将其置为null
                if(null != getMethod.invoke(t) && "".equals(getMethod.invoke(t))){
                    setValue(t,c,field.getName(),field.getType());
                }
            }
        }catch (Exception e){
            logger.error("过滤空字符串失败：" + e.getMessage());
            e.printStackTrace();
        }
        return t;
    }

    /**
     * 将属性值设置为null
     * @param obj
     * @param clazz
     * @param filedName
     * @param typeClass
     */
    public static void setValue(Object obj,Class<?> clazz,String filedName,Class<?> typeClass){
        String methodName = "set" + filedName.substring(0,1).toUpperCase()+filedName.substring(1);
        try{
            Method method =  clazz.getDeclaredMethod(methodName, new Class[]{typeClass});
            method.invoke(obj, new Object[]{null});
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
}
