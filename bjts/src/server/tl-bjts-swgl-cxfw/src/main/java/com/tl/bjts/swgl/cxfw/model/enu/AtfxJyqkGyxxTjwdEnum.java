package com.tl.bjts.swgl.cxfw.model.enu;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 案头分析-经营情况-概要信息-统计纬度
 * @author sxf
 */
public enum AtfxJyqkGyxxTjwdEnum {
    //统计类型
    n("n", "年"),
    j("j", "季"),
    y("y", "月"),
    ;



    AtfxJyqkGyxxTjwdEnum(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    private String code;

    private String msg;

    public static AtfxJyqkGyxxTjwdEnum getByCode(String code) {
        for (AtfxJyqkGyxxTjwdEnum e : values()) {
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
        for (AtfxJyqkGyxxTjwdEnum e : values()) {
            map.put(e.code, e.msg);
        }
        return map;
    }
}
