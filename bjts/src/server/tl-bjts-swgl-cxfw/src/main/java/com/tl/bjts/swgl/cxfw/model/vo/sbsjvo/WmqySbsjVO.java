package com.tl.bjts.swgl.cxfw.model.vo.sbsjvo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 外贸企业申报数据
 * @作者: likun
 * @时间: 2021/5/20 16:10
 */
public class WmqySbsjVO {
    private String ssq;
    private String sbpc;
    private String sbxh;
    private String glh;
    private String ckfph;
    private String ckbgdh;
    private String dlzmh;
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date ckrq_1;
    private String cksp_dm;
    private String sbhgspmc;
    private String hgjldwmc;
    private BigDecimal cksl;
    private BigDecimal mylaj;
    private BigDecimal ckjhje;
    private BigDecimal zssl;
    private BigDecimal tsl;
    private BigDecimal zzstse;
    private BigDecimal xfstse;
    private String cktmsywlxmcjh;
    @Dict("sf_str")
    private String byblbz;
    @Dict("sf_str")
    private String bytsbz;
    @Dict("sf_str")
    private String chbz;
    @Dict("sbsj_sjly")
    private String sjly;

    public String getSsq() {
        return ssq;
    }

    public void setSsq(String ssq) {
        this.ssq = ssq;
    }

    public String getSbpc() {
        return sbpc;
    }

    public void setSbpc(String sbpc) {
        this.sbpc = sbpc;
    }

    public String getSbxh() {
        return sbxh;
    }

    public void setSbxh(String sbxh) {
        this.sbxh = sbxh;
    }

    public String getGlh() {
        return glh;
    }

    public void setGlh(String glh) {
        this.glh = glh;
    }

    public String getCkfph() {
        return ckfph;
    }

    public void setCkfph(String ckfph) {
        this.ckfph = ckfph;
    }

    public String getCkbgdh() {
        return ckbgdh;
    }

    public void setCkbgdh(String ckbgdh) {
        this.ckbgdh = ckbgdh;
    }

    public String getDlzmh() {
        return dlzmh;
    }

    public void setDlzmh(String dlzmh) {
        this.dlzmh = dlzmh;
    }

    public Date getCkrq_1() {
        return ckrq_1;
    }

    public void setCkrq_1(Date ckrq_1) {
        this.ckrq_1 = ckrq_1;
    }

    public String getCksp_dm() {
        return cksp_dm;
    }

    public void setCksp_dm(String cksp_dm) {
        this.cksp_dm = cksp_dm;
    }

    public String getSbhgspmc() {
        return sbhgspmc;
    }

    public void setSbhgspmc(String sbhgspmc) {
        this.sbhgspmc = sbhgspmc;
    }

    public String getHgjldwmc() {
        return hgjldwmc;
    }

    public void setHgjldwmc(String hgjldwmc) {
        this.hgjldwmc = hgjldwmc;
    }

    public BigDecimal getCksl() {
        return cksl;
    }

    public void setCksl(BigDecimal cksl) {
        this.cksl = cksl;
    }

    public BigDecimal getMylaj() {
        return mylaj;
    }

    public void setMylaj(BigDecimal mylaj) {
        this.mylaj = mylaj;
    }

    public BigDecimal getCkjhje() {
        return ckjhje;
    }

    public void setCkjhje(BigDecimal ckjhje) {
        this.ckjhje = ckjhje;
    }

    public BigDecimal getZssl() {
        return zssl;
    }

    public void setZssl(BigDecimal zssl) {
        this.zssl = zssl;
    }

    public BigDecimal getTsl() {
        return tsl;
    }

    public void setTsl(BigDecimal tsl) {
        this.tsl = tsl;
    }

    public BigDecimal getZzstse() {
        return zzstse;
    }

    public void setZzstse(BigDecimal zzstse) {
        this.zzstse = zzstse;
    }

    public BigDecimal getXfstse() {
        return xfstse;
    }

    public void setXfstse(BigDecimal xfstse) {
        this.xfstse = xfstse;
    }

    public String getCktmsywlxmcjh() {
        return cktmsywlxmcjh;
    }

    public void setCktmsywlxmcjh(String cktmsywlxmcjh) {
        this.cktmsywlxmcjh = cktmsywlxmcjh;
    }

    public String getByblbz() {
        return byblbz;
    }

    public void setByblbz(String byblbz) {
        this.byblbz = byblbz;
    }

    public String getBytsbz() {
        return bytsbz;
    }

    public void setBytsbz(String bytsbz) {
        this.bytsbz = bytsbz;
    }

    public String getChbz() {
        return chbz;
    }

    public void setChbz(String chbz) {
        this.chbz = chbz;
    }

    public String getSjly() {
        return sjly;
    }

    public void setSjly(String sjly) {
        this.sjly = sjly;
    }
}
