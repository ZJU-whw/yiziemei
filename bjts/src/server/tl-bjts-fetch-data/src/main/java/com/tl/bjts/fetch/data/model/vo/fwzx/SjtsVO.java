package com.tl.bjts.fetch.data.model.vo.fwzx;


import java.math.BigDecimal;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-03-27
 * 描述：实际退税
 */
public class SjtsVO {
    private String thsbh;
    private String sz;//税种 (V:增值税 C:消费税)
    private String thskjrq;
    private BigDecimal ztse;
    private BigDecimal tse;
    private String sbpc;
    private String sbrq;

    private String lcslid;

    public String getLcslid() {
        return lcslid;
    }

    public void setLcslid(String lcslid) {
        this.lcslid = lcslid;
    }


    public String getThsbh() {
        return thsbh;
    }

    public void setThsbh(String thsbh) {
        this.thsbh = thsbh;
    }

    public String getThskjrq() {
        return thskjrq;
    }

    public void setThskjrq(String thskjrq) {
        this.thskjrq = thskjrq;
    }

    public BigDecimal getZtse() {
        return ztse;
    }

    public void setZtse(BigDecimal ztse) {
        this.ztse = ztse;
    }

    public BigDecimal getTse() {
        return tse;
    }

    public void setTse(BigDecimal tse) {
        this.tse = tse;
    }

    public String getSbpc() {
        return sbpc;
    }

    public void setSbpc(String sbpc) {
        this.sbpc = sbpc;
    }

    public String getSbrq() {
        return sbrq;
    }

    public void setSbrq(String sbrq) {
        this.sbrq = sbrq;
    }

    public String getSz() {
        return sz;
    }

    public void setSz(String sz) {
        this.sz = sz;
    }
}
