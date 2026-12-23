package com.tl.bjts.swgl.cxfw.model.vo.cockpit;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2022/12/16 14:38
 * @description：
 */
public class CockpitMapDataVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 地区
     */
    private String area;

    /**
     * 退税额
     */
    private BigDecimal tse;

    /**
     * 退税额同比
     */
    private BigDecimal tseTb;

    /**
     * 调库额
     */
    private BigDecimal dke;

    /**
     * 调库额同比
     */
    private BigDecimal dkeTb;

    /**
     * 剩余可调库额
     */
    private BigDecimal syKdKe;

    /**
     * 税务机关代码
     */
    private String swjgDm;

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public BigDecimal getTse() {
        return tse;
    }

    public void setTse(BigDecimal tse) {
        this.tse = tse;
    }

    public BigDecimal getTseTb() {
        return tseTb;
    }

    public void setTseTb(BigDecimal tseTb) {
        this.tseTb = tseTb;
    }

    public BigDecimal getDke() {
        return dke;
    }

    public void setDke(BigDecimal dke) {
        this.dke = dke;
    }

    public BigDecimal getDkeTb() {
        return dkeTb;
    }

    public void setDkeTb(BigDecimal dkeTb) {
        this.dkeTb = dkeTb;
    }

    public BigDecimal getSyKdKe() {
        return syKdKe;
    }

    public void setSyKdKe(BigDecimal syKdKe) {
        this.syKdKe = syKdKe;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }
}
