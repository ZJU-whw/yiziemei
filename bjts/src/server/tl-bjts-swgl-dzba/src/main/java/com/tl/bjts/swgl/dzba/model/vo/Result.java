package com.tl.bjts.swgl.dzba.model.vo;

/**
 * @Description: 调用税务签章操作返回
 * @Author 王兆阳
 * @Date 2022/1/24 16:21
 * @Version 1.0
 */
public class Result {
    // 000000成功
    private String resultCode;
    private String resultMsg;
    private String resultObj;

    public String getResultCode() {
        return resultCode;
    }

    public void setResultCode(String resultCode) {
        this.resultCode = resultCode;
    }

    public String getResultMsg() {
        return resultMsg;
    }

    public void setResultMsg(String resultMsg) {
        this.resultMsg = resultMsg;
    }

    public String getResultObj() {
        return resultObj;
    }

    public void setResultObj(String resultObj) {
        this.resultObj = resultObj;
    }
}
