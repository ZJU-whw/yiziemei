package com.tl.bjts.swgl.cxfw.model;

/**
 * 说明：业务员备案管理（一期）企业端 RPC 结果码
 * 说明：0/101/102/103/9999 为顶层通用码，3001~3011 为批量明细中的细分码
 * 作者：Mamf
 * 日期：2026-11-10
 */
public enum BjtsRpcResultCode {

    // ====================== 顶层通用码 ======================
    /** 成功 */
    SUCCESS(0, "成功"),
    /** 参数校验失败 */
    PARAM_ERROR(101, "参数校验失败"),
    /** 状态冲突（数据已被他人修改） */
    STATUS_CONFLICT(102, "数据状态已变更，请刷新后重试"),
    /** 业务规则拒绝 */
    BIZ_REJECT(103, "业务规则拒绝"),
    /** 系统异常 */
    SYSTEM_ERROR(9999, "系统异常，请稍后重试"),

    // ====================== 批量明细细分码 ======================
    /** 必填字段为空 */
    FIELD_EMPTY(3001, "必填字段不能为空"),
    /** 字段格式不正确 */
    FIELD_FORMAT_ERROR(3002, "字段格式不正确"),
    /** 证件号码在本企业已存在备案记录 */
    ZJHM_DUPLICATE(3003, "证件号码已存在备案记录"),
    /** 当前备案状态不允许该操作 */
    STATUS_NOT_ALLOW(3004, "当前状态不允许该操作"),
    /** 已存在待受理的回退申请 */
    RETURN_APPLY_EXISTS(3005, "已存在待受理的回退申请"),
    /** 乐观锁版本不一致 */
    VERSION_CONFLICT(3006, "数据已被修改，请重新刷新数据后再操作"),
    /** 超出批量上限 */
    BATCH_OVER_LIMIT(3007, "超出批量提交上限"),
    /** 证件照片缺失或不符合要求 */
    PHOTO_MISSING(3008, "证件照片未上传或不符合要求"),
    /** 照片跨企业复用（本期不启用） */
    PHOTO_CROSS_COMPANY(3009, "照片已被其他企业使用，不可跨企业复用"),
    /** 记录不存在或不属于当前企业 */
    RECORD_NOT_FOUND(3010, "记录不存在或不属于当前企业"),
    /** 跟单员证件号码重复 */
    GDY_ZJHM_DUPLICATE(3011, "跟单员证件号码重复");

    private final int code;

    private final String msg;

    BjtsRpcResultCode(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public static BjtsRpcResultCode getByCode(int code) {
        for (BjtsRpcResultCode item : values()) {
            if (item.code == code) {
                return item;
            }
        }
        return null;
    }

    public int getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}
