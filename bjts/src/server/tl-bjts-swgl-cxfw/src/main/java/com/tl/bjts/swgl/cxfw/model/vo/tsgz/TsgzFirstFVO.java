package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/6/9 11:19
 * @description：
 */
public class TsgzFirstFVO {

    /**
     * 业务类型
     */
    private String ywlx;

    /**
     * 申报户数/开单数
     */
    private String sbhs;

    /**
     * 出口额
     */
    private BigDecimal cke;

    /**
     * 退免税额
     */
    private BigDecimal tmse;

    /**
     * 退免税额同比
     */
    private BigDecimal tmseTb;

    public String getYwlx() {
        return ywlx;
    }

    public void setYwlx(String ywlx) {
        this.ywlx = ywlx;
    }

    public String getSbhs() {
        return sbhs;
    }

    public void setSbhs(String sbhs) {
        this.sbhs = sbhs;
    }

    public BigDecimal getCke() {
        return cke;
    }

    public void setCke(BigDecimal cke) {
        this.cke = cke;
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
}
