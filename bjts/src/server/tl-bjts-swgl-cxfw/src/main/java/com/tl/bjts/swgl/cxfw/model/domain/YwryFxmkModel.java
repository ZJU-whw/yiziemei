package com.tl.bjts.swgl.cxfw.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "YWRY_FXMK")
public class YwryFxmkModel implements Serializable {
    @Id
    @Column(name = "FXMKID")
    private BigDecimal fxmkid;

    @Column(name = "ZJHM")
    private String zjhm;

    @Column(name = "YWYXM")
    private String ywyxm;

    @Column(name = "ZJLX")
    private String zjlx;

    /**
     * 备案企业纳税人识别号（录入时选定单一企业）
     */
    @Column(name = "BAQYBS")
    private String baqybs;

    /**
     * 备案企业名称（冗余存储，便于查询展示）
     */
    @Column(name = "NSRMC")
    private String nsrmc;

    @Column(name = "SWJGDM")
    private String swjgdm;

    @Column(name = "FXLX")
    private String fxlx;

    @Column(name = "FXMS")
    private String fxms;

    @Column(name = "BZQX")
    private Short bzqx;

    @Column(name = "FXKSRQ")
    private Date fxksrq;

    @Column(name = "FXJSRQ")
    private Date fxjsrq;

    @Column(name = "FXZT")
    private String fxzt;

    @Column(name = "JCYY")
    private String jcyy;

    @Column(name = "JCSJ")
    private Date jcsj;

    @Column(name = "JCYXR")
    private String jcyxr;

    @Column(name = "LRR")
    private String lrr;

    @Column(name = "LRSJ")
    private Date lrsj;

    @Column(name = "GXSJ")
    private Date gxsj;

    private static final long serialVersionUID = 1L;

    /**
     * @return FXMKID
     */
    public BigDecimal getFxmkid() {
        return fxmkid;
    }

    /**
     * @param fxmkid
     */
    public void setFxmkid(BigDecimal fxmkid) {
        this.fxmkid = fxmkid;
    }

    /**
     * @return ZJHM
     */
    public String getZjhm() {
        return zjhm;
    }

    /**
     * @param zjhm
     */
    public void setZjhm(String zjhm) {
        this.zjhm = zjhm == null ? null : zjhm.trim();
    }

    /**
     * @return YWYXM
     */
    public String getYwyxm() {
        return ywyxm;
    }

    /**
     * @param ywyxm
     */
    public void setYwyxm(String ywyxm) {
        this.ywyxm = ywyxm == null ? null : ywyxm.trim();
    }

    /**
     * @return ZJLX
     */
    public String getZjlx() {
        return zjlx;
    }

    /**
     * @param zjlx
     */
    public void setZjlx(String zjlx) {
        this.zjlx = zjlx == null ? null : zjlx.trim();
    }

    /**
     * @return BAQYBS
     */
    public String getBaqybs() {
        return baqybs;
    }

    /**
     * @param baqybs
     */
    public void setBaqybs(String baqybs) {
        this.baqybs = baqybs == null ? null : baqybs.trim();
    }

    /**
     * @return NSRMC
     */
    public String getNsrmc() {
        return nsrmc;
    }

    /**
     * @param nsrmc
     */
    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc == null ? null : nsrmc.trim();
    }

    /**
     * @return SWJGDM
     */
    public String getSwjgdm() {
        return swjgdm;
    }

    /**
     * @param swjgdm
     */
    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm == null ? null : swjgdm.trim();
    }

    /**
     * @return FXLX
     */
    public String getFxlx() {
        return fxlx;
    }

    /**
     * @param fxlx
     */
    public void setFxlx(String fxlx) {
        this.fxlx = fxlx == null ? null : fxlx.trim();
    }

    /**
     * @return FXMS
     */
    public String getFxms() {
        return fxms;
    }

    /**
     * @param fxms
     */
    public void setFxms(String fxms) {
        this.fxms = fxms == null ? null : fxms.trim();
    }

    /**
     * @return BZQX
     */
    public Short getBzqx() {
        return bzqx;
    }

    /**
     * @param bzqx
     */
    public void setBzqx(Short bzqx) {
        this.bzqx = bzqx;
    }

    /**
     * @return FXKSRQ
     */
    public Date getFxksrq() {
        return fxksrq;
    }

    /**
     * @param fxksrq
     */
    public void setFxksrq(Date fxksrq) {
        this.fxksrq = fxksrq;
    }

    /**
     * @return FXJSRQ
     */
    public Date getFxjsrq() {
        return fxjsrq;
    }

    /**
     * @param fxjsrq
     */
    public void setFxjsrq(Date fxjsrq) {
        this.fxjsrq = fxjsrq;
    }

    /**
     * @return FXZT
     */
    public String getFxzt() {
        return fxzt;
    }

    /**
     * @param fxzt
     */
    public void setFxzt(String fxzt) {
        this.fxzt = fxzt == null ? null : fxzt.trim();
    }

    /**
     * @return JCYY
     */
    public String getJcyy() {
        return jcyy;
    }

    /**
     * @param jcyy
     */
    public void setJcyy(String jcyy) {
        this.jcyy = jcyy == null ? null : jcyy.trim();
    }

    /**
     * @return JCSJ
     */
    public Date getJcsj() {
        return jcsj;
    }

    /**
     * @param jcsj
     */
    public void setJcsj(Date jcsj) {
        this.jcsj = jcsj;
    }

    /**
     * @return JCYXR
     */
    public String getJcyxr() {
        return jcyxr;
    }

    /**
     * @param jcyxr
     */
    public void setJcyxr(String jcyxr) {
        this.jcyxr = jcyxr == null ? null : jcyxr.trim();
    }

    /**
     * @return LRR
     */
    public String getLrr() {
        return lrr;
    }

    /**
     * @param lrr
     */
    public void setLrr(String lrr) {
        this.lrr = lrr == null ? null : lrr.trim();
    }

    /**
     * @return LRSJ
     */
    public Date getLrsj() {
        return lrsj;
    }

    /**
     * @param lrsj
     */
    public void setLrsj(Date lrsj) {
        this.lrsj = lrsj;
    }

    /**
     * @return GXSJ
     */
    public Date getGxsj() {
        return gxsj;
    }

    /**
     * @param gxsj
     */
    public void setGxsj(Date gxsj) {
        this.gxsj = gxsj;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", fxmkid=").append(fxmkid);
        sb.append(", zjhm=").append(zjhm);
        sb.append(", ywyxm=").append(ywyxm);
        sb.append(", zjlx=").append(zjlx);
        sb.append(", baqybs=").append(baqybs);
        sb.append(", nsrmc=").append(nsrmc);
        sb.append(", swjgdm=").append(swjgdm);
        sb.append(", fxlx=").append(fxlx);
        sb.append(", fxms=").append(fxms);
        sb.append(", bzqx=").append(bzqx);
        sb.append(", fxksrq=").append(fxksrq);
        sb.append(", fxjsrq=").append(fxjsrq);
        sb.append(", fxzt=").append(fxzt);
        sb.append(", jcyy=").append(jcyy);
        sb.append(", jcsj=").append(jcsj);
        sb.append(", jcyxr=").append(jcyxr);
        sb.append(", lrr=").append(lrr);
        sb.append(", lrsj=").append(lrsj);
        sb.append(", gxsj=").append(gxsj);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}