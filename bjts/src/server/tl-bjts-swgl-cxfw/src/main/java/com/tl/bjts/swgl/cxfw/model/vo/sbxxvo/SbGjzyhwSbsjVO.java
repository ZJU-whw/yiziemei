package com.tl.bjts.swgl.cxfw.model.vo.sbxxvo;

import java.math.BigDecimal;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-12-16
 * 描述：     购进自用货物申报数据
 */
public class SbGjzyhwSbsjVO {
    private BigDecimal amt;

    private BigDecimal se;

    private BigDecimal ts_amt;

    private String ywlx;


    public BigDecimal getAmt() {
        return amt;
    }

    public void setAmt(BigDecimal amt) {
        this.amt = amt;
    }

    public BigDecimal getSe() {
        return se;
    }

    public void setSe(BigDecimal se) {
        this.se = se;
    }

    public BigDecimal getTs_amt() {
        return ts_amt;
    }

    public void setTs_amt(BigDecimal ts_amt) {
        this.ts_amt = ts_amt;
    }

    public String getYwlx() {
        return ywlx;
    }

    public void setYwlx(String ywlx) {
        this.ywlx = ywlx;
    }
}
