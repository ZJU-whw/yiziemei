package com.tl.bjts.swgl.cxfw.model;

/**
 * 说明：企业端备案列表场景（BA_LIST 入参 scene 与出参 tjInfo 的键）
 * 作者：Mamf
 * 日期：2026-11-10
 */
public enum YwlySceneEnum {

    /** 未备案 */
    WEI_BA_AN("WBBA", "未备案"),
    /** 待备任务 */
    DAI_BEI_REN_WU("DBRW", "待备任务"),
    /** 待确认 */
    DAI_QUE_REN("DBQR", "待确认"),
    /** 已备案 */
    YI_BA_AN("YBA", "已备案"),
    /** 回退申请 */
    HUI_TUI_SHEN_QING("HTSQ", "回退申请"),
    /** 全部备案 */
    QUAN_BU("ALL", "全部备案");

    private final String code;

    private final String name;

    YwlySceneEnum(String code, String name) {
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
     * 按代码取场景，代码为空或未知时返回 null
     */
    public static YwlySceneEnum getByCode(String code) {
        if (code == null) {
            return null;
        }
        for (YwlySceneEnum item : values()) {
            if (item.code.equals(code.trim())) {
                return item;
            }
        }
        return null;
    }
}
