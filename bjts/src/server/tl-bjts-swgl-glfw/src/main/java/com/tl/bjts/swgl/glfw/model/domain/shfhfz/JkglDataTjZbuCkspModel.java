package com.tl.bjts.swgl.glfw.model.domain.shfhfz;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "JKGL_DATA_TJ_ZBU_CKSP")
public class JkglDataTjZbuCkspModel implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "BGQID")
    private BigDecimal bgqid;

    @Column(name = "SP8_DM")
    private String sp8Dm;

    @Column(name = "CKSL")
    private BigDecimal cksl;

    @Column(name = "CKEUSD")
    private BigDecimal ckeusd;

    @Column(name = "CKERMB")
    private BigDecimal ckermb;

    @Column(name = "MGBZ")
    private String mgbz;

    @Column(name = "CKDJ")
    private BigDecimal ckdj;

    @Column(name = "SPDL")
    private String spdl;

    @Column(name = "SPMC")
    private String spmc;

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
     * @return BGQID
     */
    public BigDecimal getBgqid() {
        return bgqid;
    }

    /**
     * @param bgqid
     */
    public void setBgqid(BigDecimal bgqid) {
        this.bgqid = bgqid;
    }

    /**
     * @return SP8_DM
     */
    public String getSp8Dm() {
        return sp8Dm;
    }

    /**
     * @param sp8Dm
     */
    public void setSp8Dm(String sp8Dm) {
        this.sp8Dm = sp8Dm == null ? null : sp8Dm.trim();
    }

    /**
     * @return CKSL
     */
    public BigDecimal getCksl() {
        return cksl;
    }

    /**
     * @param cksl
     */
    public void setCksl(BigDecimal cksl) {
        this.cksl = cksl;
    }

    /**
     * @return CKEUSD
     */
    public BigDecimal getCkeusd() {
        return ckeusd;
    }

    /**
     * @param ckeusd
     */
    public void setCkeusd(BigDecimal ckeusd) {
        this.ckeusd = ckeusd;
    }

    /**
     * @return CKERMB
     */
    public BigDecimal getCkermb() {
        return ckermb;
    }

    /**
     * @param ckermb
     */
    public void setCkermb(BigDecimal ckermb) {
        this.ckermb = ckermb;
    }

    /**
     * @return MGBZ
     */
    public String getMgbz() {
        return mgbz;
    }

    /**
     * @param mgbz
     */
    public void setMgbz(String mgbz) {
        this.mgbz = mgbz == null ? null : mgbz.trim();
    }

    /**
     * @return CKDJ
     */
    public BigDecimal getCkdj() {
        return ckdj;
    }

    /**
     * @param ckdj
     */
    public void setCkdj(BigDecimal ckdj) {
        this.ckdj = ckdj;
    }

    /**
     * @return SPDL
     */
    public String getSpdl() {
        return spdl;
    }

    /**
     * @param spdl
     */
    public void setSpdl(String spdl) {
        this.spdl = spdl == null ? null : spdl.trim();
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

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", bgqid=").append(bgqid);
        sb.append(", sp8Dm=").append(sp8Dm);
        sb.append(", cksl=").append(cksl);
        sb.append(", ckeusd=").append(ckeusd);
        sb.append(", ckermb=").append(ckermb);
        sb.append(", mgbz=").append(mgbz);
        sb.append(", ckdj=").append(ckdj);
        sb.append(", spdl=").append(spdl);
        sb.append(", spmc=").append(spmc);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}