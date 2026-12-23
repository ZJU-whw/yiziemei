package com.tl.bjts.swgl.cxfw.model.enu;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 案头分析-经营情况-进货信息-供货商商品或企业户数
 * @author sxf
 */
public enum AtfxJyqkJhxxGhspOrQyhsPtEnum {
    //占比type：gyssh|ssflbm
    GYSSH("gyssh", "供应商税号"),
    SSFLBM("ssflbm", "税收分类编码"),
    ;



    AtfxJyqkJhxxGhspOrQyhsPtEnum(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    private String code;

    private String msg;

    public static AtfxJyqkJhxxGhspOrQyhsPtEnum getByCode(String code) {
        for (AtfxJyqkJhxxGhspOrQyhsPtEnum e : values()) {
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
        for (AtfxJyqkJhxxGhspOrQyhsPtEnum e : values()) {
            map.put(e.code, e.msg);
        }
        return map;
    }
}
