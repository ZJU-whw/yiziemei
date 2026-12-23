package com.tl.bjts.swgl.glfw.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "FG_SB_CANCEL_DZMX")
public class FgSbCancelDzmx implements Serializable {
    @Id
    @Column(name = "LCSLID")
    private String lcslid;

    @Id
    @Column(name = "SBNO")
    private String sbno;

    @Column(name = "CPCODE")
    private String cpcode;

    @Column(name = "PZLX")
    private String pzlx;

    @Column(name = "PZHM")
    private String pzhm;

    @Column(name = "ZH_FLAG")
    private String zhFlag;

    @Column(name = "BY_FLAG")
    private String byFlag;

    @Column(name = "TSE")
    private BigDecimal tse;

    @Column(name = "SJLY")
    private String sjly;

    @Column(name = "SPDM")
    private String spdm;

    @Column(name = "JLDW")
    private String jldw;

    @Column(name = "SPMC")
    private String spmc;

    @Column(name = "SL")
    private BigDecimal sl;

    @Column(name = "JSJE")
    private BigDecimal jsje;

    private static final long serialVersionUID = 1L;

    /**
     * @return LCSLID
     */
    public String getLcslid() {
        return lcslid;
    }

    /**
     * @param lcslid
     */
    public void setLcslid(String lcslid) {
        this.lcslid = lcslid == null ? null : lcslid.trim();
    }

    /**
     * @return SBNO
     */
    public String getSbno() {
        return sbno;
    }

    /**
     * @param sbno
     */
    public void setSbno(String sbno) {
        this.sbno = sbno == null ? null : sbno.trim();
    }

    /**
     * @return CPCODE
     */
    public String getCpcode() {
        return cpcode;
    }

    /**
     * @param cpcode
     */
    public void setCpcode(String cpcode) {
        this.cpcode = cpcode == null ? null : cpcode.trim();
    }

    /**
     * @return PZLX
     */
    public String getPzlx() {
        return pzlx;
    }

    /**
     * @param pzlx
     */
    public void setPzlx(String pzlx) {
        this.pzlx = pzlx == null ? null : pzlx.trim();
    }

    /**
     * @return PZHM
     */
    public String getPzhm() {
        return pzhm;
    }

    /**
     * @param pzhm
     */
    public void setPzhm(String pzhm) {
        this.pzhm = pzhm == null ? null : pzhm.trim();
    }

    /**
     * @return ZH_FLAG
     */
    public String getZhFlag() {
        return zhFlag;
    }

    /**
     * @param zhFlag
     */
    public void setZhFlag(String zhFlag) {
        this.zhFlag = zhFlag == null ? null : zhFlag.trim();
    }

    /**
     * @return BY_FLAG
     */
    public String getByFlag() {
        return byFlag;
    }

    /**
     * @param byFlag
     */
    public void setByFlag(String byFlag) {
        this.byFlag = byFlag == null ? null : byFlag.trim();
    }

    /**
     * @return TSE
     */
    public BigDecimal getTse() {
        return tse;
    }

    /**
     * @param tse
     */
    public void setTse(BigDecimal tse) {
        this.tse = tse;
    }

    /**
     * @return SJLY
     */
    public String getSjly() {
        return sjly;
    }

    /**
     * @param sjly
     */
    public void setSjly(String sjly) {
        this.sjly = sjly == null ? null : sjly.trim();
    }

    /**
     * @return SPDM
     */
    public String getSpdm() {
        return spdm;
    }

    /**
     * @param spdm
     */
    public void setSpdm(String spdm) {
        this.spdm = spdm == null ? null : spdm.trim();
    }

    /**
     * @return JLDW
     */
    public String getJldw() {
        return jldw;
    }

    /**
     * @param jldw
     */
    public void setJldw(String jldw) {
        this.jldw = jldw == null ? null : jldw.trim();
    }

    /**
     * @return SPMC
     */
    public String getSpmc() {
        return spmc;
    }

    /**
     * @param spmc
     */
    public void setSpmc(String spmc) {
        this.spmc = spmc == null ? null : spmc.trim();
    }

    /**
     * @return SL
     */
    public BigDecimal getSl() {
        return sl;
    }

    /**
     * @param sl
     */
    public void setSl(BigDecimal sl) {
        this.sl = sl;
    }

    /**
     * @return JSJE
     */
    public BigDecimal getJsje() {
        return jsje;
    }

    /**
     * @param jsje
     */
    public void setJsje(BigDecimal jsje) {
        this.jsje = jsje;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", lcslid=").append(lcslid);
        sb.append(", sbno=").append(sbno);
        sb.append(", cpcode=").append(cpcode);
        sb.append(", pzlx=").append(pzlx);
        sb.append(", pzhm=").append(pzhm);
        sb.append(", zhFlag=").append(zhFlag);
        sb.append(", byFlag=").append(byFlag);
        sb.append(", tse=").append(tse);
        sb.append(", sjly=").append(sjly);
        sb.append(", spdm=").append(spdm);
        sb.append(", jldw=").append(jldw);
        sb.append(", spmc=").append(spmc);
        sb.append(", sl=").append(sl);
        sb.append(", jsje=").append(jsje);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}