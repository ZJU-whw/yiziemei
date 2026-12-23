package com.tl.bjts.fetch.data.model.domain.jljghx;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 进料加工核销申报表更新
 * @作者: likun
 * @时间: 2020/12/4 14:58
 */
public class HxSbbUpdate {
    private Long sbid; //申报id
    private String jgmysch; //加工贸易手册号
    private String ssyear; //核销年度
    private Date hxBegin; //核销起始时间
    private Date hxEnd; //核销截止时间
    private BigDecimal ljRmb; //已申报出口额
    private BigDecimal tzmdtdje; //应调整免抵退税额
    private BigDecimal tzbmzdkdje; //应调整不得免征和抵扣税额
    private String schType; //册号首字母C、E、H、T (C代表手册，其他为账册)

    public Long getSbid() {
        return sbid;
    }

    public void setSbid(Long sbid) {
        this.sbid = sbid;
    }

    public String getJgmysch() {
        return jgmysch;
    }

    public void setJgmysch(String jgmysch) {
        this.jgmysch = jgmysch;
    }

    public String getSsyear() {
        return ssyear;
    }

    public void setSsyear(String ssyear) {
        this.ssyear = ssyear;
    }

    public Date getHxBegin() {
        return hxBegin;
    }

    public void setHxBegin(Date hxBegin) {
        this.hxBegin = hxBegin;
    }

    public Date getHxEnd() {
        return hxEnd;
    }

    public void setHxEnd(Date hxEnd) {
        this.hxEnd = hxEnd;
    }

    public BigDecimal getLjRmb() {
        return ljRmb;
    }

    public void setLjRmb(BigDecimal ljRmb) {
        this.ljRmb = ljRmb;
    }

    public BigDecimal getTzmdtdje() {
        return tzmdtdje;
    }

    public void setTzmdtdje(BigDecimal tzmdtdje) {
        this.tzmdtdje = tzmdtdje;
    }

    public BigDecimal getTzbmzdkdje() {
        return tzbmzdkdje;
    }

    public void setTzbmzdkdje(BigDecimal tzbmzdkdje) {
        this.tzbmzdkdje = tzbmzdkdje;
    }

    public String getSchType() {
        return schType;
    }

    public void setSchType(String schType) {
        this.schType = schType;
    }
}
