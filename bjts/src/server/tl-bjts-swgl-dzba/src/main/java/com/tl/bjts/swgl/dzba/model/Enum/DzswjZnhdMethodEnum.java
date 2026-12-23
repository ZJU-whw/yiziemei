package com.tl.bjts.swgl.dzba.model.Enum;

/**
 * @author : likun
 * @description : 电子税务局征纳互动方法枚举
 * @date : 2026/7/27 10:43
 */
public enum DzswjZnhdMethodEnum {
    // ==================== 用户信息 ====================
    DZBA_NSRXX_GET("dzba.nsrxx.get", "获取备案单证用户信息"),

    // ==================== 备案申请 ====================
    DZBA_APPLY_COMMIT("dzba.apply.commit", "保存备案用户信息"),

    // ==================== 备案任务 ====================
    DZBA_RECORD_LIST("dzba.record.list", "查询备案任务列表"),
    DZBA_RECORD_BAZT_UPDATE("dzba.record.bazt.update", "更新备案任务状态"),
    DZBA_RECORD_DOWNLOAD("dzba.record.download", "下载备案任务"),

    // ==================== 日常核查 ====================
    DZBA_DAILY_LIST("dzba.daily.list", "查询日常审单核查任务列表"),
    DZBA_CATALOG_VIEW("dzba.catalog.view", "查看报关单备案目录"),

    // ==================== 单证管理 ====================
    DZBA_FILE_UPLOAD("dzba.file.upload", "上传单证"),
    DZBA_FILE_DELETE("dzba.file.delete", "删除单证"),

    // ==================== 核查报送 ====================
    DZBA_INSPECT_COMMIT("dzba.inspect.commit", "核查任务报送"),

    // ==================== 年度项目 ====================
    DZBA_YEAR_PROJECT_LIST("dzba.year.project.list", "查询年度单证核查项目列表"),
    DZBA_YEAR_BUSINESS_LIST("dzba.year.business.list", "查询年度单证核查业务列表"),
    DZBA_PROJECT_FILE("dzba.project.file", "查看税务事项通知书");

    /**
     * 接口方法名（实际请求的 value）
     */
    private final String method;

    /**
     * 接口中文描述（便于日志打印和调试）
     */
    private final String description;

    DzswjZnhdMethodEnum(String method, String description) {
        this.method = method;
        this.description = description;
    }

    public String getMethod() {
        return method;
    }

    public String getDescription() {
        return description;
    }

    /**
     * 根据 method 值反向获取枚举（用于解析返回结果或日志反查）
     */
    public static DzswjZnhdMethodEnum fromMethod(String method) {
        if (method == null || method.isEmpty()) {
            return null;
        }
        for (DzswjZnhdMethodEnum value : values()) {
            if (value.method.equals(method)) {
                return value;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return this.method;
    }
}
