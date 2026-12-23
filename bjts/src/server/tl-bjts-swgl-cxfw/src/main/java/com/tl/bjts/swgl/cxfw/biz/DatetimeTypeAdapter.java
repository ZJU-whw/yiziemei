package com.tl.bjts.swgl.cxfw.biz;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @description 时间格式化器
 * @author: Mamf
 * @date: 2025/11/5 16:28
 */
public class DatetimeTypeAdapter extends TypeAdapter<Date> {

    // 对应带时分秒的格式
    private static final SimpleDateFormat SDF = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    @Override
    public void write(JsonWriter out, Date value) throws IOException {
        if (value == null) {
            out.nullValue();
        } else {
            out.value(SDF.format(value));
        }
    }

    @Override
    public Date read(JsonReader in) throws IOException {
        String dateStr = in.nextString();
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        try {
            return SDF.parse(dateStr); // 返回 Date 类型
        } catch (ParseException e) {
            throw new IOException("格式错误，需符合 yyyy-MM-dd HH:mm:ss", e);
        }
    }
}
