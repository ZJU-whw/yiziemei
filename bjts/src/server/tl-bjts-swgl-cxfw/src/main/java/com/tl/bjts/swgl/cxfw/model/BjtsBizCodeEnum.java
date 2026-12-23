package com.tl.bjts.swgl.cxfw.model;

/**
 * 说明：业务员备案管理（一期）企业端 RPC 功能号枚举
 * 作者：Mamf
 * 日期：2026-11-10
 */
public enum BjtsBizCodeEnum {

    /** 保存备案（新增/修改暂存，支持批量） */
    BA_SAVE("BA_SAVE", "保存备案", true),
    /** 提交备案（支持批量） */
    BA_SUBMIT("BA_SUBMIT", "提交备案", true),
    /** 删除备案（支持批量） */
    BA_DELETE("BA_DELETE", "删除备案", true),
    /** 申请回退（支持批量） */
    BA_RETURN_APPLY("BA_RETURN_APPLY", "申请回退", true),
    /** 修改非关键要素（单条） */
    BA_NON_CRITICAL_UPDATE("BA_NON_CRITICAL_UPDATE", "修改非关键要素", true),
    /** 备案列表与场景计数查询 */
    BA_LIST("BA_LIST", "备案列表与场景计数查询", false),
    /** 当前企业任务总体计数查询 */
    BA_COUNT("BA_COUNT", "当前企业任务总体计数查询", false),
    /** 备案详情查询 */
    BA_DETAIL("BA_DETAIL", "备案详情查询", false),
    /** 证件号码判重 */
    BA_CHECK_DUP("BA_CHECK_DUP", "证件号码判重", false),
    /** 证件照片上传/替换 */
    BA_PHOTO_UPLOAD("BA_PHOTO_UPLOAD", "证件照片上传", true),
    /** 证件照片查看 */
    BA_PHOTO_VIEW("BA_PHOTO_VIEW", "证件照片查看", false);

    /** 功能号 */
    private final String code;

    /** 功能名称 */
    private final String name;

    /** 是否写操作（写操作参与幂等控制） */
    private final boolean write;

    BjtsBizCodeEnum(String code, String name, boolean write) {
        this.code = code;
        this.name = name;
        this.write = write;
    }

    /**
     * 按功能号获取枚举，未匹配返回 null
     */
    public static BjtsBizCodeEnum getByCode(String code) {
        if (code == null) {
            return null;
        }
        for (BjtsBizCodeEnum item : values()) {
            if (item.code.equals(code)) {
                return item;
            }
        }
        return null;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isWrite() {
        return write;
    }
}
