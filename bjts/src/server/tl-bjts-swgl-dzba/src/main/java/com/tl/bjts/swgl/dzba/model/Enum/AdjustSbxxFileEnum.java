package com.tl.bjts.swgl.dzba.model.Enum;

/**
 * @author : likun
 * @description : 调整申报汇总信息和文件信息枚举类
 * @date : 2025/3/6 11:31
 */
public enum AdjustSbxxFileEnum {
    正式申报("1", "正式申报"),
    切换批次("2", "切换所属时期申报批次"),
    申报退回("3", "申报退回"),
    ;

    private String code;

    private String msg;

    AdjustSbxxFileEnum(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }


    public static AdjustSbxxFileEnum getByCode(String code) {
        for (AdjustSbxxFileEnum e : values()) {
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
