package com.tl.bjts.swgl.dzba.model.vo.dzswj;

import com.tl.bjts.swgl.dzba.model.ResultCode;

/**
 * @author : likun
 * @description :  电子税务局（征纳互动）返回对象
 * @date : 2026/7/24 10:54
 */
public class DzswjZnhdV2VO {
    /**
     *  响应码 0表示成功 其他表示失败
     */
    private String code;
    /**
     *  响应信息
     */
    private String msg;
    /**
     *  响应数据
     *  JSON格式的业务报文，以Base64编码
     */
    private String data;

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

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public DzswjZnhdV2VO() {
        this.code = String.valueOf(ResultCode.OK.getCode());
        this.msg = ResultCode.OK.getMsg();
    }

    public DzswjZnhdV2VO(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public DzswjZnhdV2VO(String code, String msg, String data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    @Override
    public String toString() {
        return "DzswjZnhdV2VO{" +
                "code='" + code + '\'' +
                ", msg='" + msg + '\'' +
                ", data='" + data + '\'' +
                '}';
    }
}
