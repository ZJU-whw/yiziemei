package com.tl.bjts.fetch.data.biz;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;

import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/*
 * 作者:     zhouxi
 * 创建时间： 2019-04-24
 * 描述： 自定义的Gson java.sql.Date时间类型序列化序列化器
 *        为了解决使用Map接受mybaits返回结果集合java.sql.Date
 *        序列化后前端展示问题
 */
public class SqlDataToUtilDateAdapter implements JsonSerializer<Date> {

    private final DateFormat enUsFormat;
    private final DateFormat localFormat;
    private final DateFormat iso8601Format;

    public SqlDataToUtilDateAdapter() {
        this(DateFormat.getDateTimeInstance(2, 2, Locale.US), DateFormat.getDateTimeInstance(2, 2));
    }

    public SqlDataToUtilDateAdapter(String datePattern) {
        this(new SimpleDateFormat(datePattern, Locale.US), new SimpleDateFormat(datePattern));
    }

    public SqlDataToUtilDateAdapter(int style) {
        this(DateFormat.getDateInstance(style, Locale.US), DateFormat.getDateInstance(style));
    }

    public SqlDataToUtilDateAdapter(int dateStyle, int timeStyle) {
        this(DateFormat.getDateTimeInstance(dateStyle, timeStyle, Locale.US), DateFormat.getDateTimeInstance(dateStyle, timeStyle));
    }

    public SqlDataToUtilDateAdapter(DateFormat enUsFormat, DateFormat localFormat) {
        this.enUsFormat = enUsFormat;

        this.localFormat = localFormat;
        this.iso8601Format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        this.iso8601Format.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    public JsonElement serialize(Date src, Type typeOfSrc, JsonSerializationContext context) {
        DateFormat var4 = this.localFormat;
        Date date=null;
        synchronized(this.localFormat) {

            if (src instanceof java.sql.Date){
                date=new Date(src.getTime());
            }
            if (src instanceof Timestamp){
                date=new Date(src.getTime());
            }
            String dateFormatAsString = this.enUsFormat.format(date);
            return new JsonPrimitive(dateFormatAsString);
        }
    }




}
