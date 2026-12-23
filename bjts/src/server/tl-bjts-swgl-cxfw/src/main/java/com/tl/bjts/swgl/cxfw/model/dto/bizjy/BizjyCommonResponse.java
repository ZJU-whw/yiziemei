package com.tl.bjts.swgl.cxfw.model.dto.bizjy;

import java.io.Serializable;

/**
 * @description 便捷退税系统通用响应DTO
 * @author: auto-generated
 * @date: 2026-04-20
 **/
public class BizjyCommonResponse<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 响应码：0=成功，其他=失败
     */
    private Integer code;

    /**
     * 提示信息
     */
    private String message;

    /**
     * 业务数据
     */
    private T data;

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    /**
     * 判断是否成功
     */
    public boolean isSuccess() {
        return code != null && code == 0;
    }

    @Override
    public String toString() {
        return "BizjyCommonResponse{" +
                "code=" + code +
                ", message='" + message + '\'' +
                ", data=" + data +
                '}';
    }
}
