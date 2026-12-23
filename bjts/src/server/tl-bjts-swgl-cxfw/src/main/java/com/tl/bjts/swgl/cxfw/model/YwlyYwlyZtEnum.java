package com.tl.bjts.swgl.cxfw.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 说明：业务员状态（YWRY_BA.YWYZT）
 * 说明：与字典 tl_admin.SYS_DICT 的 DTYPE = 'YWY_YWYZT' 保持一致
 * 作者：Mamf
 * 日期：2026-11-10
 */
public enum YwlyYwlyZtEnum {

    /** 在职（全职） */
    ZHI_ZHI_QUAN_ZHI("1", "在职（全职）"),
    /** 在职（兼职） */
    ZHI_ZHI_JIAN_ZHI("2", "在职（兼职）"),
    /** 离职 */
    LI_ZHI("3", "离职");

    /**
     * "在职"两个状态的组合值，前端按此约定拼接后传入列表查询条件
     */
    public static final String ZHI_ZAI_COMBO = "1,2";

    private final String code;

    private final String name;

    YwlyYwlyZtEnum(String code, String name) {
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
        for (YwlyYwlyZtEnum item : values()) {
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
        for (YwlyYwlyZtEnum item : values()) {
            if (item.code.equals(code)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 拆分列表查询条件中的多值状态串
     * 说明：入参形如 "1,2"；不传（null 或空串）时返回空列表，表示不过滤全部状态
     */
    public static List<String> splitCodes(String ywyzt) {
        List<String> codes = new ArrayList<String>();
        if (ywyzt == null) {
            return codes;
        }
        for (String item : Arrays.asList(ywyzt.split(","))) {
            String code = item.trim();
            if (!code.isEmpty() && !codes.contains(code)) {
                codes.add(code);
            }
        }
        return codes;
    }
}
