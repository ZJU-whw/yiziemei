package com.tl.bjts.swgl.dzba.biz;

import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.tl.common.ext.adapter.TlBeanSerializerModifier;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;

/**
 * Gson序列化处理
 * 1、当类型为array，list、set时，当值为空序列化成[]
 * 2、当类型为String、java.util.Date、java.sql.Date,java.sql.timestamp、Long、Short、Integer、BigDecimal时，如果值为空序列化为空字符串
 */
public class BeanSerializerModifier extends TlBeanSerializerModifier {
    protected boolean isData(BeanPropertyWriter writer) {
        Class clazz = writer.getPropertyType();
        if (clazz.equals(String.class) || clazz.equals(Date.class) || clazz.equals(Timestamp.class) || clazz.equals(java.sql.Date.class)
                || clazz.equals(Integer.class) || clazz.equals(Short.class) || clazz.equals(Long.class) || clazz.equals(BigDecimal.class)){
            return false;
        }
        PropertyName fullName = writer.getFullName();
        String simpleName = fullName.getSimpleName();
        return "data".equals(simpleName);
    }
}