package com.tl.bjts.swgl.cxfw.model.dto.tzapi;

import com.tl.bjts.swgl.cxfw.model.dto.dzka.DzkaResultCode;

/**
 * @description 接口响应对象
 * @author: Mamf
 * @date: 2025/10/11 14:16
 */
public class DzReponseData{
    /**
     * 返回status存放code
     */
    private String status;

    private String message;

    private Object data;

    public Object getData() {
        return this.data;

    }

    public void setData(Object data) {
        this.data = data;
    }

    public String getStatus() {
        return this.status;

    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return this.message;

    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setResultCode(DzkaResultCode resultCode) {
        this.status = resultCode.getCode();
        this.message= resultCode.getMsg();
    }

    public void setResultMessage(DzkaResultCode resultCode) {
        this.status = resultCode.getCode();
        this.message= resultCode.getMsg();
    }

    public void setUndefineResultMessage(String  msg) {
        this.status ="1";
        this.message= msg;
    }

}
