package com.tl.bjts.fetch.data.model.dto;

/**
 * @Author：Mamf
 * @Date: 2018/7/11.
 * @Description:
 */
public class MqBaseDTO {

    private String bizid;

    private String content;

    private String retCode;

    private String retMessage;

    private String reqno;

    private String respno;

    private String exchangeName;

    private String queueName;

    private String nsrdzdah;

    public String getNsrdzdah() {
        return nsrdzdah;
    }

    public void setNsrdzdah(String nsrdzdah) {
        this.nsrdzdah = nsrdzdah;
    }

    public String getExchangeName() {
        return exchangeName;
    }

    public void setExchangeName(String exchangeName) {
        this.exchangeName = exchangeName;
    }

    public String getQueueName() {
        return queueName;
    }

    public void setQueueName(String queueName) {
        this.queueName = queueName;
    }

    public String getBizid() {
        return bizid;
    }

    public void setBizid(String bizid) {
        this.bizid = bizid;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getRetCode() {
        return retCode;
    }

    public void setRetCode(String retCode) {
        this.retCode = retCode;
    }

    public String getRetMessage() {
        return retMessage;
    }

    public void setRetMessage(String retMessage) {
        this.retMessage = retMessage;
    }

    public String getReqno() {
        return reqno;
    }

    public void setReqno(String reqno) {
        this.reqno = reqno;
    }

    public String getRespno() {
        return respno;
    }

    public void setRespno(String respno) {
        this.respno = respno;
    }
}
