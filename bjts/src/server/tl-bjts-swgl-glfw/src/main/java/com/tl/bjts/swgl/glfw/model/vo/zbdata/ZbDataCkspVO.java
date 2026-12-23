package com.tl.bjts.swgl.glfw.model.vo.zbdata;

import java.io.Serializable;
import java.math.BigDecimal;

public class ZbDataCkspVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 国别代码
     */
    private String spdm;

    /**
     * 商品名称
     */
    private String spmc;

    /**
     * 出口额USD
     */
    private BigDecimal ckeusd;

    /**
     * 出口额
     */
    private BigDecimal ckermb;

    /**
     * 出口单价
     */
    private BigDecimal ckdj;

    /**
     * 出口数量
     */
    private String cksl;

    /**
     * 敏感标志
     */
    private String mgbz;

    public String getSpdm() {
        return spdm;
    }

    public void setSpdm(String spdm) {
        this.spdm = spdm;
    }

    public String getSpmc() {
        return spmc;
    }

    public void setSpmc(String spmc) {
        this.spmc = spmc;
    }

    public BigDecimal getCkeusd() {
        return ckeusd;
    }

    public void setCkeusd(BigDecimal ckeusd) {
        this.ckeusd = ckeusd;
    }

    public BigDecimal getCkermb() {
        return ckermb;
    }

    public void setCkermb(BigDecimal ckermb) {
        this.ckermb = ckermb;
    }

    public BigDecimal getCkdj() {
        return ckdj;
    }

    public void setCkdj(BigDecimal ckdj) {
        this.ckdj = ckdj;
    }

    public String getCksl() {
        return cksl;
    }

    public void setCksl(String cksl) {
        this.cksl = cksl;
    }

    public String getMgbz() {
        return mgbz;
    }

    public void setMgbz(String mgbz) {
        this.mgbz = mgbz;
    }
}
