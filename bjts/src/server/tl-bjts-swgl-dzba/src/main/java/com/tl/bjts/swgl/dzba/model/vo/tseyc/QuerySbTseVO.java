package com.tl.bjts.swgl.dzba.model.vo.tseyc;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2024/5/10 9:59
 * @description：
 */
public class QuerySbTseVO {

    /**
     * 统计年度
     */
    private String tjnd;

    /**
     * 统计月份
     */
    private String tjyf;

    /**
     * 申报退税额
     */
    private BigDecimal sbTse;

    /**
     * 申报免抵额
     */
    private BigDecimal sbMde;

    public String getTjnd() {
        return tjnd;
    }

    public void setTjnd(String tjnd) {
        this.tjnd = tjnd;
    }

    public String getTjyf() {
        return tjyf;
    }

    public void setTjyf(String tjyf) {
        this.tjyf = tjyf;
    }

    public BigDecimal getSbTse() {
        return sbTse;
    }

    public void setSbTse(BigDecimal sbTse) {
        this.sbTse = sbTse;
    }

    public BigDecimal getSbMde() {
        return sbMde;
    }

    public void setSbMde(BigDecimal sbMde) {
        this.sbMde = sbMde;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
