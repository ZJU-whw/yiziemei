package com.tl.bjts.swgl.cxfw.model.enu;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 案头分析-经营情况-概要信息-统计类型
 * @author sxf
 */
public enum AtfxJyqkGyxxTjlxEnum {
    //统计类型
    jh("jh", "进货"),
    xs("xs", "销售"),
    ck("ck", "出口"),
    ts("ts", "退税"),
    sh("sh", "收汇"),
    ;

    public static final String JH_HW = jh.code + "-hw";
    public static final String JH_FW = jh.code + "-fw";
    public static final String XS_NX = xs.code + "-nx";
    public static final String XS_WX = xs.code + "-wx";



    AtfxJyqkGyxxTjlxEnum(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    private String code;

    private String msg;

    public static AtfxJyqkGyxxTjlxEnum getByCode(String code) {
        for (AtfxJyqkGyxxTjlxEnum e : values()) {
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
        for (AtfxJyqkGyxxTjlxEnum e : values()) {
            map.put(e.code, e.msg);
        }
        return map;
    }
}
