package com.tl.bjts.swgl.dzba.model.vo.api;


import com.tl.bjts.swgl.dzba.annotation.Exclude;

import java.math.BigDecimal;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-03-27
 * 描述：
 */
public class SjtsDetailsChildList {

    private String sbrq; //所属年月
    private String sbpc; //申报批次
    private BigDecimal tse; //退税额
    @Exclude
    private String lcslid; //流程退税额

    private Long sbid;//申报ID

    public Long getSbid() {
        return sbid;
    }

    public void setSbid(Long sbid) {
        this.sbid = sbid;
    }

    public String getLcslid() {
        return lcslid;
    }

    public void setLcslid(String lcslid) {
        this.lcslid = lcslid;
    }

    public String getSbrq() {
        return sbrq;
    }
    public void setSbrq(String sbrq) {
        this.sbrq = sbrq;
    }

    public String getSbpc() {
        return sbpc;
    }

    public void setSbpc(String sbpc) {
        this.sbpc = sbpc;
    }

    public BigDecimal getTse() {
        return tse;
    }

    public void setTse(BigDecimal tse) {
        this.tse = tse;
    }
}
