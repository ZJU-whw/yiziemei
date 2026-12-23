package com.tl.bjts.swgl.cxfw.model.vo.cockpit;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/1/4 18:05
 * @description：
 */
public class CockpitRankInfoXzVO {

    /**
     * 排名
     */
    private String xh;

    /**
     * 企业名称
     */
    private String qymc;

    /**
     * 外贸企业地区
     */
    private String area;

    /**
     * 本年办理退免税额
     */
    private BigDecimal tmse;

    /**
     * 同比增幅
     */
    private BigDecimal tmseTb;

    /**
     * 同比增幅
     */
    private BigDecimal sqTmse;

    public String getXh() {
        return xh;
    }

    public void setXh(String xh) {
        this.xh = xh;
    }

    public String getQymc() {
        return qymc;
    }

    public void setQymc(String qymc) {
        this.qymc = qymc;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public BigDecimal getTmse() {
        return tmse;
    }

    public void setTmse(BigDecimal tmse) {
        this.tmse = tmse;
    }

    public BigDecimal getTmseTb() {
        return tmseTb;
    }

    public void setTmseTb(BigDecimal tmseTb) {
        this.tmseTb = tmseTb;
    }

    public BigDecimal getSqTmse() {
        return sqTmse;
    }

    public void setSqTmse(BigDecimal sqTmse) {
        this.sqTmse = sqTmse;
    }
}
