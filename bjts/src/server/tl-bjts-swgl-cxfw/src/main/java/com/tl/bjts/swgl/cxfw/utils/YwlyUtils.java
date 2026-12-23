package com.tl.bjts.swgl.cxfw.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;

/**
 * 说明：业务员备案（企业端 RPC）通用工具
 * 说明：证件号码归一、企业登记序号规整、日期解析与格式化、逗号多值拆分
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyUtils {

    /**
     * 日期格式：yyyy-MM-dd
     */
    public static final String DATE_PATTERN = "yyyy-MM-dd";

    /**
     * 日期时间格式：yyyy-MM-dd HH:mm:ss
     */
    public static final String DATETIME_PATTERN = "yyyy-MM-dd HH:mm:ss";

    private YwlyUtils() {
    }

    /**
     * 证件号码归一：全角转半角、去所有空白、转大写
     * 说明：入库前与判重前各执行一次，作为税务端兜底
     */
    public static String normalizeZjhm(String zjhm) {
        if (zjhm == null) {
            return null;
        }
        String value = fullToHalf(zjhm);
        StringBuilder sb = new StringBuilder(value.length());
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (!Character.isWhitespace(c)) {
                sb.append(c);
            }
        }
        return sb.toString().toUpperCase();
    }

    /**
     * 企业登记序号规整：库表列已改为 NUMBER(20)，对外契约仍为字符串
     * 规则：全角转半角、去所有空白、仅保留数字字符、去除前导零（全零保留一位）
     * 返回 null 表示取值非法（为空或含非数字字符），由调用方决定拦截策略
     */
    public static String normalizeDjxh(String djxh) {
        if (djxh == null) {
            return null;
        }
        String value = fullToHalf(djxh);
        StringBuilder sb = new StringBuilder(value.length());
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (!Character.isWhitespace(c)) {
                sb.append(c);
            }
        }
        String digits = sb.toString();
        if (digits.isEmpty()) {
            return null;
        }
        for (int i = 0; i < digits.length(); i++) {
            if (digits.charAt(i) < '0' || digits.charAt(i) > '9') {
                return null;
            }
        }
        // 去前导零，至少保留一位数字
        int start = 0;
        while (start < digits.length() - 1 && digits.charAt(start) == '0') {
            start++;
        }
        return digits.substring(start);
    }

    /**
     * 全角字符转半角
     */
    public static String fullToHalf(String text) {
        if (text == null) {
            return null;
        }
        char[] chars = text.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == '\u3000') {
                chars[i] = ' ';
            } else if (chars[i] >= '\uFF01' && chars[i] <= '\uFF5E') {
                chars[i] = (char) (chars[i] - 65248);
            }
        }
        return new String(chars);
    }

    /**
     * 解析 yyyy-MM-dd 日期，解析失败返回 null
     */
    public static Date parseDate(String text) {
        if (StringUtils.isBlank(text)) {
            return null;
        }
        SimpleDateFormat sdf = new SimpleDateFormat(DATE_PATTERN);
        sdf.setLenient(false);
        try {
            return sdf.parse(text.trim());
        } catch (ParseException e) {
            return null;
        }
    }

    /**
     * 格式化为 yyyy-MM-dd
     */
    public static String formatDate(Date date) {
        return date == null ? null : new SimpleDateFormat(DATE_PATTERN).format(date);
    }

    /**
     * 格式化为 yyyy-MM-dd HH:mm:ss
     */
    public static String formatDateTime(Date date) {
        return date == null ? null : new SimpleDateFormat(DATETIME_PATTERN).format(date);
    }

    /**
     * 截断到指定长度，超长返回 null（用于写库前的长度保护）
     */
    public static String limit(String text, int maxLength) {
        if (text == null) {
            return null;
        }
        String value = text.trim();
        if (value.isEmpty()) {
            return null;
        }
        return value.length() > maxLength ? null : value;
    }

    /**
     * 空串转 null
     */
    public static String trimToNull(String text) {
        if (text == null) {
            return null;
        }
        String value = text.trim();
        return value.isEmpty() ? null : value;
    }
}
