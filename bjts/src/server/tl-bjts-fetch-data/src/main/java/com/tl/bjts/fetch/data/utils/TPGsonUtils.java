package com.tl.bjts.fetch.data.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.tl.bjts.fetch.data.biz.GsonMapAdapter;
import com.tl.bjts.fetch.data.biz.SqlDataToUtilDateAdapter;


import java.sql.Date;
import java.sql.Timestamp;
import java.util.Map;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-05-10
 * 描述：
 */
public class TPGsonUtils {
    private static Gson TPGson = (new GsonBuilder())
            .registerTypeAdapter(Date.class,new SqlDataToUtilDateAdapter("yyyy-MM-dd"))
            .registerTypeAdapter(Timestamp.class,new SqlDataToUtilDateAdapter("yyyy-MM-dd"))
            .registerTypeAdapter(new TypeToken<Map<String, Object>>() {}.getType(), new GsonMapAdapter())
            .create();

    public TPGsonUtils() {
    }

    public static Gson getDefaultGson() {
        return TPGson;
    }

    public static Gson getDateFormatGson(String pattern) {
        return (new GsonBuilder())
            .registerTypeAdapter(Date.class,new SqlDataToUtilDateAdapter("yyyy-MM-dd"))
                .registerTypeAdapter(Date.class,new SqlDataToUtilDateAdapter(pattern))
                .registerTypeAdapter(new TypeToken<Map<String, Object>>() {}.getType(), new GsonMapAdapter())
                .create();
    }

    public static Gson getDateTimestampFormatGson(String pattern) {
        return (new GsonBuilder())
                .registerTypeAdapter(Date.class,new SqlDataToUtilDateAdapter(pattern))
                .registerTypeAdapter(Date.class,new SqlDataToUtilDateAdapter(pattern))
                .registerTypeAdapter(new TypeToken<Map<String, Object>>() {}.getType(), new GsonMapAdapter())
                .create();
    }
}
