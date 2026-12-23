package com.tl.bjts.swgl.dzba.model.dto.file.inner;

/**
 * @author :wanglintao
 * @description :
 * @date :2025/1/14 20:32
 */
public class BaseContentSubDTO {

    private String bizId;

    private String content;

    private String nsrdzdah;

    private String nsrsbh;

    private String transno;

    private String sourceService;

    public String getBizId() {
        return bizId;
    }

    public void setBizId(String bizId) {
        this.bizId = bizId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getNsrdzdah() {
        return nsrdzdah;
    }

    public void setNsrdzdah(String nsrdzdah) {
        this.nsrdzdah = nsrdzdah;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getTransno() {
        return transno;
    }

    public void setTransno(String transno) {
        this.transno = transno;
    }

    public String getSourceService() {
        return sourceService;
    }

    public void setSourceService(String sourceService) {
        this.sourceService = sourceService;
    }

    @Override
    public String toString() {
        return "BaseContentSubDTO{" +
                "bizId='" + bizId + '\'' +
                ", content='" + content + '\'' +
                ", nsrdzdah='" + nsrdzdah + '\'' +
                ", nsrsbh='" + nsrsbh + '\'' +
                ", transno='" + transno + '\'' +
                ", sourceService='" + sourceService + '\'' +
                '}';
    }
}
