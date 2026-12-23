package com.tl.bjts.swgl.cxfw.model.vo.cockpit;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/1/5 9:11
 * @description：
 */
public class CockpitHgckInfoFlVO {

    /**
     * 分类管理等级
     */
    private String flglcd;

    /**
     * 申报户数
     */
    private Long sbhs;

    /**
     * 退税额
     */
    private BigDecimal tse;

    /**
     * 退税额占比
     */
    private BigDecimal tseZb;

    /**
     * 退税额上期
     */
    private BigDecimal sqTse;

    /**
     * 退税额同比
     */
    private BigDecimal tseTb;

    public String getFlglcd() {
        return flglcd;
    }

    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd;
    }

    public Long getSbhs() {
        return sbhs;
    }

    public void setSbhs(Long sbhs) {
        this.sbhs = sbhs;
    }

    public BigDecimal getTse() {
        return tse;
    }

    public void setTse(BigDecimal tse) {
        this.tse = tse;
    }

    public BigDecimal getTseZb() {
        return tseZb;
    }

    public void setTseZb(BigDecimal tseZb) {
        this.tseZb = tseZb;
    }

    public BigDecimal getSqTse() {
        return sqTse;
    }

    public void setSqTse(BigDecimal sqTse) {
        this.sqTse = sqTse;
    }

    public BigDecimal getTseTb() {
        return tseTb;
    }

    public void setTseTb(BigDecimal tseTb) {
        this.tseTb = tseTb;
    }
}
