package com.tl.bjts.swgl.dzba.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.stream.JsonWriter;
import com.tl.bjts.swgl.dzba.adapter.ZtJsonWriter;
import com.tl.common.ext.adapter.*;
import com.tl.common.ext.utils.GsonUtils;

import java.io.StringWriter;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * @描述: json序列化通用类
 *  对象的属性值如果为空，保留key(采用serializeNulls),同时value设置为空字符串
 * @作者: likun
 * @时间: 2021/3/23 12:10
 */
public class GsonUtilsSelf {
    private static Gson defaultEmptyStringGson;

    static{
        defaultEmptyStringGson = new GsonBuilder().serializeNulls().registerTypeAdapter(Date.class, new DateEmptyStringAdapter("yyyy-MM-dd"))
                .registerTypeAdapter(Long.class, new LongEmptyStringAdapter())
                .registerTypeAdapter(Integer.class, new IntegerEmptyStringAdapter())
                .registerTypeAdapter(BigDecimal.class, new BigDecimalEmptyStringAdapter())
                .registerTypeAdapter(Short.class, new ShortEmptyStringAdapter())
                .create();
    }

    public static Gson getDefaultGson(){
        return defaultEmptyStringGson;
    }

    public static String toJson(Object src){
        return toJson(src,src.getClass());
    }


    public static String toJson(Object src, Type typeOfSrc){
        StringWriter stringWriter = new StringWriter();
        JsonWriter jsonWriter = new ZtJsonWriter(stringWriter);
        defaultEmptyStringGson.toJson(src,typeOfSrc,jsonWriter);
        return stringWriter.toString();
    }

//    public static void main(String[] args){
//
//        Map<String,String> map = new HashMap();
//        map.put("a","a");
//        map.put("b","b");
//        map.put("c",null);
//        System.out.println(GsonUtilsSelf.toJson(map));
//        System.out.println(GsonUtils.getDefaultGson().toJson(map));
//    }

}
