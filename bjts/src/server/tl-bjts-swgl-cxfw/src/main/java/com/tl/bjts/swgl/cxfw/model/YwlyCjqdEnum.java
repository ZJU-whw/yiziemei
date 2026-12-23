package com.tl.bjts.swgl.cxfw.model;

/**
 * 说明：创建渠道（YWRY_BA.CJQD）
 * 说明：与字典 tl_admin.SYS_DICT 的 DTYPE = 'YWY_CJQD' 保持一致
 * 作者：Mamf
 * 日期：2026-11-10
 */
public enum YwlyCjqdEnum {

    /** 企业端创建 */
    QI_YE_DUAN("1", "企业端"),
    /** 税务端创建 */
    SHUI_WU_DUAN("2", "税务端");

    private final String code;

    private final String name;

    YwlyCjqdEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    /**
     * 按代码取中文名，代码为空或未知时返回空串
     */
    public static String getNameByCode(String code) {
        for (YwlyCjqdEnum item : values()) {
            if (item.code.equals(code)) {
                return item.name;
            }
        }
        return "";
    }
}
