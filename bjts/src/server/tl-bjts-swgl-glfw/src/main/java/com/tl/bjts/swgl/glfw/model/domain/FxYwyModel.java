package com.tl.bjts.swgl.glfw.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "YWY_FXMC")
public class FxYwyModel implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Column(name = "ZJHM")
    private String zjhm;

    @Column(name = "XM")
    private String xm;

    @Column(name = "FXLX")
    private String fxlx;

    @Column(name = "FXQKMS")
    private String fxqkms;

    @Column(name = "LRR_DM")
    private String lrrDm;

    @Column(name = "LRSJ")
    private Date lrsj;

    @Column(name = "YXBZ")
    private String yxbz;

    private static final long serialVersionUID = 1L;

    /**
     * @return ID
     */
    public BigDecimal getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(BigDecimal id) {
        this.id = id;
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
     * @return XM
     */
    public String getXm() {
        return xm;
    }

    /**
     * @param xm
     */
    public void setXm(String xm) {
        this.xm = xm == null ? null : xm.trim();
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
     * @return FXQKMS
     */
    public String getFxqkms() {
        return fxqkms;
    }

    /**
     * @param fxqkms
     */
    public void setFxqkms(String fxqkms) {
        this.fxqkms = fxqkms == null ? null : fxqkms.trim();
    }

    /**
     * @return LRR_DM
     */
    public String getLrrDm() {
        return lrrDm;
    }

    /**
     * @param lrrDm
     */
    public void setLrrDm(String lrrDm) {
        this.lrrDm = lrrDm == null ? null : lrrDm.trim();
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

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", zjhm=").append(zjhm);
        sb.append(", xm=").append(xm);
        sb.append(", fxlx=").append(fxlx);
        sb.append(", fxqkms=").append(fxqkms);
        sb.append(", lrrDm=").append(lrrDm);
        sb.append(", lrsj=").append(lrsj);
        sb.append(", yxbz=").append(yxbz);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}