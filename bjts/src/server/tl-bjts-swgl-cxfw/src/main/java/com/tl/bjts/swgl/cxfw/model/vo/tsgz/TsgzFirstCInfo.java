package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/6/8 10:42
 * @description：
 */
public class TsgzFirstCInfo {

    /**
     * 备案户数
     */
    private Integer bahs;

    /**
     * 申报户数
     */
    private Integer sbhs;

    /**
     * 税务机关代码
     */
    private String swjgDm;

    /**
     * 退税额
     */
    private BigDecimal tse;

    /**
     * 调库额
     */
    private BigDecimal dke;

    /**
     * 退免税额
     */
    private BigDecimal tmse;

    /**
     * 退税额同比
     */
    private BigDecimal tseTb;

    /**
     * 调库额同比
     */
    private BigDecimal dkeTb;

    /**
     * 计划剩余数
     */
    private BigDecimal jhsys;

    public BigDecimal getJhsys() {
        return this.jhsys;

    }

    public void setJhsys(BigDecimal jhsys) {
        this.jhsys = jhsys;
    }

    public Integer getBahs() {
        return bahs;
    }

    public void setBahs(Integer bahs) {
        this.bahs = bahs;
    }

    public Integer getSbhs() {
        return sbhs;
    }

    public void setSbhs(Integer sbhs) {
        this.sbhs = sbhs;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public BigDecimal getTse() {
        return tse;
    }

    public void setTse(BigDecimal tse) {
        this.tse = tse;
    }

    public BigDecimal getDke() {
        return dke;
    }

    public void setDke(BigDecimal dke) {
        this.dke = dke;
    }

    public BigDecimal getTseTb() {
        return tseTb;
    }

    public void setTseTb(BigDecimal tseTb) {
        this.tseTb = tseTb;
    }

    public BigDecimal getDkeTb() {
        return dkeTb;
    }

    public void setDkeTb(BigDecimal dkeTb) {
        this.dkeTb = dkeTb;
    }

    public BigDecimal getTmse() {
        return tmse;
    }

    public void setTmse(BigDecimal tmse) {
        this.tmse = tmse;
    }
}
