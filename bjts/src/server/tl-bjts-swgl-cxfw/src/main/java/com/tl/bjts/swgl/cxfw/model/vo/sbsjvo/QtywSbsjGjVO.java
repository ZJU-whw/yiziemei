package com.tl.bjts.swgl.cxfw.model.vo.sbsjvo;

import com.tl.bjts.swgl.general.annotation.Dict;

import java.math.BigDecimal;

/**
 * @描述: 其他业务申报数据(购进自用货物)
 * @作者: likun
 * @时间: 2021/5/20 18:03
 */
public class QtywSbsjGjVO {
    private String  ssq;
    private String  sbxh;
    private String  gjzyhwmc;
    private BigDecimal sl;
    private BigDecimal dj;
    private String  hgjldwmc;
    private BigDecimal jsje;
    private BigDecimal se;
    private BigDecimal zssl;
    private BigDecimal tse;
    private String  ghfnsrsbh_1;
    private String  jhpzh;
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

    public String getGjzyhwmc() {
        return gjzyhwmc;
    }

    public void setGjzyhwmc(String gjzyhwmc) {
        this.gjzyhwmc = gjzyhwmc;
    }

    public BigDecimal getSl() {
        return sl;
    }

    public void setSl(BigDecimal sl) {
        this.sl = sl;
    }

    public BigDecimal getDj() {
        return dj;
    }

    public void setDj(BigDecimal dj) {
        this.dj = dj;
    }

    public String getHgjldwmc() {
        return hgjldwmc;
    }

    public void setHgjldwmc(String hgjldwmc) {
        this.hgjldwmc = hgjldwmc;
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

    public BigDecimal getZssl() {
        return zssl;
    }

    public void setZssl(BigDecimal zssl) {
        this.zssl = zssl;
    }

    public BigDecimal getTse() {
        return tse;
    }

    public void setTse(BigDecimal tse) {
        this.tse = tse;
    }

    public String getGhfnsrsbh_1() {
        return ghfnsrsbh_1;
    }

    public void setGhfnsrsbh_1(String ghfnsrsbh_1) {
        this.ghfnsrsbh_1 = ghfnsrsbh_1;
    }

    public String getJhpzh() {
        return jhpzh;
    }

    public void setJhpzh(String jhpzh) {
        this.jhpzh = jhpzh;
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
