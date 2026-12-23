package com.tl.bjts.swgl.cxfw.model.vo.cockpit;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/1/5 9:11
 * @description：
 */
public class CockpitHgckInfoZzVO {

    /**
     * 经济组织
     */
    private String zzMc;

    /**
     * 出口额（万美元）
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
     * 退免税额
     */
    private BigDecimal tmse;

    /**
     * 退免税额占比
     */
    private BigDecimal tmseZb;

    /**
     * 上期退免税额
     */
    private BigDecimal sqTmse;

    /**
     * 退免税额同比
     */
    private BigDecimal tmseTb;

    public String getZzMc() {
        return zzMc;
    }

    public void setZzMc(String zzMc) {
        this.zzMc = zzMc;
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

    public BigDecimal getTmse() {
        return tmse;
    }

    public void setTmse(BigDecimal tmse) {
        this.tmse = tmse;
    }

    public BigDecimal getTmseZb() {
        return tmseZb;
    }

    public void setTmseZb(BigDecimal tmseZb) {
        this.tmseZb = tmseZb;
    }

    public BigDecimal getSqTmse() {
        return sqTmse;
    }

    public void setSqTmse(BigDecimal sqTmse) {
        this.sqTmse = sqTmse;
    }

    public BigDecimal getTmseTb() {
        return tmseTb;
    }

    public void setTmseTb(BigDecimal tmseTb) {
        this.tmseTb = tmseTb;
    }
}
