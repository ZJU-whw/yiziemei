package com.tl.bjts.swgl.cxfw.model.vo.cockpit;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2022/12/16 16:07
 * @description：
 */
public class CockpitRankInfoVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 排名
     */
    private String xh;

    /**
     * 生产企业
     */
    private String scQymc;

    /**
     * 生产企业地区
     */
    private String scArea;

    /**
     * 生产企业退（免）税额
     */
    private BigDecimal scTmse;

    /**
     * 生产企业同比增长
     */
    private BigDecimal scTmseTb;

    /**
     * 外贸企业
     */
    private String wmQymc;

    /**
     * 外贸企业地区
     */
    private String wmArea;

    /**
     * 外贸企业退（免）税额
     */
    private BigDecimal wmTmse;

    /**
     * 外贸企业同比增长
     */
    private BigDecimal wmTmseTb;

    public String getXh() {
        return xh;
    }

    public void setXh(String xh) {
        this.xh = xh;
    }

    public String getScQymc() {
        return scQymc;
    }

    public void setScQymc(String scQymc) {
        this.scQymc = scQymc;
    }

    public String getScArea() {
        return scArea;
    }

    public void setScArea(String scArea) {
        this.scArea = scArea;
    }

    public BigDecimal getScTmse() {
        return scTmse;
    }

    public void setScTmse(BigDecimal scTmse) {
        this.scTmse = scTmse;
    }

    public BigDecimal getScTmseTb() {
        return scTmseTb;
    }

    public void setScTmseTb(BigDecimal scTmseTb) {
        this.scTmseTb = scTmseTb;
    }

    public String getWmQymc() {
        return wmQymc;
    }

    public void setWmQymc(String wmQymc) {
        this.wmQymc = wmQymc;
    }

    public String getWmArea() {
        return wmArea;
    }

    public void setWmArea(String wmArea) {
        this.wmArea = wmArea;
    }

    public BigDecimal getWmTmse() {
        return wmTmse;
    }

    public void setWmTmse(BigDecimal wmTmse) {
        this.wmTmse = wmTmse;
    }

    public BigDecimal getWmTmseTb() {
        return wmTmseTb;
    }

    public void setWmTmseTb(BigDecimal wmTmseTb) {
        this.wmTmseTb = wmTmseTb;
    }
}
