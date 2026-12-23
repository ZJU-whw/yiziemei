package com.tl.bjts.swgl.dzba.model.Enum;

/**
 * @author :likun
 * @description :企业信息采集类型美剧
 * @date :2024/11/29 17:14
 */
public enum XxcjlxEnum {
    CKQYXXCJ("a", "出口企业信息采集"),
    ;
    private String code;

    private String msg;

    XxcjlxEnum(String code, String msg) {
        this.code = code;
        this.msg = msg;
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
