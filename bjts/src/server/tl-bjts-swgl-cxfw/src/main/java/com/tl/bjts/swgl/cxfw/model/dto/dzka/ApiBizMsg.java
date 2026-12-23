package com.tl.bjts.swgl.cxfw.model.dto.dzka;

import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;

import java.util.Date;

public class ApiBizMsg {

    /**
     * 用户的应用标识
     */
    @NotEmpty
    private String appId;

    /**
     * 请求内容中body部分
     */
    @NotEmpty
    private String content;

    @NotEmpty
    private String bizCode;

    @NotEmpty
    @MaxLength(length = 50)
    private String bizId;

    @NotEmpty
    private String timestamp;

    @NotEmpty
    private String sign;

    private String response;

    private Date reqtime;

    private Date rsptime;

    private String clientIp;

    private String swjgdm;

    private String base64Content;

    public String getBase64Content() {
        return this.base64Content;

    }

    public void setBase64Content(String base64Content) {
        this.base64Content = base64Content;
    }

    public String getSwjgdm() {
        return this.swjgdm;

    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getClientIp() {
        return this.clientIp;

    }

    public void setClientIp(String clientIp) {
        this.clientIp = clientIp;
    }

    public String getAppId() {
        return this.appId;

    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public String getContent() {
        return this.content;

    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getBizCode() {
        return this.bizCode;

    }

    public void setBizCode(String bizCode) {
        this.bizCode = bizCode;
    }

    public String getBizId() {
        return this.bizId;

    }

    public void setBizId(String bizId) {
        this.bizId = bizId;
    }

    public String getTimestamp() {
        return this.timestamp;

    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getSign() {
        return this.sign;

    }

    public void setSign(String sign) {
        this.sign = sign;
    }

    public String getResponse() {
        return this.response;

    }

    public void setResponse(String response) {
        this.response = response;
    }

    public Date getReqtime() {
        return this.reqtime;

    }

    public void setReqtime(Date reqtime) {
        this.reqtime = reqtime;
    }

    public Date getRsptime() {
        return this.rsptime;

    }

    public void setRsptime(Date rsptime) {
        this.rsptime = rsptime;
    }
}
