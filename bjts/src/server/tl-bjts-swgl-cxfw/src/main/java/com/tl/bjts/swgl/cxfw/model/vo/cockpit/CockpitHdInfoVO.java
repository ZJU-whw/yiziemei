package com.tl.bjts.swgl.cxfw.model.vo.cockpit;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/2/27 18:30
 * @description：
 */
public class CockpitHdInfoVO {

    /**
     * 发出核实函总数
     */
    private Long fahnum;

    /**
     * 发出核实函退税额
     */
    private BigDecimal fahtse;

    /**
     * 已收到复函总数
     */
    private Long fuhnum;

    /**
     * 已收到复函退税额
     */
    private BigDecimal fuhtse;

    /**
     * 接收核实函总数
     */
    private Long fahnum2;

    /**
     * 接收核实函退税额
     */
    private BigDecimal fahtse2;

    /**
     * 已复函总数
     */
    private Long fuhnum2;

    /**
     * 已复函退税额
     */
    private BigDecimal fuhtse2;

    /**
     * 逾期份数
     */
    private Long yqnum;

    public Long getFahnum() {
        return fahnum;
    }

    public void setFahnum(Long fahnum) {
        this.fahnum = fahnum;
    }

    public BigDecimal getFahtse() {
        return fahtse;
    }

    public void setFahtse(BigDecimal fahtse) {
        this.fahtse = fahtse;
    }

    public Long getFuhnum() {
        return fuhnum;
    }

    public void setFuhnum(Long fuhnum) {
        this.fuhnum = fuhnum;
    }

    public BigDecimal getFuhtse() {
        return fuhtse;
    }

    public void setFuhtse(BigDecimal fuhtse) {
        this.fuhtse = fuhtse;
    }

    public Long getFahnum2() {
        return fahnum2;
    }

    public void setFahnum2(Long fahnum2) {
        this.fahnum2 = fahnum2;
    }

    public BigDecimal getFahtse2() {
        return fahtse2;
    }

    public void setFahtse2(BigDecimal fahtse2) {
        this.fahtse2 = fahtse2;
    }

    public Long getFuhnum2() {
        return fuhnum2;
    }

    public void setFuhnum2(Long fuhnum2) {
        this.fuhnum2 = fuhnum2;
    }

    public BigDecimal getFuhtse2() {
        return fuhtse2;
    }

    public void setFuhtse2(BigDecimal fuhtse2) {
        this.fuhtse2 = fuhtse2;
    }

    public Long getYqnum() {
        return yqnum;
    }

    public void setYqnum(Long yqnum) {
        this.yqnum = yqnum;
    }
}
