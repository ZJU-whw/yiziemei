package com.tl.bjts.swgl.cxfw.model.enu;

/**
 * @author sxf
 */
public enum YesOrNoStrEnum {
    //是否
    否("0", "否"),
    是("1", "是"),
    ;


    YesOrNoStrEnum(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    private String code;

    private String msg;

    public static YesOrNoStrEnum getByCode(String code) {
        for (YesOrNoStrEnum e : values()) {
            if (e.getCode().equals(code)) {
                return e;
            }
        }
        return null;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

}
