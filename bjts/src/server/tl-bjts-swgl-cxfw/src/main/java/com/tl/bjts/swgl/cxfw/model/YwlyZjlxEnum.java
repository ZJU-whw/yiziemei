package com.tl.bjts.swgl.cxfw.model;

/**
 * 说明：证件类型（YWRY_BA.ZJLX、YWRY_BA_GDY.ZJLX）
 * 说明：与字典 tl_admin.SYS_DICT 的 DTYPE = 'YWY_ZJLX' 保持一致
 * 作者：Mamf
 * 日期：2026-11-10
 */
public enum YwlyZjlxEnum {

    /** 身份证 */
    SHEN_FEN_ZHENG("1", "身份证"),
    /** 护照 */
    HU_AO_ZHENG("2", "护照"),
    /** 其他 */
    QI_TA("3", "其他");

    private final String code;

    private final String name;

    YwlyZjlxEnum(String code, String name) {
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
        for (YwlyZjlxEnum item : values()) {
            if (item.code.equals(code)) {
                return item.name;
            }
        }
        return "";
    }
}
