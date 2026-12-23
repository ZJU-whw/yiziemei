package com.tl.bjts.swgl.cxfw.model;

/**
 * 说明：企业关联类型（YWRY_BA.QYGLLX）
 * 说明：与字典 tl_admin.SYS_DICT 的 DTYPE = 'YWY_QYGLLX' 保持一致
 * 作者：Mamf
 * 日期：2026-11-16
 */
public enum YwlyQygllxEnum {

    /** 三员关联：同一业务员的其它关联企业存在三员关联关系 */
    SAN_YUAN_GUAN_LIAN("1", "三员关联"),
    /** 一般关联：仅存在一般关联关系 */
    YI_BAN_GUAN_LIAN("2", "一般关联");

    private final String code;

    private final String name;

    YwlyQygllxEnum(String code, String name) {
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
        for (YwlyQygllxEnum item : values()) {
            if (item.code.equals(code)) {
                return item.name;
            }
        }
        return "";
    }
}
