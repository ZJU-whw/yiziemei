package com.tl.bjts.swgl.glfw.model.domain.shfhfz;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "JKGL_GY_MGSP_SWJG")
public class JkglGyMgspSwjgModel implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Column(name = "SWJG_SYFW")
    private String swjgSyfw;

    @Column(name = "MGSP_DM")
    private String mgspDm;

    @Column(name = "MGSP_MC")
    private String mgspMc;

    @Column(name = "YXQ_Q")
    private Date yxqQ;

    @Column(name = "YXQ_Z")
    private Date yxqZ;

    @Column(name = "FXMS")
    private String fxms;

    @Column(name = "QYBZ")
    private String qybz;

    @Column(name = "CR_CZRYMC")
    private String crCzrymc;

    @Column(name = "CR_TIME")
    private Date crTime;

    @Column(name = "UP_CZRYMC")
    private String upCzrymc;

    @Column(name = "UP_TIME")
    private Date upTime;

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
     * @return SWJG_SYFW
     */
    public String getSwjgSyfw() {
        return swjgSyfw;
    }

    /**
     * @param swjgSyfw
     */
    public void setSwjgSyfw(String swjgSyfw) {
        this.swjgSyfw = swjgSyfw == null ? null : swjgSyfw.trim();
    }

    /**
     * @return MGSP_DM
     */
    public String getMgspDm() {
        return mgspDm;
    }

    /**
     * @param mgspDm
     */
    public void setMgspDm(String mgspDm) {
        this.mgspDm = mgspDm == null ? null : mgspDm.trim();
    }

    /**
     * @return MGSP_MC
     */
    public String getMgspMc() {
        return mgspMc;
    }

    /**
     * @param mgspMc
     */
    public void setMgspMc(String mgspMc) {
        this.mgspMc = mgspMc == null ? null : mgspMc.trim();
    }

    /**
     * @return YXQ_Q
     */
    public Date getYxqQ() {
        return yxqQ;
    }

    /**
     * @param yxqQ
     */
    public void setYxqQ(Date yxqQ) {
        this.yxqQ = yxqQ;
    }

    /**
     * @return YXQ_Z
     */
    public Date getYxqZ() {
        return yxqZ;
    }

    /**
     * @param yxqZ
     */
    public void setYxqZ(Date yxqZ) {
        this.yxqZ = yxqZ;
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
     * @return QYBZ
     */
    public String getQybz() {
        return qybz;
    }

    /**
     * @param qybz
     */
    public void setQybz(String qybz) {
        this.qybz = qybz == null ? null : qybz.trim();
    }

    /**
     * @return CR_CZRYMC
     */
    public String getCrCzrymc() {
        return crCzrymc;
    }

    /**
     * @param crCzrymc
     */
    public void setCrCzrymc(String crCzrymc) {
        this.crCzrymc = crCzrymc == null ? null : crCzrymc.trim();
    }

    /**
     * @return CR_TIME
     */
    public Date getCrTime() {
        return crTime;
    }

    /**
     * @param crTime
     */
    public void setCrTime(Date crTime) {
        this.crTime = crTime;
    }

    /**
     * @return UP_CZRYMC
     */
    public String getUpCzrymc() {
        return upCzrymc;
    }

    /**
     * @param upCzrymc
     */
    public void setUpCzrymc(String upCzrymc) {
        this.upCzrymc = upCzrymc == null ? null : upCzrymc.trim();
    }

    /**
     * @return UP_TIME
     */
    public Date getUpTime() {
        return upTime;
    }

    /**
     * @param upTime
     */
    public void setUpTime(Date upTime) {
        this.upTime = upTime;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", swjgSyfw=").append(swjgSyfw);
        sb.append(", mgspDm=").append(mgspDm);
        sb.append(", mgspMc=").append(mgspMc);
        sb.append(", yxqQ=").append(yxqQ);
        sb.append(", yxqZ=").append(yxqZ);
        sb.append(", fxms=").append(fxms);
        sb.append(", qybz=").append(qybz);
        sb.append(", crCzrymc=").append(crCzrymc);
        sb.append(", crTime=").append(crTime);
        sb.append(", upCzrymc=").append(upCzrymc);
        sb.append(", upTime=").append(upTime);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}