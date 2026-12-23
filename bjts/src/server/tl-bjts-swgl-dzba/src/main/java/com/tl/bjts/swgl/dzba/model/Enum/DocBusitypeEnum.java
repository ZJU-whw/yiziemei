package com.tl.bjts.swgl.dzba.model.Enum;

/**
 * @author : likun
 * @description : 文件业务类型枚举
 * @date : 2025/3/5 13:56
 */
public enum DocBusitypeEnum {
    SBXX("sbxx", "申报附件信息,正式申报之后"),
    SBXX_TEMP("sbxx_temp", "申报附件临时信息"),
    ;
    private String code;

    private String msg;

    DocBusitypeEnum(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public static DocBusitypeEnum getByCode(String code) {
        for (DocBusitypeEnum e : values()) {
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
