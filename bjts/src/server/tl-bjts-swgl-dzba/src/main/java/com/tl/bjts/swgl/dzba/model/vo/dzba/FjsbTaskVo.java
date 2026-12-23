package com.tl.bjts.swgl.dzba.model.vo.dzba;

import java.util.Date;

/**
 * @description 附件申报任务查询视图对象
 * @author: Mamf
 * @date: 2025/2/25 10:40
 */
public class FjsbTaskVo {

    private String nsrsbh;

    private String nsrmc;

    private String sbywDm;

    private String sbywMc;

    private String lcswsxMc;

    private String lcswsxDm;

    private String ssq;

    private String sbpc;

    private Date qdsj;

    private int fjsl;

    private String blhj; //办理环节

    private String lcslid;

    private Long sbid;

    private String ffbz;

    public String getFfbz() {
        return this.ffbz;

    }

    public void setFfbz(String ffbz) {
        this.ffbz = ffbz;
    }

    public Long getSbid() {
        return this.sbid;

    }

    public void setSbid(Long sbid) {
        this.sbid = sbid;
    }

    public String getNsrsbh() {
        return this.nsrsbh;

    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getNsrmc() {
        return this.nsrmc;

    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getSbywDm() {
        return this.sbywDm;

    }

    public void setSbywDm(String sbywDm) {
        this.sbywDm = sbywDm;
    }

    public String getSbywMc() {
        return this.sbywMc;

    }

    public void setSbywMc(String sbywMc) {
        this.sbywMc = sbywMc;
    }

    public String getLcswsxMc() {
        return this.lcswsxMc;

    }

    public void setLcswsxMc(String lcswsxMc) {
        this.lcswsxMc = lcswsxMc;
    }

    public String getLcswsxDm() {
        return this.lcswsxDm;

    }

    public void setLcswsxDm(String lcswsxDm) {
        this.lcswsxDm = lcswsxDm;
    }

    public String getSsq() {
        return this.ssq;

    }

    public void setSsq(String ssq) {
        this.ssq = ssq;
    }

    public String getSbpc() {
        return this.sbpc;

    }

    public void setSbpc(String sbpc) {
        this.sbpc = sbpc;
    }

    public Date getQdsj() {
        return this.qdsj;

    }

    public void setQdsj(Date qdsj) {
        this.qdsj = qdsj;
    }

    public int getFjsl() {
        return this.fjsl;

    }

    public void setFjsl(int fjsl) {
        this.fjsl = fjsl;
    }

    public String getBlhj() {
        return this.blhj;

    }

    public void setBlhj(String blhj) {
        this.blhj = blhj;
    }

    public String getLcslid() {
        return this.lcslid;

    }

    public void setLcslid(String lcslid) {
        this.lcslid = lcslid;
    }
}
