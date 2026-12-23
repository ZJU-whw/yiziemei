package com.tl.bjts.swgl.glfw.model.vo.zbdata;

import java.io.Serializable;
import java.math.BigDecimal;

public class ZbDataCkgbVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 国别代码
     */
    private String gbDm;

    /**
     * 国别名称
     */
    private String gbMc;

    /**
     * 出口额USD
     */
    private BigDecimal ckeusd;

    /**
     * 出口额
     */
    private BigDecimal ckermb;

    /**
     * 口岸数量
     */
    private String kasl;

    /**
     * 申报单位数量
     */
    private String sbdwsl;

    /**
     * 运输方式数量
     */
    private String ysfssl;

    /**
     * 敏感标志
     */
    private String mgbz;

    public String getGbDm() {
        return gbDm;
    }

    public void setGbDm(String gbDm) {
        this.gbDm = gbDm;
    }

    public String getGbMc() {
        return gbMc;
    }

    public void setGbMc(String gbMc) {
        this.gbMc = gbMc;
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

    public String getKasl() {
        return kasl;
    }

    public void setKasl(String kasl) {
        this.kasl = kasl;
    }

    public String getSbdwsl() {
        return sbdwsl;
    }

    public void setSbdwsl(String sbdwsl) {
        this.sbdwsl = sbdwsl;
    }

    public String getYsfssl() {
        return ysfssl;
    }

    public void setYsfssl(String ysfssl) {
        this.ysfssl = ysfssl;
    }

    public String getMgbz() {
        return mgbz;
    }

    public void setMgbz(String mgbz) {
        this.mgbz = mgbz;
    }
}
