package com.tl.bjts.swgl.cxfw.model;

/**
 * 说明：业务员来源（YWRY_BA.YWYLY）
 * 说明：与字典 tl_admin.SYS_DICT 的 DTYPE = 'YWY_YWYLY' 保持一致
 * 作者：Mamf
 * 日期：2026-11-10
 */
public enum YwlyYwlyLyEnum {

    /** 他人介绍 */
    TA_REN_JIE_SHAO("1", "他人介绍"),
    /** 招聘 */
    ZHAO_PIN("2", "招聘"),
    /** 企业法人、投资方、实际管理人 */
    QI_YE_FA_REN("3", "企业法人、投资方、实际管理人"),
    /** 其他 */
    QI_TA("4", "其他");

    private final String code;

    private final String name;

    YwlyYwlyLyEnum(String code, String name) {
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
        for (YwlyYwlyLyEnum item : values()) {
            if (item.code.equals(code)) {
                return item.name;
            }
        }
        return "";
    }
}
