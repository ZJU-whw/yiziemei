package com.tl.bjts.swgl.glfw.model.vo.cdgl;

import com.tl.bjts.swgl.general.annotation.Dict;

import java.math.BigDecimal;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-16
 * 描述：
 */
public class CdsqSbxxVO {
    @Dict("dzlx")
    private String lc_id;
    private String sbym;
    private String sbpc;
    private BigDecimal ckamt_usd;
    private BigDecimal tsjsje;
    private BigDecimal jljgdje;
    private BigDecimal tse_amt;
    private BigDecimal tse_zzs;
    private BigDecimal tse_xfs;
    private BigDecimal mdse;
    private String sh_user;
    @Dict("sf_num")
    private String yjbz;

    public String getLc_id() {
        return lc_id;
    }

    public void setLc_id(String lc_id) {
        this.lc_id = lc_id;
    }

    public String getSbym() {
        return sbym;
    }

    public void setSbym(String sbym) {
        this.sbym = sbym;
    }

    public String getSbpc() {
        return sbpc;
    }

    public void setSbpc(String sbpc) {
        this.sbpc = sbpc;
    }

    public BigDecimal getCkamt_usd() {
        return ckamt_usd;
    }

    public void setCkamt_usd(BigDecimal ckamt_usd) {
        this.ckamt_usd = ckamt_usd;
    }

    public BigDecimal getTsjsje() {
        return tsjsje;
    }

    public void setTsjsje(BigDecimal tsjsje) {
        this.tsjsje = tsjsje;
    }

    public BigDecimal getJljgdje() {
        return jljgdje;
    }

    public void setJljgdje(BigDecimal jljgdje) {
        this.jljgdje = jljgdje;
    }

    public BigDecimal getTse_amt() {
        return tse_amt;
    }

    public void setTse_amt(BigDecimal tse_amt) {
        this.tse_amt = tse_amt;
    }

    public BigDecimal getTse_zzs() {
        return tse_zzs;
    }

    public void setTse_zzs(BigDecimal tse_zzs) {
        this.tse_zzs = tse_zzs;
    }

    public BigDecimal getTse_xfs() {
        return tse_xfs;
    }

    public void setTse_xfs(BigDecimal tse_xfs) {
        this.tse_xfs = tse_xfs;
    }

    public BigDecimal getMdse() {
        return mdse;
    }

    public void setMdse(BigDecimal mdse) {
        this.mdse = mdse;
    }

    public String getSh_user() {
        return sh_user;
    }

    public void setSh_user(String sh_user) {
        this.sh_user = sh_user;
    }

    public String getYjbz() {
        return yjbz;
    }

    public void setYjbz(String yjbz) {
        this.yjbz = yjbz;
    }
}
