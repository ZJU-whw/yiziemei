package com.tl.bjts.swgl.cxfw.model.vo.cockpit;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2022/12/16 16:17
 * @description：
 */
public class CockpitDzbaInfoVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 开通户数
     */
    private Long kths;

    /**
     * 开通户数占比
     */
    private BigDecimal kthsZb;

    /**
     * 备案户数
     */
    private Long bahs;

    /**
     * 备案户数占比
     */
    private BigDecimal bahsZb;

    /**
     * 核查笔数
     */
    private Long hcbs;

    /**
     * 核查退税额
     */
    private BigDecimal hcTse;

    /**
     * 问题笔数
     */
    private Long wtbs;

    /**
     * 问题退税额
     */
    private BigDecimal wtTse;

    /**
     * 申报户数
     */
    private Long sbhs;

    public Long getKths() {
        return kths;
    }

    public void setKths(Long kths) {
        this.kths = kths;
    }

    public BigDecimal getKthsZb() {
        return kthsZb;
    }

    public void setKthsZb(BigDecimal kthsZb) {
        this.kthsZb = kthsZb;
    }

    public Long getBahs() {
        return bahs;
    }

    public void setBahs(Long bahs) {
        this.bahs = bahs;
    }

    public BigDecimal getBahsZb() {
        return bahsZb;
    }

    public void setBahsZb(BigDecimal bahsZb) {
        this.bahsZb = bahsZb;
    }

    public Long getHcbs() {
        return hcbs;
    }

    public void setHcbs(Long hcbs) {
        this.hcbs = hcbs;
    }

    public BigDecimal getHcTse() {
        return hcTse;
    }

    public void setHcTse(BigDecimal hcTse) {
        this.hcTse = hcTse;
    }

    public Long getWtbs() {
        return wtbs;
    }

    public void setWtbs(Long wtbs) {
        this.wtbs = wtbs;
    }

    public BigDecimal getWtTse() {
        return wtTse;
    }

    public void setWtTse(BigDecimal wtTse) {
        this.wtTse = wtTse;
    }

    public Long getSbhs() {
        return sbhs;
    }

    public void setSbhs(Long sbhs) {
        this.sbhs = sbhs;
    }
}
