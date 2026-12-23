package com.tl.bjts.swgl.cxfw.model;

/**
 * 说明：业务员备案变更历史相关枚举（YWRY_BA_BGLS）
 * 说明：变更类型 BGLX / 变更来源 BGLY / 申请状态 SQZT，与字典 DTYPE = 'YWY_BGLX'、'YWY_BGLY'、'YWY_SQZT' 一致
 * 作者：Mamf
 * 日期：2026-11-10
 */
public enum YwlyBglxEnum {

    /** 提交快照：企业提交备案时写入 */
    TI_JIAO("01", "提交备案"),
    /** 企业申请回退 */
    QI_YE_HUI_TUI("02", "企业申请回退"),
    /** 受理回退 */
    SHOU_LI_HUI_TUI("03", "受理回退"),
    /** 驳回 */
    BO_HUI("04", "驳回"),
    /** 税务主动回退 */
    SHUI_WU_ZHU_DONG_HUI_TUI("05", "税务主动回退"),
    /** 税务确认：税务端确认备案通过时写入 */
    SHOU_WU_QUE_REN("06", "税务确认");

    /** 变更来源：企业 */
    public static final String BGLY_QI_YE = "1";
    /** 变更来源：税务 */
    public static final String BGLY_SHUI_WU = "2";

    /** 申请状态：待受理 */
    public static final String SQZT_DAI_SHOU_LI = "1";
    /** 申请状态：已受理（已回退） */
    public static final String SQZT_YI_SHOU_LI = "2";
    /** 申请状态：已驳回 */
    public static final String SQZT_YI_BO_HUI = "3";

    private final String code;

    private final String name;

    YwlyBglxEnum(String code, String name) {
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
        for (YwlyBglxEnum item : values()) {
            if (item.code.equals(code)) {
                return item.name;
            }
        }
        return "";
    }

    /**
     * 变更来源中文名
     */
    public static String getBglyName(String code) {
        if (BGLY_QI_YE.equals(code)) {
            return "企业";
        }
        if (BGLY_SHUI_WU.equals(code)) {
            return "税务";
        }
        return "";
    }

    /**
     * 申请状态中文名
     */
    public static String getSqztName(String code) {
        if (SQZT_DAI_SHOU_LI.equals(code)) {
            return "待受理";
        }
        if (SQZT_YI_SHOU_LI.equals(code)) {
            return "已受理（已回退）";
        }
        if (SQZT_YI_BO_HUI.equals(code)) {
            return "已驳回";
        }
        return "";
    }
}
