package com.tl.bjts.swgl.dzba.model.domain.trigger;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 备案任务基础信息
 * @作者: likun
 * @时间: 2021/3/18 19:00
 */
public class RecordBaseInfo {
    private Long sbid;
    private BigDecimal nsrdzdah;
    private String sbywzl;
    private String sbnypc;
    private Date sbrq;
    private Date slrq;
    private String nsrsbh;
    private String nsrmc;
    private String swjgDm;
    //业务主键，
    // 对于从金三取数是：纳税人识别号|申报业务种类代码|所属时期|申报批次，
    // 对于从tl_bjts用户取数是：sbid|登记序号
    private String busikey;

    private String djxh;//金三登记序号
    private String sssq; // 所属时期
    private String sbpc; // 申报批次

    public Long getSbid() {
        return sbid;
    }

    public void setSbid(Long sbid) {
        this.sbid = sbid;
    }

    public String getSbywzl() {
        return sbywzl;
    }

    public void setSbywzl(String sbywzl) {
        this.sbywzl = sbywzl;
    }

    public String getSbnypc() {
        return sbnypc;
    }

    public void setSbnypc(String sbnypc) {
        this.sbnypc = sbnypc;
    }

    public Date getSbrq() {
        return sbrq;
    }

    public void setSbrq(Date sbrq) {
        this.sbrq = sbrq;
    }

    public Date getSlrq() {
        return slrq;
    }

    public void setSlrq(Date slrq) {
        this.slrq = slrq;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public BigDecimal getNsrdzdah() {
        return nsrdzdah;
    }

    public void setNsrdzdah(BigDecimal nsrdzdah) {
        this.nsrdzdah = nsrdzdah;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getBusikey() {
        return busikey;
    }

    public void setBusikey(String busikey) {
        this.busikey = busikey;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getSssq() {
        return sssq;
    }

    public void setSssq(String sssq) {
        this.sssq = sssq;
    }

    public String getSbpc() {
        return sbpc;
    }

    public void setSbpc(String sbpc) {
        this.sbpc = sbpc;
    }
}
