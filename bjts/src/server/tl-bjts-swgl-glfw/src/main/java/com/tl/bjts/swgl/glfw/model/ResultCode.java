package com.tl.bjts.swgl.glfw.model;

/**
 * Created by wzy on 12/3/15.
 */
public enum ResultCode {

    OK(0, "Success"),
    AUTH_ERROR(400, "未授权"),
//    AUTH_ERROR(402, ""),
    NO_LOGIN(401, "用户未登录"),
    ERROR_CAPTCHA(402, "手机验证码错误"),
    PERMISSION_DENIED(403, "无访问权限"),
    USER_NOT_FOUND(404,"该用户不存在"),
    PASSWORD_IS_NOT_MATCH_OLD(405,"原密码不正确"),
    TWICE_PASSWORD_IS_NOT_MATCH(406,"两次输入的新密码不一致"),
    LOGIN_TYPE_NOT_SUPPORT(407,"当前登录方式不支持您现在的操作！"),
    PASSWORD_IS_SIMPALE(408,"密码过于简单，请设置密码长度大于等于六位，且包含大写字母、小写字母、阿拉伯数字、特殊符号（@、#、$、%、_）四种类型中的三种及以上"),
    ALREADY_HAS_PWD(409,"当前已经设置了密码，请前往修改密码！"),
    EXCEL_TOO_MANY(410,"Excel导出数据量太大，无法导出！"),
    EXCEL_ISEMPTY(411,"Excel导出数据不能为空！"),
    ERROR_FILE_TYPE(1200,"不支持的文件类型"),
    SERVICE_BUSY(500, "服务忙，请稍后再试"),
    SERVICE_ERROR(501, "服务不可用，请稍后再试"),
    REQ_FORMAT_ERROR(600, "请求参数格式错误"),
    REQ_DATA_ERROR(601,"请求参数错误"),
    CHECK_INPUT_RIGHT(602,"请检查输入是否正确"),
    REQ_DATA_EMPTT(603,"请求参数不能为空"),
    IMPORT_EXCEL_DATE(1203,"日期类型格式不匹配"),
    APP_BIZ_ERROR(701,"业务异常"),
    DATA_PARAM(801, "数据异常"),
    TSEYC_TJWC_CHECK(900, "当期数据已经统计完成"),
    RPC_ISVALID_NOROLES(1001,"尚未拥有该角色"),
    RPC_ISVALID_NOPER(1002,"请用公司账号授权"),
    RPC_ISVALID_NOBUSSNIESS(1003,"服务已过期请尽快续费"),
    IMPORT_EXCEL_FAILED(1004,"导入失败");


    /*
    业务错误代码请从1000开始，不同的业务类型使用不同区间的业务代码
     */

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
