package com.tl.bjts.swgl.cxfw.model.vo.cockpit;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/1/4 17:35
 * @description：
 */
public class CockpitSbInfoSbVO {

    /**
     * 企业类型
     */
    private String qylx;

    /**
     * 备案户数
     */
    private Long bahs;

    /**
     * 申报户数
     */
    private Long sbhs;

    /**
     * 申报退免税额
     */
    private BigDecimal tmse;

    /**
     * 同比变动率
     */
    private BigDecimal tbRate;

    public String getQylx() {
        return qylx;
    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public Long getBahs() {
        return bahs;
    }

    public void setBahs(Long bahs) {
        this.bahs = bahs;
    }

    public Long getSbhs() {
        return sbhs;
    }

    public void setSbhs(Long sbhs) {
        this.sbhs = sbhs;
    }

    public BigDecimal getTmse() {
        return tmse;
    }

    public void setTmse(BigDecimal tmse) {
        this.tmse = tmse;
    }

    public BigDecimal getTbRate() {
        return tbRate;
    }

    public void setTbRate(BigDecimal tbRate) {
        this.tbRate = tbRate;
    }
}
