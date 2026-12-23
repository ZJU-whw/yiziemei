package com.tl.bjts.swgl.cxfw.model.vo.sbsjvo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 外综服申报数据
 * @作者: likun
 * @时间: 2021/5/20 17:15
 */
public class WzfqySbsjVO {
    private String  ssq;
    private String  sbpc;
    private String  sbxh;
    private String  wtdbtsscqynsrsbh;
    private String  ckbgdh;
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date ckrq_1;
    private String  cksp_dm;
    private String  hgspmc;
    private String  hgjldwmc;
    private String  sbsp_dm;
    private String  sbspmc;
    private BigDecimal cksl;
    private BigDecimal mylaj;
    private String  dbtswspzhm;
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date kprq;
    private BigDecimal jsje;
    private BigDecimal zssl;
    private BigDecimal tsl;
    private BigDecimal tse;
    private String  cktmsywlxmcjh;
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

    public String getWtdbtsscqynsrsbh() {
        return wtdbtsscqynsrsbh;
    }

    public void setWtdbtsscqynsrsbh(String wtdbtsscqynsrsbh) {
        this.wtdbtsscqynsrsbh = wtdbtsscqynsrsbh;
    }

    public String getCkbgdh() {
        return ckbgdh;
    }

    public void setCkbgdh(String ckbgdh) {
        this.ckbgdh = ckbgdh;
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

    public String getHgspmc() {
        return hgspmc;
    }

    public void setHgspmc(String hgspmc) {
        this.hgspmc = hgspmc;
    }

    public String getHgjldwmc() {
        return hgjldwmc;
    }

    public void setHgjldwmc(String hgjldwmc) {
        this.hgjldwmc = hgjldwmc;
    }

    public String getSbsp_dm() {
        return sbsp_dm;
    }

    public void setSbsp_dm(String sbsp_dm) {
        this.sbsp_dm = sbsp_dm;
    }

    public String getSbspmc() {
        return sbspmc;
    }

    public void setSbspmc(String sbspmc) {
        this.sbspmc = sbspmc;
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

    public String getDbtswspzhm() {
        return dbtswspzhm;
    }

    public void setDbtswspzhm(String dbtswspzhm) {
        this.dbtswspzhm = dbtswspzhm;
    }

    public Date getKprq() {
        return kprq;
    }

    public void setKprq(Date kprq) {
        this.kprq = kprq;
    }

    public BigDecimal getJsje() {
        return jsje;
    }

    public void setJsje(BigDecimal jsje) {
        this.jsje = jsje;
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

    public BigDecimal getTse() {
        return tse;
    }

    public void setTse(BigDecimal tse) {
        this.tse = tse;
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
