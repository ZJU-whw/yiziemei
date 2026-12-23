package com.tl.bjts.fetch.data.model.domain.jljghx;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 任务提醒表
 * @作者: likun
 * @时间: 2020/12/3 10:31
 */
public class Rwtxb {
    private Long id;
    private BigDecimal nsrdzdah;
    private String rwlx_dm;
    private String ywqx;
    private String rwzt_dm;
    private Date wcrq;
    private Integer clcs;
    private String ywlx_dm;
    private Long ywgjz;
    private String thyy; //退回原因

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getNsrdzdah() {
        return nsrdzdah;
    }

    public void setNsrdzdah(BigDecimal nsrdzdah) {
        this.nsrdzdah = nsrdzdah;
    }

    public String getRwlx_dm() {
        return rwlx_dm;
    }

    public void setRwlx_dm(String rwlx_dm) {
        this.rwlx_dm = rwlx_dm;
    }

    public String getYwqx() {
        return ywqx;
    }

    public void setYwqx(String ywqx) {
        this.ywqx = ywqx;
    }

    public String getRwzt_dm() {
        return rwzt_dm;
    }

    public void setRwzt_dm(String rwzt_dm) {
        this.rwzt_dm = rwzt_dm;
    }

    public Date getWcrq() {
        return wcrq;
    }

    public void setWcrq(Date wcrq) {
        this.wcrq = wcrq;
    }

    public Integer getClcs() {
        return clcs;
    }

    public void setClcs(Integer clcs) {
        this.clcs = clcs;
    }

    public String getYwlx_dm() {
        return ywlx_dm;
    }

    public void setYwlx_dm(String ywlx_dm) {
        this.ywlx_dm = ywlx_dm;
    }

    public Long getYwgjz() {
        return ywgjz;
    }

    public void setYwgjz(Long ywgjz) {
        this.ywgjz = ywgjz;
    }

    public String getThyy() {
        return thyy;
    }

    public void setThyy(String thyy) {
        this.thyy = thyy;
    }
}
