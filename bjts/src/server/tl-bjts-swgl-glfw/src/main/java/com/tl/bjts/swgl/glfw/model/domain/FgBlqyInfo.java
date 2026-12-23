package com.tl.bjts.swgl.glfw.model.domain;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Table(name = "TL_ADMIN.FG_BLQY_INFO")
public class FgBlqyInfo implements Serializable {
    @Id
    @Column(name = "ID")
 //   @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "QYHGDM")
    private String qyhgdm;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "SJLX")
    private String sjlx;

    @Column(name = "BLXXNR")
    private String blxxnr;

    @Column(name = "LRR")
    private String lrr;

    @Column(name = "LRRQ")
    private Date lrrq;

    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Column(name = "NSR_SWJG_DM")
    private String nsrSwjgDm;

    @Column(name = "FXJB")
    private String fxjb;

    @Column(name = "FXMS")
    private String fxms;

    @Column(name = "RQQ")
    private Date rqq;

    @Column(name = "RQZ")
    private Date rqz;

    @Column(name = "YXBZ")
    private String yxbz;

    @Column(name = "BZ")
    private String bz;

    private static final long serialVersionUID = 1L;

    /**
     * @return ID
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return QYHGDM
     */
    public String getQyhgdm() {
        return qyhgdm;
    }

    /**
     * @param qyhgdm
     */
    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm == null ? null : qyhgdm.trim();
    }

    /**
     * @return NSRSBH
     */
    public String getNsrsbh() {
        return nsrsbh;
    }

    /**
     * @param nsrsbh
     */
    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh == null ? null : nsrsbh.trim();
    }

    /**
     * @return SJLX
     */
    public String getSjlx() {
        return sjlx;
    }

    /**
     * @param sjlx
     */
    public void setSjlx(String sjlx) {
        this.sjlx = sjlx == null ? null : sjlx.trim();
    }

    /**
     * @return BLXXNR
     */
    public String getBlxxnr() {
        return blxxnr;
    }

    /**
     * @param blxxnr
     */
    public void setBlxxnr(String blxxnr) {
        this.blxxnr = blxxnr == null ? null : blxxnr.trim();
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
     * @return LRRQ
     */
    public Date getLrrq() {
        return lrrq;
    }

    /**
     * @param lrrq
     */
    public void setLrrq(Date lrrq) {
        this.lrrq = lrrq;
    }

    /**
     * @return SWJG_DM
     */
    public String getSwjgDm() {
        return swjgDm;
    }

    /**
     * @param swjgDm
     */
    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm == null ? null : swjgDm.trim();
    }

    /**
     * @return NSR_SWJG_DM
     */
    public String getNsrSwjgDm() {
        return nsrSwjgDm;
    }

    /**
     * @param nsrSwjgDm
     */
    public void setNsrSwjgDm(String nsrSwjgDm) {
        this.nsrSwjgDm = nsrSwjgDm == null ? null : nsrSwjgDm.trim();
    }

    /**
     * @return FXJB
     */
    public String getFxjb() {
        return fxjb;
    }

    /**
     * @param fxjb
     */
    public void setFxjb(String fxjb) {
        this.fxjb = fxjb == null ? null : fxjb.trim();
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
     * @return RQQ
     */
    public Date getRqq() {
        return rqq;
    }

    /**
     * @param rqq
     */
    public void setRqq(Date rqq) {
        this.rqq = rqq;
    }

    /**
     * @return RQZ
     */
    public Date getRqz() {
        return rqz;
    }

    /**
     * @param rqz
     */
    public void setRqz(Date rqz) {
        this.rqz = rqz;
    }

    /**
     * @return YXBZ
     */
    public String getYxbz() {
        return yxbz;
    }

    /**
     * @param yxbz
     */
    public void setYxbz(String yxbz) {
        this.yxbz = yxbz == null ? null : yxbz.trim();
    }

    /**
     * @return BZ
     */
    public String getBz() {
        return bz;
    }

    /**
     * @param bz
     */
    public void setBz(String bz) {
        this.bz = bz == null ? null : bz.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", qyhgdm=").append(qyhgdm);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", sjlx=").append(sjlx);
        sb.append(", blxxnr=").append(blxxnr);
        sb.append(", lrr=").append(lrr);
        sb.append(", lrrq=").append(lrrq);
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", nsrSwjgDm=").append(nsrSwjgDm);
        sb.append(", fxjb=").append(fxjb);
        sb.append(", fxms=").append(fxms);
        sb.append(", rqq=").append(rqq);
        sb.append(", rqz=").append(rqz);
        sb.append(", yxbz=").append(yxbz);
        sb.append(", bz=").append(bz);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}