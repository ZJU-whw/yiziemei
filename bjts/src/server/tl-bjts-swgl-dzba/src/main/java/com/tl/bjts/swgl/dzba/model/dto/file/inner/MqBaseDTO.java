package com.tl.bjts.swgl.dzba.model.dto.file.inner;

/**
 * @description: 用于调用远程服务时的传递对象 <br>
 * @date: 2020-04-02 16:25 <br>
 * @author: 王兆阳 <br>
 **/
public class MqBaseDTO {
    // 业务种类（用于mq）
    private String ywzlForMq;
    // 处理服务的来源
    private String sourceService;
    //纳税人识别号
    private String nsrsbh;
    //业务id
    private String bizid;
    //实际数据
    private String content;
    // 流水号
    private String transno;

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getYwzlForMq() {
        return ywzlForMq;
    }

    public void setYwzlForMq(String ywzlForMq) {
        this.ywzlForMq = ywzlForMq;
    }

    public String getSourceService() {
        return sourceService;
    }

    public void setSourceService(String sourceService) {
        this.sourceService = sourceService;
    }

    public String getBizid() {
        return bizid;
    }

    public void setBizid(String bizid) {
        this.bizid = bizid;
    }

    public String getTransno() {
        return transno;
    }

    public void setTransno(String transno) {
        this.transno = transno;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
