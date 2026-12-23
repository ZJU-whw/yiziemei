package com.tl.bjts.fetch.data.model;

/**
 * Created by wzy on 12/3/15.
 */
public enum ResultCode {

    OK(0, "Success"),
    AUTH_ERROR(400, "未授权"),
    AUTHEN_ERROR(401, "未登录"),
    SERVICE_ERROR(501, "服务不可用，请稍后再试"),
    INVALID_PARAM(1001, "参数错误"),
    DATA_PARAM(801, "数据异常"),
    PERMISSION_DENIED(1002, "权限异常"),
    REQUEST_TOO_FREQUENCY(1003, "请求太频繁"),
    REQUEST_ERROR(1004, "请求失败"),
    LOGIN_ERROR(2001, "用户不存在或密码错误"),
    APP_UNKNOWN_ERROR(9001,"未知错误"),
    APP_BIZ_LCSLID_ERROR(3001,"申报流程异常"),
    APP_BIZ_ERROR(7001,"业务异常"),
    ERROR_FILE_TYPE(7002,"不支持的文件类型"),
    SWJG_NOT_IN_AUTH(7003,"权限外的税务机关"),
    IMPORT_EXCEL_FAILED(7004,"Excel文件导入失败,请确认导入数据没有缺漏、重复"),
    PRIMARY_KEY_EXIST(7005,"插入数据业务主键已存在"),
    GET_PRIMARYKEY_ERROR(7006, "获取主键出错");

    private int code;

    private String msg;

    ResultCode(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public int getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }

}
