package com.tl.bjts.swgl.cxfw.model;

/**
 * 说明：业务员备案状态（YWRY_BA.BAZT）
 * 说明：与字典 tl_admin.SYS_DICT 的 DTYPE = 'YWY_BAZT' 保持一致
 * 作者：Mamf
 * 日期：2026-11-10
 */
public enum YwlyBaZtEnum {

    /** 未备案：已保存暂存，尚未提交 */
    WEI_BA_SHOU("0", "未备案"),
    /** 待确认：企业已提交，等待税务端确认 */
    DAI_QUE_REN("1", "待确认"),
    /** 已备案：税务端已确认 */
    YI_BA_AN("2", "已备案");

    private final String code;

    private final String name;

    YwlyBaZtEnum(String code, String name) {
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
        for (YwlyBaZtEnum item : values()) {
            if (item.code.equals(code)) {
                return item.name;
            }
        }
        return "";
    }

    /**
     * 是否为合法状态码
     */
    public static boolean isValid(String code) {
        for (YwlyBaZtEnum item : values()) {
            if (item.code.equals(code)) {
                return true;
            }
        }
        return false;
    }
}
