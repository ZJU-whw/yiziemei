package com.tl.bjts.swgl.cxfw.model.vo.cockpit;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/1/5 9:11
 * @description：
 */
public class CockpitHgckInfoDqVO {

    /**
     * 地区
     */
    private String area;

    /**
     * 出口额（万美元）
     */
    private BigDecimal ckeUsd;

    /**
     * 出口额占比
     */
    private BigDecimal ckeZb;

    /**
     * 上期出口额
     */
    private BigDecimal ckeUsdLast;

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
    private BigDecimal tmseLast;

    /**
     * 退免税额同比
     */
    private BigDecimal tmseTb;

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public BigDecimal getCkeUsd() {
        return ckeUsd;
    }

    public void setCkeUsd(BigDecimal ckeUsd) {
        this.ckeUsd = ckeUsd;
    }

    public BigDecimal getCkeZb() {
        return ckeZb;
    }

    public void setCkeZb(BigDecimal ckeZb) {
        this.ckeZb = ckeZb;
    }

    public BigDecimal getCkeUsdLast() {
        return ckeUsdLast;
    }

    public void setCkeUsdLast(BigDecimal ckeUsdLast) {
        this.ckeUsdLast = ckeUsdLast;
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

    public BigDecimal getTmseLast() {
        return tmseLast;
    }

    public void setTmseLast(BigDecimal tmseLast) {
        this.tmseLast = tmseLast;
    }

    public BigDecimal getTmseTb() {
        return tmseTb;
    }

    public void setTmseTb(BigDecimal tmseTb) {
        this.tmseTb = tmseTb;
    }
}
