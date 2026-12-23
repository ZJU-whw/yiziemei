package com.tl.bjts.swgl.dzba.model.bo;

/**
 * @author : likun
 * @description : 拷贝自tl-common-ext（2.2.0-SANPSHOT）中的SelParamInfo
 * @date : 2026/5/7 17:14
 */
public class SelParamInfo {
    private String selKey;
    private String selValue;

    public SelParamInfo() {
    }

    public String getSelKey() {
        return this.selKey;
    }

    public void setSelKey(String selKey) {
        this.selKey = selKey;
    }

    public String getSelValue() {
        return this.selValue;
    }

    public void setSelValue(String selValue) {
        this.selValue = selValue;
    }

    public String toString() {
        return "SelParamInfo{selKey='" + this.selKey + '\'' + ", selValue='" + this.selValue + '\'' + '}';
    }
}
