package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/6/8 13:53
 * @description：
 */
public class TsgzSecAArea {

    public TsgzSecAArea(String yearSeason, BigDecimal tmse) {
        this.yearSeason = yearSeason;
        this.tmse = tmse;
    }

    /**
     * 年份与季度
     */
    private String yearSeason;

    /**
     * 退免税额
     */
    private BigDecimal tmse;

    public String getYearSeason() {
        return yearSeason;
    }

    public void setYearSeason(String yearSeason) {
        this.yearSeason = yearSeason;
    }

    public BigDecimal getTmse() {
        return tmse;
    }

    public void setTmse(BigDecimal tmse) {
        this.tmse = tmse;
    }
}
