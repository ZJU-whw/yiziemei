package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/6/8 13:57
 * @description：
 */
public class TsgzSecAQy {

    /**
     * 排名
     */
    private Integer pm;
    /**
     * 地区
     */
    private String area;
    /**
     * 企业名称
     */
    private String nsrmc;
    /**
     * 企业税号
     */
    private String nsrsbh;
    /**
     * 退免税额
     */
    private BigDecimal tmse;
    /**
     * 退免税额同比
     */
    private BigDecimal tmseTb;

    public Integer getPm() {
        return pm;
    }

    public void setPm(Integer pm) {
        this.pm = pm;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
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

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }
}
