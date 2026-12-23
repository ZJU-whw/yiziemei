package com.tl.bjts.swgl.cxfw.utils;

import com.tl.common.ext.utils.CollectionUtils;
import com.tl.common.ext.utils.TlBeanUtils;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collection;

/**
 * @Author whg
 * @create 2023/6/12 14:06
 * @description：处理对象或集合中BigDecimal类型，
 * 统一不保留小数位数
 */
public class BigDecimalUtils {

    /**
     * 解析对象和集合
     * @param obj
     * @param targetClass
     */
    public static void parse(Object obj,Class targetClass){
        if (obj == null){
            return;
        }
        if (obj instanceof Collection){
            Collection collection = (Collection)obj;
            if (null == collection || collection.size() == 0){
                return;
            }else {
                for (Object item : collection){
                    parseObj(item,targetClass);
                }
            }
        }else {
            parseObj(obj,targetClass);
        }
    }

    /**
     * 解析对象
     * @param obj
     * @param targetClass
     */
    public static void parseObj(Object obj,Class targetClass){
        if (null == obj){
            return;
        }
        //获取所有的属性
        Field[] fields = TlBeanUtils.getAllFields(targetClass);
        for (Field field : fields){
            //属性为BigDecimal类型
            if (field.getGenericType().toString()
                    .equals("class java.math.BigDecimal")){
                //四舍五入，不保留小数
                BigDecimal value = (BigDecimal) TlBeanUtils.getter(obj,field.getName());
                value = value.setScale(0, RoundingMode.HALF_UP);
                if (null != value){
                    TlBeanUtils.setter(obj,field.getName(),value,BigDecimal.class);
                }
            }
        }
    }
}
