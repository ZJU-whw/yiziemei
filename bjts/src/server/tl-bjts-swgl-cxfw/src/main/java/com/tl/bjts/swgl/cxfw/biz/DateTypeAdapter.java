package com.tl.bjts.swgl.cxfw.biz;

/**
 * @description 时间处理器
 * @author: Mamf
 * @date: 2025/11/5 15:27
 */
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;


public class DateTypeAdapter extends TypeAdapter<Date> {
    // 定义不带时分秒的日期格式（与前端传递的格式保持一致）
    private static final SimpleDateFormat SDF = new SimpleDateFormat("yyyy-MM-dd");

    @Override
    public void write(JsonWriter out, Date value) throws IOException {
        // 序列化：将 Date 转为指定格式的字符串（前端需要时使用）
        if (value == null) {
            out.nullValue();
        } else {
            out.value(SDF.format(value));
        }
    }

    @Override
    public Date read(JsonReader in) throws IOException {
        // 反序列化：将字符串按指定格式解析为 Date
        String dateStr = in.nextString();
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null; // 空值处理
        }
        try {
            return SDF.parse(dateStr); // 解析为 Date 类型，与实体类字段匹配
        } catch (ParseException e) {
            throw new IOException("格式错误，需符合 yyyy-MM-dd，实际值：" + dateStr, e);
        }
    }
}