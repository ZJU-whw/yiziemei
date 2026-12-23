package com.tl.bjts.swgl.glfw.model.vo.cdgl;

import java.math.BigDecimal;

/**
 * 说明：从审核系统获取撤单明细数据
 * 作者：李坤
 * 时间：2/24/20
 */
public class CdDzmxShxtVO {
    private String sbno;
    private String pzlx;
    private String pzhm;
    private String zh_flag;
    private String by_flag;
    private BigDecimal tse;
    private String spdm;
    private String spmc;
    private String jldw;
    private BigDecimal sl;
    private BigDecimal jsje;

    public String getSbno() {
        return sbno;
    }

    public void setSbno(String sbno) {
        this.sbno = sbno;
    }

    public String getPzlx() {
        return pzlx;
    }

    public void setPzlx(String pzlx) {
        this.pzlx = pzlx;
    }

    public String getPzhm() {
        return pzhm;
    }

    public void setPzhm(String pzhm) {
        this.pzhm = pzhm;
    }

    public String getZh_flag() {
        return zh_flag;
    }

    public void setZh_flag(String zh_flag) {
        this.zh_flag = zh_flag;
    }

    public String getBy_flag() {
        return by_flag;
    }

    public void setBy_flag(String by_flag) {
        this.by_flag = by_flag;
    }

    public BigDecimal getTse() {
        return tse;
    }

    public void setTse(BigDecimal tse) {
        this.tse = tse;
    }

    public String getSpdm() {
        return spdm;
    }

    public void setSpdm(String spdm) {
        this.spdm = spdm;
    }

    public String getSpmc() {
        return spmc;
    }

    public void setSpmc(String spmc) {
        this.spmc = spmc;
    }

    public String getJldw() {
        return jldw;
    }

    public void setJldw(String jldw) {
        this.jldw = jldw;
    }

    public BigDecimal getSl() {
        return sl;
    }

    public void setSl(BigDecimal sl) {
        this.sl = sl;
    }

    public BigDecimal getJsje() {
        return jsje;
    }

    public void setJsje(BigDecimal jsje) {
        this.jsje = jsje;
    }
}

