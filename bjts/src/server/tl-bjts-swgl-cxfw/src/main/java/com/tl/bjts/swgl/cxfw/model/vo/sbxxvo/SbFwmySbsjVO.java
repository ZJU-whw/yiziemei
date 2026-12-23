package com.tl.bjts.swgl.cxfw.model.vo.sbxxvo;

import java.math.BigDecimal;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-12-18
 * 描述：     申报服务贸易申报数据
 */
public class SbFwmySbsjVO {

    private BigDecimal usd_amt_lw;

    private BigDecimal rmb_amt_lw;

    private BigDecimal ytse_lw;

    private BigDecimal mdse_lw;

    public BigDecimal getUsd_amt_lw() {
        return usd_amt_lw;
    }

    public void setUsd_amt_lw(BigDecimal usd_amt_lw) {
        this.usd_amt_lw = usd_amt_lw;
    }

    public BigDecimal getRmb_amt_lw() {
        return rmb_amt_lw;
    }

    public void setRmb_amt_lw(BigDecimal rmb_amt_lw) {
        this.rmb_amt_lw = rmb_amt_lw;
    }

    public BigDecimal getYtse_lw() {
        return ytse_lw;
    }

    public void setYtse_lw(BigDecimal ytse_lw) {
        this.ytse_lw = ytse_lw;
    }

    public BigDecimal getMdse_lw() {
        return mdse_lw;
    }

    public void setMdse_lw(BigDecimal mdse_lw) {
        this.mdse_lw = mdse_lw;
    }
}
