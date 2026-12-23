package com.tl.bjts.swgl.cxfw.model.vo.cockpit;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2022/12/16 14:55
 * @description：
 */
public class CockpitSbInfoVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 备案企业户数
     */
    private Long bahs;

    /**
     * 申报企业户数
     */
    private Long sbhs;

    /**
     * 累计申报退免税额
     */
    private BigDecimal sbTmse;

    /**
     * 累计申报退免税额同比
     */
    private BigDecimal sbTmseTb;

    /**
     * 累计核准退免税额
     */
    private BigDecimal hzTmse;

    /**
     * 累计核准退免税额同比
     */
    private BigDecimal hzTmseTb;

    /**
     * 平均办理天数
     */
    private BigDecimal hjDay;

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public Long getBahs() {
        return bahs;
    }

    public void setBahs(Long bahs) {
        this.bahs = bahs;
    }

    public Long getSbhs() {
        return sbhs;
    }

    public void setSbhs(Long sbhs) {
        this.sbhs = sbhs;
    }

    public BigDecimal getSbTmse() {
        return sbTmse;
    }

    public void setSbTmse(BigDecimal sbTmse) {
        this.sbTmse = sbTmse;
    }

    public BigDecimal getSbTmseTb() {
        return sbTmseTb;
    }

    public void setSbTmseTb(BigDecimal sbTmseTb) {
        this.sbTmseTb = sbTmseTb;
    }

    public BigDecimal getHzTmse() {
        return hzTmse;
    }

    public void setHzTmse(BigDecimal hzTmse) {
        this.hzTmse = hzTmse;
    }

    public BigDecimal getHzTmseTb() {
        return hzTmseTb;
    }

    public void setHzTmseTb(BigDecimal hzTmseTb) {
        this.hzTmseTb = hzTmseTb;
    }

    public BigDecimal getHjDay() {
        return hjDay;
    }

    public void setHjDay(BigDecimal hjDay) {
        this.hjDay = hjDay;
    }
}
