package com.tl.bjts.swgl.dzba.model;

/**
 * Created by wzy on 12/3/15.
 */
public enum ResultCode {

    OK(0, "Success"),
    INSPECT_RELEASE_DULP(100, "温馨提醒："),
    AUTH_ERROR(400, "未授权"),
    NO_LOGIN(401, "用户未登录"),
    PERMISSION_DENIED(403, "无访问权限"),

    EXCEL_TOO_MANY(410,"Excel导出数据量太大，无法导出！"),
    EXCEL_ISEMPTY(411,"Excel导出数据不能为空！"),
    EXCEL_IMPORT_ISEMPTY(412,"Excel导入数据不能为空！"),
    ERROR_FILE_TYPE(1200,"不支持的文件类型"),
    SERVICE_BUSY(500, "服务忙，请稍后再试"),
    SERVICE_ERROR(501, "服务不可用，请稍后再试"),
    REQ_FORMAT_ERROR(600, "请求参数格式错误"),
    REQ_DATA_ERROR(601,"请求参数错误"),
    VALID_SBBDM(602,"无效的申报表代码"),
    FILE_NUM_LIMIT(605,"单笔业务附件上传数量已达上限！"),

    APP_BIZ_ERROR(701,"业务异常"),
    APP_UPDATE_ERROR(702,"更新不成功"),
    FILE_NOT_EXIST(703,"请求的文件不存在"),
    FILE_WRITE2DISK_ERROR(704,"文件写入磁盘失败"),
    FILE_WRITE2TABLE_ERROR(705,"文件写入扩展表失败"),
    FILE_READFROMDISK_ERROR(706,"文件从磁盘读取失败"),
    FILE_PATH_INVALID(707,"文件存储路径为空"),
    FILE_STREAM_GET_FAILED(708,"从存储获取文件流失败"),

    DZSWJ_ZNHD_UPLOAD_FLAG_ERROR(802,"请求参数错误（无效的标识）"),
    DZSWJ_ZNHD_UPLOAD_NSRSBH_ERROR(802,"请求参数错误（无效的企业标识）"),
    DZSWJ_ZNHD_UPLOAD_DATA_ERROR(803,"请求参数错误（无效数据）"),
    /*
    业务错误代码请从1000开始，不同的业务类型使用不同区间的业务代码
     */
     BIZ_REQPARAM_ERROR(1001,"请求参数有误"),
    BIZ_REQPARAM_EMPTY(1002,"请求参数不能为空"),
    BIZ_SBXXHZ_NOT_EXIST_JSXT(1003,"根据登记序号、所属时期、申报批次从金三查询的数据为空"),
    IMPORT_EXCEL_DATE(1203,"日期类型格式不匹配"),

    FILE_CONTENT_EMPTY(603,"上传文件为空"),
    FILE_BYTES_EMPTY(603,"上传文件流为空"),
    FILE_NOT_PDF(604,"上传文件必须为pdf文件"),
    ;


    private final int code;

    private final String msg;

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
