package com.tl.bjts.swgl.cxfw.model.vo.sbsjvo;

import com.tl.bjts.swgl.general.annotation.Dict;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 其他业务申报数据(出口已使用过的设备退税申报)
 * @作者: likun
 * @时间: 2021/5/20 18:03
 */
public class QtywSbsjYsyVO {
    private String  ssq;
    private String  sbxh;
    private String  ysygdsbmc;
    private String ckbgdh;
    private Date ckrq_1;
    private String dlckhwzmhm;
    private String cksp_dm;
    private BigDecimal tsl;
    private String ysygdsbpzhm;
    private Date kprq;
    private BigDecimal jsje;
    private BigDecimal se;
    private BigDecimal zssl;
    private BigDecimal sbzyjz;
    private BigDecimal tse;
    private BigDecimal  sbyz;
    private BigDecimal ysynx; // 已使用年限
    private BigDecimal  ytljzje;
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

    public String getYsygdsbmc() {
        return ysygdsbmc;
    }

    public void setYsygdsbmc(String ysygdsbmc) {
        this.ysygdsbmc = ysygdsbmc;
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

    public String getDlckhwzmhm() {
        return dlckhwzmhm;
    }

    public void setDlckhwzmhm(String dlckhwzmhm) {
        this.dlckhwzmhm = dlckhwzmhm;
    }

    public String getCksp_dm() {
        return cksp_dm;
    }

    public void setCksp_dm(String cksp_dm) {
        this.cksp_dm = cksp_dm;
    }

    public BigDecimal getTsl() {
        return tsl;
    }

    public void setTsl(BigDecimal tsl) {
        this.tsl = tsl;
    }

    public String getYsygdsbpzhm() {
        return ysygdsbpzhm;
    }

    public void setYsygdsbpzhm(String ysygdsbpzhm) {
        this.ysygdsbpzhm = ysygdsbpzhm;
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

    public BigDecimal getSbzyjz() {
        return sbzyjz;
    }

    public void setSbzyjz(BigDecimal sbzyjz) {
        this.sbzyjz = sbzyjz;
    }

    public BigDecimal getTse() {
        return tse;
    }

    public void setTse(BigDecimal tse) {
        this.tse = tse;
    }

    public BigDecimal getSbyz() {
        return sbyz;
    }

    public void setSbyz(BigDecimal sbyz) {
        this.sbyz = sbyz;
    }

    public BigDecimal getYtljzje() {
        return ytljzje;
    }

    public void setYtljzje(BigDecimal ytljzje) {
        this.ytljzje = ytljzje;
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

    public BigDecimal getYsynx() {
        return ysynx;
    }

    public void setYsynx(BigDecimal ysynx) {
        this.ysynx = ysynx;
    }
}
