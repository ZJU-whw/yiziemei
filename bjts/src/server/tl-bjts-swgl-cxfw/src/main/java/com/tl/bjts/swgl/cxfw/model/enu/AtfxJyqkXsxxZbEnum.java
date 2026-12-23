package com.tl.bjts.swgl.cxfw.model.enu;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 案头分析-经营情况-销售信息-占比
 * @author sxf
 */
public enum AtfxJyqkXsxxZbEnum {
    //占比type：kh，sp
    KH("kh", "客户"),
    SP("sp", "商品"),
    ;



    AtfxJyqkXsxxZbEnum(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    private String code;

    private String msg;

    public static AtfxJyqkXsxxZbEnum getByCode(String code) {
        for (AtfxJyqkXsxxZbEnum e : values()) {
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
        for (AtfxJyqkXsxxZbEnum e : values()) {
            map.put(e.code, e.msg);
        }
        return map;
    }
}
