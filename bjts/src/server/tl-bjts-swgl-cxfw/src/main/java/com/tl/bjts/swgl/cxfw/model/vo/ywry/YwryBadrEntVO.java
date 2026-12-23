package com.tl.bjts.swgl.cxfw.model.vo.ywry;

import java.math.BigDecimal;

/**
 * 说明：备案确认管理（税务端）关联企业清单出参
 * 说明：按业务员证件号码归集该业务员全部备案企业，并标注企业关联类型
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class YwryBadrEntVO {

    /**
     * 备案ID
     */
    private BigDecimal baId;

    /**
     * 纳税人识别号
     */
    private String nsrsbh;

    /**
     * 企业名称
     */
    private String qymc;

    /**
     * 企业登记序号
     */
    private String djxh;

    /**
     * 企业关联类型：1 三员关联 / 2 一般关联 / 空 未产生关联
     */
    private String qygllx;

    /**
     * 三员关联户数
     */
    private Integer sygsl;

    /**
     * 一般关联户数
     */
    private Integer ybgsl;

    public BigDecimal getBaId() {
        return baId;
    }

    public void setBaId(BigDecimal baId) {
        this.baId = baId;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getQymc() {
        return qymc;
    }

    public void setQymc(String qymc) {
        this.qymc = qymc;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getQygllx() {
        return qygllx;
    }

    public void setQygllx(String qygllx) {
        this.qygllx = qygllx;
    }

    public Integer getSygsl() {
        return sygsl;
    }

    public void setSygsl(Integer sygsl) {
        this.sygsl = sygsl;
    }

    public Integer getYbgsl() {
        return ybgsl;
    }

    public void setYbgsl(Integer ybgsl) {
        this.ybgsl = ybgsl;
    }
}
