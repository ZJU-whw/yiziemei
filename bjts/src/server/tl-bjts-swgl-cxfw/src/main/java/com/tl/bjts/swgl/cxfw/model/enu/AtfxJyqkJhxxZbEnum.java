package com.tl.bjts.swgl.cxfw.model.enu;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 案头分析-经营情况-进货信息-占比
 * @author sxf
 */
public enum AtfxJyqkJhxxZbEnum {
    //占比type：gys，sp
    GYS("gys", "供应商"),
    SP("sp", "商品"),
    ;

    /** 商品 编码开头 */
    public static final String SP_BM_START = "1";
    /** 服务 编码开头 */
    public static final String FW_BM_START = "3";


    AtfxJyqkJhxxZbEnum(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    private String code;

    private String msg;

    public static AtfxJyqkJhxxZbEnum getByCode(String code) {
        for (AtfxJyqkJhxxZbEnum e : values()) {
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
        for (AtfxJyqkJhxxZbEnum e : values()) {
            map.put(e.code, e.msg);
        }
        return map;
    }
}
