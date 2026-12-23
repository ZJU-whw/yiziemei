package com.tl.bjts.swgl.cxfw.model.vo.cockpit;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/1/5 9:11
 * @description：
 */
public class CockpitHgckInfoKaVO {

    /**
     * 国别代码
     */
    private String gbdm;

    /**
     * 海关名称
     */
    private String hgmc;

    /**
     * 出口额
     */
    private BigDecimal cke;

    /**
     * 出口额占比
     */
    private BigDecimal ckeZb;

    /**
     * 上期出口额
     */
    private BigDecimal sqCke;

    /**
     * 出口额同比
     */
    private BigDecimal ckeTb;

    public String getGbdm() {
        return gbdm;
    }

    public void setGbdm(String gbdm) {
        this.gbdm = gbdm;
    }

    public String getHgmc() {
        return hgmc;
    }

    public void setHgmc(String hgmc) {
        this.hgmc = hgmc;
    }

    public BigDecimal getCke() {
        return cke;
    }

    public void setCke(BigDecimal cke) {
        this.cke = cke;
    }

    public BigDecimal getCkeZb() {
        return ckeZb;
    }

    public void setCkeZb(BigDecimal ckeZb) {
        this.ckeZb = ckeZb;
    }

    public BigDecimal getSqCke() {
        return sqCke;
    }

    public void setSqCke(BigDecimal sqCke) {
        this.sqCke = sqCke;
    }

    public BigDecimal getCkeTb() {
        return ckeTb;
    }

    public void setCkeTb(BigDecimal ckeTb) {
        this.ckeTb = ckeTb;
    }
}
