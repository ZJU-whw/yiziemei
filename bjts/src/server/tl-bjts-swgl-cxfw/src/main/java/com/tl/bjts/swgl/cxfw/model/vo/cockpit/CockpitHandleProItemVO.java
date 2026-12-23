package com.tl.bjts.swgl.cxfw.model.vo.cockpit;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/1/4 17:47
 * @description：
 */
public class CockpitHandleProItemVO {

    /**
     * 分类管理等级
     */
    private String flglcd;

    /**
     * 下属税务机关
     */
    private String swjgMc;

    /**
     * 申报户数
     */
    private Long sbhs;

    /**
     * 申报批次数
     */
    private Long sbpcs;

    /**
     * 受理
     */
    private BigDecimal slDay;

    /**
     * 审核
     */
    private BigDecimal shDay;

    /**
     * 核准
     */
    private BigDecimal hzDay;

    /**
     * 开票
     */
    private BigDecimal kpDay;

    /**
     * 合计
     */
    private BigDecimal hjDay;

    public String getFlglcd() {
        return flglcd;
    }

    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd;
    }

    public String getSwjgMc() {
        return swjgMc;
    }

    public void setSwjgMc(String swjgMc) {
        this.swjgMc = swjgMc;
    }

    public Long getSbhs() {
        return sbhs;
    }

    public void setSbhs(Long sbhs) {
        this.sbhs = sbhs;
    }

    public Long getSbpcs() {
        return sbpcs;
    }

    public void setSbpcs(Long sbpcs) {
        this.sbpcs = sbpcs;
    }

    public BigDecimal getSlDay() {
        return slDay;
    }

    public void setSlDay(BigDecimal slDay) {
        this.slDay = slDay;
    }

    public BigDecimal getShDay() {
        return shDay;
    }

    public void setShDay(BigDecimal shDay) {
        this.shDay = shDay;
    }

    public BigDecimal getHzDay() {
        return hzDay;
    }

    public void setHzDay(BigDecimal hzDay) {
        this.hzDay = hzDay;
    }

    public BigDecimal getKpDay() {
        return kpDay;
    }

    public void setKpDay(BigDecimal kpDay) {
        this.kpDay = kpDay;
    }

    public BigDecimal getHjDay() {
        return hjDay;
    }

    public void setHjDay(BigDecimal hjDay) {
        this.hjDay = hjDay;
    }
}
