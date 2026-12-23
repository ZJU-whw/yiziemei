package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/6/8 14:00
 * @description：
 */
public class TsgzSecACkqk {

    /**
     * 出口额
     */
    private BigDecimal cke;
    /**
     * 上年出口额
     */
    private BigDecimal sncke;
    /**
     * 出口额占比
     */
    private BigDecimal ckeZb;
    /**
     * 出口额同比
     */
    private BigDecimal ckeTb;

    public BigDecimal getCke() {
        return cke;
    }

    public void setCke(BigDecimal cke) {
        this.cke = cke;
    }

    public BigDecimal getSncke() {
        return sncke;
    }

    public void setSncke(BigDecimal sncke) {
        this.sncke = sncke;
    }

    public BigDecimal getCkeZb() {
        return ckeZb;
    }

    public void setCkeZb(BigDecimal ckeZb) {
        this.ckeZb = ckeZb;
    }

    public BigDecimal getCkeTb() {
        return ckeTb;
    }

    public void setCkeTb(BigDecimal ckeTb) {
        this.ckeTb = ckeTb;
    }
}
