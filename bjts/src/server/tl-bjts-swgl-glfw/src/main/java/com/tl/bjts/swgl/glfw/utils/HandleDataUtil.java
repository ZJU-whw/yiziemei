package com.tl.bjts.swgl.glfw.utils;

import com.tl.bjts.swgl.glfw.model.vo.zbdata.ZbDataVO;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

/**
 * 该工具类旨在处理 出口企业指标统计结果查询 的报告期与基期数据
 * @param <T>
 */
public class HandleDataUtil<T> {

    public void handleData(List<ZbDataVO> list, List<T> dataList)
            throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        ZbDataVO result = null;

        //报告期数据的信息
        T t1 = dataList.get(0);
        Class<?> c = t1.getClass();
        Field[] fields1 = c.getDeclaredFields();

        //基期数据的信息
        T t2 = null;
        Field field = null;

        //是否存在基期数据
        Boolean jqFlag = true;
        if(dataList.size() == 2){
            t2 = dataList.get(1);
        }else {
            jqFlag = false;
        }

        int count = 0;
        for (int i = 0; i < fields1.length; i++) {
            field = fields1[i];
            if("serialVersionUID".equals(field.getName())){
                continue;
            }
            result = list.get(count);
            //获取get方法
            Method getMethod = c.getMethod("get"+field.getName()
                    .substring(0,1).toUpperCase()
                    +field.getName().substring(1));
            //设置报告期值
            result.setBgqValue(getMethod.invoke(t1));
            if(jqFlag){
                //设置基期值
                result.setJqValue(getMethod.invoke(t2));
            }
            count++;
        }
    }

}
