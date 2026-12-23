package com.tl.bjts.swgl.cxfw.model.vo.cockpit;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/1/5 9:11
 * @description：
 */
public class CockpitHgckInfoDsVO {

    /**
     * 年度
     */
    private String year;

    /**
     * 9610出口
     */
    private BigDecimal cke9610;

    /**
     * 9610退免税
     */
    private BigDecimal tms9610;

    /**
     * 9710出口
     */
    private BigDecimal cke9710;

    /**
     * 9710退免税
     */
    private BigDecimal tms9710;

    /**
     * 9810出口
     */
    private BigDecimal cke9810;

    /**
     * 9810退免税
     */
    private BigDecimal tms9810;

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public BigDecimal getCke9610() {
        return cke9610;
    }

    public void setCke9610(BigDecimal cke9610) {
        this.cke9610 = cke9610;
    }

    public BigDecimal getTms9610() {
        return tms9610;
    }

    public void setTms9610(BigDecimal tms9610) {
        this.tms9610 = tms9610;
    }

    public BigDecimal getCke9710() {
        return cke9710;
    }

    public void setCke9710(BigDecimal cke9710) {
        this.cke9710 = cke9710;
    }

    public BigDecimal getTms9710() {
        return tms9710;
    }

    public void setTms9710(BigDecimal tms9710) {
        this.tms9710 = tms9710;
    }

    public BigDecimal getCke9810() {
        return cke9810;
    }

    public void setCke9810(BigDecimal cke9810) {
        this.cke9810 = cke9810;
    }

    public BigDecimal getTms9810() {
        return tms9810;
    }

    public void setTms9810(BigDecimal tms9810) {
        this.tms9810 = tms9810;
    }
}
