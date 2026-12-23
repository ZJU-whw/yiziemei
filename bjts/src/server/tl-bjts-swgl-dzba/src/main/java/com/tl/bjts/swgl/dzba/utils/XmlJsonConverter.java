package com.tl.bjts.swgl.dzba.utils;

import org.apache.commons.lang3.StringUtils;
import org.apache.juneau.json.JsonParser;
import org.apache.juneau.json.JsonSerializer;
import org.apache.juneau.parser.ParseException;
import org.apache.juneau.serializer.SerializeException;
import org.apache.juneau.xml.XmlParser;
import org.apache.juneau.xml.XmlSerializer;

/**
 * XML与JSON格式转换工具类 (Apache Juneau实现)
 * @author : likun
 * @description :
 * @date : 2026/4/14 10:46
 */
public class XmlJsonConverter {

    // 重用实例以获得最佳性能
    private static final JsonParser JSON_PARSER = JsonParser.DEFAULT;
    private static final JsonSerializer JSON_SERIALIZER = JsonSerializer.DEFAULT;
    private static final XmlParser XML_PARSER = XmlParser.DEFAULT;
    private static final XmlSerializer XML_SERIALIZER = XmlSerializer.DEFAULT;

    /**
     * 将 XML 字符串转换为 JSON 字符串
     * @param xmlString XML 字符串
     * @return JSON 字符串
     */
    public static String xmlToJson(String xmlString) throws SerializeException, ParseException {
        if (StringUtils.isBlank(xmlString)) {
            return "";
        }
        try {
            // 1. 使用 XmlParser 将 XML 解析为通用的 Object (通常是 Map)
            Object genericObject = XML_PARSER.parse(xmlString, Object.class);
            // 2. 使用 JsonSerializer 将该 Object 序列化为 JSON 字符串
            return JSON_SERIALIZER.serialize(genericObject);
        } catch (Exception e) {
            throw e;
        }
    }

    /**
     * 将 JSON 字符串转换为 XML 字符串
     * @param jsonString JSON 字符串
     * @return XML 字符串
     */
    public static String jsonToXml(String jsonString) throws SerializeException, ParseException {
        if (StringUtils.isBlank(jsonString)) {
            return "";
        }
        try {
            // 1. 使用 JsonParser 将 JSON 解析为通用的 Object (通常是 Map)
            Object genericObject = JSON_PARSER.parse(jsonString, Object.class);
            // 2. 使用 XmlSerializer 将该 Object 序列化为 XML 字符串
            String xmlContent =  XML_SERIALIZER.serialize(genericObject);
            // 如果内容尚未包含声明，则添加（避免重复添加）
            if (!xmlContent.startsWith("<?xml")) {
                xmlContent = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" + xmlContent;
            }
            return xmlContent;
        } catch (Exception e) {
            throw e;
        }
    }
}