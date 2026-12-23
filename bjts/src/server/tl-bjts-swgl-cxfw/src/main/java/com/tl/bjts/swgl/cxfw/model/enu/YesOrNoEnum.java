package com.tl.bjts.swgl.cxfw.model.enu;

/**
 * 是否枚举（0：否；1：是）
 * @author sxf
 */
public enum YesOrNoEnum {
    否(0, "否"),
    是(1, "是"),
    ;


    YesOrNoEnum(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    private Integer code;

    private String msg;

    public static YesOrNoEnum getByCode(Integer code) {
        for (YesOrNoEnum e : values()) {
            if (e.getCode().equals(code)) {
                return e;
            }
        }
        return null;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

}
