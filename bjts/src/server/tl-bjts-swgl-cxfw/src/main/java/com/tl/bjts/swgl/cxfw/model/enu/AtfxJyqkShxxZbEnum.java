package com.tl.bjts.swgl.cxfw.model.enu;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 案头分析-经营情况-收汇信息-占比
 * @author sxf
 */
public enum AtfxJyqkShxxZbEnum {
    //占比type：gb, bz
    GB("gb", "国别"),
    BZ("bz", "币种"),
    ;



    AtfxJyqkShxxZbEnum(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    private String code;

    private String msg;

    public static AtfxJyqkShxxZbEnum getByCode(String code) {
        for (AtfxJyqkShxxZbEnum e : values()) {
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
        for (AtfxJyqkShxxZbEnum e : values()) {
            map.put(e.code, e.msg);
        }
        return map;
    }
}
