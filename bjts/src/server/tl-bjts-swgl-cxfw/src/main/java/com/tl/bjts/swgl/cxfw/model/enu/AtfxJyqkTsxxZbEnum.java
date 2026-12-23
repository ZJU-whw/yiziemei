package com.tl.bjts.swgl.cxfw.model.enu;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 案头分析-经营情况-退税信息-占比
 * @author sxf
 */
public enum AtfxJyqkTsxxZbEnum {
    //占比type：sp, ghs, hyd
    SP("sp", "商品"),
    GHS("ghs", "供货商"),
    HYD("hyd", "货源地"),
    ;



    AtfxJyqkTsxxZbEnum(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    private String code;

    private String msg;

    public static AtfxJyqkTsxxZbEnum getByCode(String code) {
        for (AtfxJyqkTsxxZbEnum e : values()) {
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
        for (AtfxJyqkTsxxZbEnum e : values()) {
            map.put(e.code, e.msg);
        }
        return map;
    }
}
