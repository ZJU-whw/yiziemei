package com.tl.bjts.swgl.dzba.model.Enum;

import java.util.Arrays;
import java.util.List;

/**
 * EDOC_EXAMINE_BUSINESS status 枚举
 */
public enum EdocExamineBusinessStatusEnum {

    WXD("0", "未下达"),
    YXD("1", "已下达(已退回)"),
    YSQ("2", "已收讫"),
    YSB("3", "已上报"),
    YSH("4", "已审核"),
    ;

    /** 未核查包含状态 */
    public static final List<String> WHC_LIST = Arrays.asList(WXD.getType());
    /** 已核查包含状态 */
    public static final List<String> YHC_LIST =
            Arrays.asList(YXD.getType(), YSQ.getType(), YSB.getType(), YSH.getType());


    EdocExamineBusinessStatusEnum(String type, String desc) {
        this.type = type;
        this.desc = desc;
    }


    /**
     * 类型
     */
    private String type;

    /**
     * 描述
     */
    private String desc;





    /**
     * 通过metrics的name获取对应枚举
     */
    public static EdocExamineBusinessStatusEnum getByType(String type) {
        for (EdocExamineBusinessStatusEnum e : values()) {
            if (e.getType().equals(type)) {
                return e;
            }
        }
        return null;
    }


    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
}