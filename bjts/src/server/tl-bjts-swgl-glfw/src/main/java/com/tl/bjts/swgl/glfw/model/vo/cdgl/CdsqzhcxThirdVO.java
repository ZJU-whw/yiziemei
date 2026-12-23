package com.tl.bjts.swgl.glfw.model.vo.cdgl;

import com.tl.bjts.swgl.general.annotation.Dict;

import java.math.BigDecimal;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-16
 * 描述：
 */
public class CdsqzhcxThirdVO {

    private String cpcode;
    private String sbno;
    private String pzlx;
    @Dict("pzlx")
    private String pzlxMc;
    private String pzhm;
    private String spdm;
    private String spmc;
    private String jldw;
    private BigDecimal sl;
    @Dict("sf_space")
    private String zh_flag;
    @Dict("sf_space")
    private String by_flag;
    private BigDecimal jsje;
    private BigDecimal tse;
    @Dict("fx_flag")
    private String fx_flag;

    public String getCpcode() {
        return cpcode;
    }

    public void setCpcode(String cpcode) {
        this.cpcode = cpcode;
    }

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

    public BigDecimal getJsje() {
        return jsje;
    }

    public void setJsje(BigDecimal jsje) {
        this.jsje = jsje;
    }

    public BigDecimal getTse() {
        return tse;
    }

    public void setTse(BigDecimal tse) {
        this.tse = tse;
    }

    public String getFx_flag() {
        return fx_flag;
    }

    public void setFx_flag(String fx_flag) {
        this.fx_flag = fx_flag;
    }

    public String getPzlxMc() {
        return pzlxMc;
    }

    public void setPzlxMc(String pzlxMc) {
        this.pzlxMc = pzlxMc;
    }
}
