package com.tl.bjts.swgl.dzba.model.dto.file.inner;

/**
 * @description 申报附件上传附加信息数据对象
 * @author: Mamf
 * @date: 2025/2/25 17:01
 */
public class SbfjDTO {

    private String lcslid;

    private String sbywDm;

    private String sbrq;

    private String sssq;

    private String sbpc;
    /**
     *  申报状态代码
     */
    private String sbztDm;

    public String getLcslid() {
        return this.lcslid;

    }

    public void setLcslid(String lcslid) {
        this.lcslid = lcslid;
    }

    public String getSbywDm() {
        return this.sbywDm;

    }

    public void setSbywDm(String sbywDm) {
        this.sbywDm = sbywDm;
    }

    public String getSbrq() {
        return this.sbrq;

    }

    public void setSbrq(String sbrq) {
        this.sbrq = sbrq;
    }

    public String getSssq() {
        return this.sssq;

    }

    public void setSssq(String sssq) {
        this.sssq = sssq;
    }

    public String getSbpc() {
        return this.sbpc;

    }

    public void setSbpc(String sbpc) {
        this.sbpc = sbpc;
    }

    public String getSbztDm() {
        return sbztDm;
    }

    public void setSbztDm(String sbztDm) {
        this.sbztDm = sbztDm;
    }

    @Override
    public String toString() {
        return "SbfjDTO{" +
                "lcslid='" + lcslid + '\'' +
                ", sbywDm='" + sbywDm + '\'' +
                ", sbrq='" + sbrq + '\'' +
                ", sssq='" + sssq + '\'' +
                ", sbpc='" + sbpc + '\'' +
                ", sbztDm='" + sbztDm + '\'' +
                '}';
    }
}
