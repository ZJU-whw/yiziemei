package com.tl.bjts.swgl.cxfw.model.vo.sbsjvo;

import com.tl.bjts.swgl.general.annotation.Dict;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述:  服务贸易申报数据(外贸免退税)
 * @作者: likun
 * @时间: 2021/5/20 14:14
 */
public class FwmySbsjWmVO implements Serializable{
    private static final long serialVersionUID = -555797741002102180L;
    private String  ssq;
    private String sbxh;
    private String sbpc;
    private String glh;
    private String ysfw_dm;
    private String ysfwmc;
    private String hth;
    private String ygzmbh;
    private String ckfph;
    private Date ckrq_1;
    private String jwdwmc;
    private String jwzcgjhdqsz_dm;
    private BigDecimal htzjemy;
    private BigDecimal htzjermb;
    private BigDecimal myhl;
    private BigDecimal bqskpzfs;
    private BigDecimal bqqrysfwyysrrmbje;
    private BigDecimal skjemy;
    private String jhpzh;
    private Date kprq;
    private String ghfnsrsbh_1;
    private BigDecimal jsje;
    private BigDecimal zssl;
    private BigDecimal tsl;
    private BigDecimal zzstse;
    private String cktmsywlxmcjh;
    private String cktszmbh;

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

    public String getSbxh() {
        return sbxh;
    }

    public void setSbxh(String sbxh) {
        this.sbxh = sbxh;
    }

    public String getSbpc() {
        return sbpc;
    }

    public void setSbpc(String sbpc) {
        this.sbpc = sbpc;
    }

    public String getGlh() {
        return glh;
    }

    public void setGlh(String glh) {
        this.glh = glh;
    }

    public String getYsfw_dm() {
        return ysfw_dm;
    }

    public void setYsfw_dm(String ysfw_dm) {
        this.ysfw_dm = ysfw_dm;
    }

    public String getYsfwmc() {
        return ysfwmc;
    }

    public void setYsfwmc(String ysfwmc) {
        this.ysfwmc = ysfwmc;
    }

    public String getHth() {
        return hth;
    }

    public void setHth(String hth) {
        this.hth = hth;
    }

    public String getYgzmbh() {
        return ygzmbh;
    }

    public void setYgzmbh(String ygzmbh) {
        this.ygzmbh = ygzmbh;
    }

    public String getCkfph() {
        return ckfph;
    }

    public void setCkfph(String ckfph) {
        this.ckfph = ckfph;
    }

    public Date getCkrq_1() {
        return ckrq_1;
    }

    public void setCkrq_1(Date ckrq_1) {
        this.ckrq_1 = ckrq_1;
    }

    public String getJwdwmc() {
        return jwdwmc;
    }

    public void setJwdwmc(String jwdwmc) {
        this.jwdwmc = jwdwmc;
    }

    public String getJwzcgjhdqsz_dm() {
        return jwzcgjhdqsz_dm;
    }

    public void setJwzcgjhdqsz_dm(String jwzcgjhdqsz_dm) {
        this.jwzcgjhdqsz_dm = jwzcgjhdqsz_dm;
    }

    public BigDecimal getHtzjemy() {
        return htzjemy;
    }

    public void setHtzjemy(BigDecimal htzjemy) {
        this.htzjemy = htzjemy;
    }

    public BigDecimal getHtzjermb() {
        return htzjermb;
    }

    public void setHtzjermb(BigDecimal htzjermb) {
        this.htzjermb = htzjermb;
    }

    public BigDecimal getMyhl() {
        return myhl;
    }

    public void setMyhl(BigDecimal myhl) {
        this.myhl = myhl;
    }

    public BigDecimal getBqskpzfs() {
        return bqskpzfs;
    }

    public void setBqskpzfs(BigDecimal bqskpzfs) {
        this.bqskpzfs = bqskpzfs;
    }

    public BigDecimal getBqqrysfwyysrrmbje() {
        return bqqrysfwyysrrmbje;
    }

    public void setBqqrysfwyysrrmbje(BigDecimal bqqrysfwyysrrmbje) {
        this.bqqrysfwyysrrmbje = bqqrysfwyysrrmbje;
    }

    public BigDecimal getSkjemy() {
        return skjemy;
    }

    public void setSkjemy(BigDecimal skjemy) {
        this.skjemy = skjemy;
    }

    public String getJhpzh() {
        return jhpzh;
    }

    public void setJhpzh(String jhpzh) {
        this.jhpzh = jhpzh;
    }

    public Date getKprq() {
        return kprq;
    }

    public void setKprq(Date kprq) {
        this.kprq = kprq;
    }

    public String getGhfnsrsbh_1() {
        return ghfnsrsbh_1;
    }

    public void setGhfnsrsbh_1(String ghfnsrsbh_1) {
        this.ghfnsrsbh_1 = ghfnsrsbh_1;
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

    public BigDecimal getZzstse() {
        return zzstse;
    }

    public void setZzstse(BigDecimal zzstse) {
        this.zzstse = zzstse;
    }

    public String getCktmsywlxmcjh() {
        return cktmsywlxmcjh;
    }

    public void setCktmsywlxmcjh(String cktmsywlxmcjh) {
        this.cktmsywlxmcjh = cktmsywlxmcjh;
    }

    public String getCktszmbh() {
        return cktszmbh;
    }

    public void setCktszmbh(String cktszmbh) {
        this.cktszmbh = cktszmbh;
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
