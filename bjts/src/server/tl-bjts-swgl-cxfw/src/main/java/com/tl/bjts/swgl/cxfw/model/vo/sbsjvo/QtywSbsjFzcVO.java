package com.tl.bjts.swgl.cxfw.model.vo.sbsjvo;

import com.tl.bjts.swgl.general.annotation.Dict;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 其他业务申报数据(出口非自产货物消费税退税申报)
 * @作者: likun
 * @时间: 2021/5/20 18:03
 */
public class QtywSbsjFzcVO {
    private String  ssq;
    private String  sbxh;
    private String  xfspzh;
    private Date kprq;
    private String cksp_dm;
    private String hgjldwmc;
    private BigDecimal sl;
    private BigDecimal zssl;
    private BigDecimal jsje;
    private BigDecimal se;
    private BigDecimal xfstse;
    private BigDecimal cksl;
    private String  ckbgdh;
    private String  dlckhwzmhm;
    private String  cktmsywlxmcjh;
    @Dict("sf_str")
    private String  byblbz;
    @Dict("sf_str")
    private String  bytsbz;
    @Dict("sf_str")
    private String   chbz;
    @Dict("sbsj_sjly")
    private String  sjly;

    public String getSsq() {
        return ssq;
    }

    public void setSsq(String ssq) {
        this.ssq = ssq;
    }

    public String getSbxh() {
        return sbxh;
    }

    public void setSbxh(String sbxh) {
        this.sbxh = sbxh;
    }

    public String getXfspzh() {
        return xfspzh;
    }

    public void setXfspzh(String xfspzh) {
        this.xfspzh = xfspzh;
    }

    public Date getKprq() {
        return kprq;
    }

    public void setKprq(Date kprq) {
        this.kprq = kprq;
    }

    public String getCksp_dm() {
        return cksp_dm;
    }

    public void setCksp_dm(String cksp_dm) {
        this.cksp_dm = cksp_dm;
    }

    public String getHgjldwmc() {
        return hgjldwmc;
    }

    public void setHgjldwmc(String hgjldwmc) {
        this.hgjldwmc = hgjldwmc;
    }

    public BigDecimal getSl() {
        return sl;
    }

    public void setSl(BigDecimal sl) {
        this.sl = sl;
    }

    public BigDecimal getZssl() {
        return zssl;
    }

    public void setZssl(BigDecimal zssl) {
        this.zssl = zssl;
    }

    public BigDecimal getJsje() {
        return jsje;
    }

    public void setJsje(BigDecimal jsje) {
        this.jsje = jsje;
    }

    public BigDecimal getSe() {
        return se;
    }

    public void setSe(BigDecimal se) {
        this.se = se;
    }

    public BigDecimal getXfstse() {
        return xfstse;
    }

    public void setXfstse(BigDecimal xfstse) {
        this.xfstse = xfstse;
    }

    public BigDecimal getCksl() {
        return cksl;
    }

    public void setCksl(BigDecimal cksl) {
        this.cksl = cksl;
    }

    public String getCkbgdh() {
        return ckbgdh;
    }

    public void setCkbgdh(String ckbgdh) {
        this.ckbgdh = ckbgdh;
    }

    public String getDlckhwzmhm() {
        return dlckhwzmhm;
    }

    public void setDlckhwzmhm(String dlckhwzmhm) {
        this.dlckhwzmhm = dlckhwzmhm;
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
