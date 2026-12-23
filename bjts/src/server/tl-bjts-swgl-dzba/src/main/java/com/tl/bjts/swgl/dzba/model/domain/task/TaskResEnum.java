package com.tl.bjts.swgl.dzba.model.domain.task;

/**
 * @描述: 任务响应枚举
 * @作者: likun
 * @时间: 2021/3/18 12:07
 */
public enum TaskResEnum {

    SUCCESS("000", "Success"),
    REQUEST_EMPTY("001", "请求参数为空"),
    QUERY_EMPTY("002", "数据库中没有查询到数据"),
    TQCS_MAX_LIMIT("003", "超过最大的提取次数"),
    BIZ_ERROR("004", "处理异常"),
    ;
    private String code;

    private String msg;

    TaskResEnum(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
