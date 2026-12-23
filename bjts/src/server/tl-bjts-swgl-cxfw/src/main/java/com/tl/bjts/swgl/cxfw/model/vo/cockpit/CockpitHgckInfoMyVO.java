package com.tl.bjts.swgl.cxfw.model.vo.cockpit;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/1/5 9:11
 * @description：
 */
public class CockpitHgckInfoMyVO {

    /**
     * 贸易方式代码
     */
    private String myfsDm;

    /**
     * 贸易方式名称
     */
    private String myfsMc;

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

    /**
     * 退税额
     */
    private BigDecimal tse;

    /**
     * 退税额占比
     */
    private BigDecimal tseZb;

    /**
     * 上期退税额
     */
    private BigDecimal sqTse;

    /**
     * 退税额同比
     */
    private BigDecimal tseTb;

    public String getMyfsDm() {
        return myfsDm;
    }

    public void setMyfsDm(String myfsDm) {
        this.myfsDm = myfsDm;
    }

    public String getMyfsMc() {
        return myfsMc;
    }

    public void setMyfsMc(String myfsMc) {
        this.myfsMc = myfsMc;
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

    public BigDecimal getTse() {
        return tse;
    }

    public void setTse(BigDecimal tse) {
        this.tse = tse;
    }

    public BigDecimal getTseZb() {
        return tseZb;
    }

    public void setTseZb(BigDecimal tseZb) {
        this.tseZb = tseZb;
    }

    public BigDecimal getSqTse() {
        return sqTse;
    }

    public void setSqTse(BigDecimal sqTse) {
        this.sqTse = sqTse;
    }

    public BigDecimal getTseTb() {
        return tseTb;
    }

    public void setTseTb(BigDecimal tseTb) {
        this.tseTb = tseTb;
    }
}
