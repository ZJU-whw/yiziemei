package com.tl.bjts.swgl.cxfw.model.enu;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 案头分析-审批结果枚举
 * @author sxf
 */
public enum AtfxGlsjDataTzSpjgEnum {
    //1和0
    同意("1", "同意"),
    不同意("0", "不同意"),
    ;


    AtfxGlsjDataTzSpjgEnum(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    private String code;

    private String msg;

    public static AtfxGlsjDataTzSpjgEnum getByCode(String code) {
        for (AtfxGlsjDataTzSpjgEnum e : values()) {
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
        for (AtfxGlsjDataTzSpjgEnum e : values()) {
            map.put(e.code, e.msg);
        }
        return map;
    }
}
