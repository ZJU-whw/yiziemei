package com.tl.bjts.swgl.cxfw.model.dto.dzka;


public enum DzkaResultCode {

    // ====================== 通用错误码 ======================
    SUCCESS("0", "调用成功"),
    UNDEFINED_ERROR("1", "失败"),

    // ====================== 入参校验错误码 ======================
    APP_PARAM_EMPTY("1000", "请求参数错误"),
    APP_ID_EMPTY("1050", "appId不能为空"),
    BIZ_CODE_EMPTY("1051", "bizCode不能为空"),
    BIZ_ID_EMPTY("1052", "bizId不能为空"),
    CONTENT_EMPTY("1053", "content不能为空"),
    TIMESTAMP_EMPTY("1054", "timestamp不能为空"),
    SIGN_EMPTY("1055", "sign不能为空"),

    // ====================== 权限与访问控制错误码 ======================
    SERVICE_NOT_OPEN("1061", "接口服务未开放"),
    ACCESS_PERMISSION_INSUFFICIENT("1062", "应用访问权限不足，请确认是否有调用该业务的权限"),
    BUSINESS_REQUEST_TOO_MANY("1063", "业务层当前请求数过多,请稍后再试"),
    ACCESS_DENIED("1064", "访问被拒绝"),
    DUPLICATE_SUBMIT("1065", "请不要重复提交"),
    GATEWAY_REQUEST_TOO_MANY("1066", "接入层当前请求数过多,请稍后再试"),
    SIGN_ERROR("1067", "数据签名错误"),
    REQUEST_TIMEOUT("1068", "请求超时"),
    CLIENT_IP_INCORRECT("1069", "APP对应的客户端IP不正确"),
    ROUTE_NOT_FOUND("1070", "路由地址未找到"),
    BUSINESS_BACKEND_TIMEOUT("1071", "后台业务请求超时"),
    EXCEED_CALL_LIMIT("1072", "超出业务调用次数限制"),
    BUSINESS_HTTP_STATUS_ERROR("1073", "业务层返回HTTP状态码错误"),

    // ====================== 报文与Token错误码 ======================
    REQUEST_FIELD_EMPTY("2201", "请求报文必填字段为空"),
    REQUEST_FORMAT_ERROR("2202", "请求报文格式错误"),
    TOKEN_VALIDATE_FAILED("2203", "token校验失败");

    /*
    业务错误代码请从1000开始，不同的业务类型使用不同区间的业务代码
     */

    private String code;

    private String msg;

    DzkaResultCode(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public String getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }

}
