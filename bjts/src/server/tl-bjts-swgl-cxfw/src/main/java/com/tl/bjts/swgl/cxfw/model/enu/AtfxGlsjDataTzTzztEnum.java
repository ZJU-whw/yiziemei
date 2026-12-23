package com.tl.bjts.swgl.cxfw.model.enu;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 案头分析-台账状态枚举
 * @author sxf
 */
public enum AtfxGlsjDataTzTzztEnum {
    //台账状态(100已取消、110待审批、120数据准备、130案头分析、140出具报告、150已发放)
    已取消("100", "已取消"),
    待审批("110", "待审批"),
    数据准备("120", "数据准备"),
    案头分析("130", "案头分析"),
    出具报告("140", "出具报告"),
    已发放("150", "已发放"),
    处理异常("999", "处理异常"),
    ;

    public static final List<String> CK_LIST = Arrays.asList(案头分析.code, 出具报告.code);


    AtfxGlsjDataTzTzztEnum(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    private String code;

    private String msg;

    public static AtfxGlsjDataTzTzztEnum getByCode(String code) {
        for (AtfxGlsjDataTzTzztEnum e : values()) {
            if (e.getCode().equals(code)) {
                return e;
            }
        }
        return null;
    }

    public String getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }

    public static Map<String, String> strMap() {
        Map<String, String> map = new LinkedHashMap<>();
        for (AtfxGlsjDataTzTzztEnum e : values()) {
            map.put(e.code, e.msg);
        }
        return map;
    }
}
