package com.tl.bjts.swgl.dzba.model.vo.tsgz;

import java.math.BigDecimal;

/**
 * @描述: 出口退税-变动趋势
 * @作者: likun
 * @时间: 2021/6/30 14:39
 */
public class CktsBdqs {
    private Integer xh; //序号
    private String ny; // 年月
    private BigDecimal tseSb; //申报退税额
    private BigDecimal mdeSb; //申报免抵退
    private BigDecimal tseSq; //上期退税额
    private BigDecimal mdeSq; //上期免抵额
    private BigDecimal tseTblv; //退税额同比
    private BigDecimal mdeTblv; //免抵额同比


    public Integer getXh() {
        return xh;
    }

    public void setXh(Integer xh) {
        this.xh = xh;
    }

    public String getNy() {
        return ny;
    }

    public void setNy(String ny) {
        this.ny = ny;
    }

    public BigDecimal getTseSb() {
        return tseSb;
    }

    public void setTseSb(BigDecimal tseSb) {
        this.tseSb = tseSb;
    }

    public BigDecimal getMdeSb() {
        return mdeSb;
    }

    public void setMdeSb(BigDecimal mdeSb) {
        this.mdeSb = mdeSb;
    }

    public BigDecimal getTseSq() {
        return tseSq;
    }

    public void setTseSq(BigDecimal tseSq) {
        this.tseSq = tseSq;
    }

    public BigDecimal getMdeSq() {
        return mdeSq;
    }

    public void setMdeSq(BigDecimal mdeSq) {
        this.mdeSq = mdeSq;
    }

    public BigDecimal getTseTblv() {
        return tseTblv;
    }

    public void setTseTblv(BigDecimal tseTblv) {
        this.tseTblv = tseTblv;
    }

    public BigDecimal getMdeTblv() {
        return mdeTblv;
    }

    public void setMdeTblv(BigDecimal mdeTblv) {
        this.mdeTblv = mdeTblv;
    }
}
