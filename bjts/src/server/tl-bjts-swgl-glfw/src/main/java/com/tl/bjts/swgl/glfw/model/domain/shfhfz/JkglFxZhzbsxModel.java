package com.tl.bjts.swgl.glfw.model.domain.shfhfz;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "JKGL_FX_ZHZBSX")
public class JkglFxZhzbsxModel implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "XMMC")
    private String xmmc;

    @Column(name = "TSJSFS_DM")
    private String tsjsfsDm;

    @Column(name = "NOTE")
    private String note;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "CR_USER")
    private String crUser;

    @Column(name = "CR_TIME")
    private Date crTime;

    @Column(name = "SWJG_DM")
    private String swjgDm;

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
     * @return XMMC
     */
    public String getXmmc() {
        return xmmc;
    }

    /**
     * @param xmmc
     */
    public void setXmmc(String xmmc) {
        this.xmmc = xmmc == null ? null : xmmc.trim();
    }

    /**
     * @return TSJSFS_DM
     */
    public String getTsjsfsDm() {
        return tsjsfsDm;
    }

    /**
     * @param tsjsfsDm
     */
    public void setTsjsfsDm(String tsjsfsDm) {
        this.tsjsfsDm = tsjsfsDm == null ? null : tsjsfsDm.trim();
    }

    /**
     * @return NOTE
     */
    public String getNote() {
        return note;
    }

    /**
     * @param note
     */
    public void setNote(String note) {
        this.note = note == null ? null : note.trim();
    }

    /**
     * @return STATUS
     */
    public String getStatus() {
        return status;
    }

    /**
     * @param status
     */
    public void setStatus(String status) {
        this.status = status == null ? null : status.trim();
    }

    /**
     * @return CR_USER
     */
    public String getCrUser() {
        return crUser;
    }

    /**
     * @param crUser
     */
    public void setCrUser(String crUser) {
        this.crUser = crUser == null ? null : crUser.trim();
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
        sb.append(", xmmc=").append(xmmc);
        sb.append(", tsjsfsDm=").append(tsjsfsDm);
        sb.append(", note=").append(note);
        sb.append(", status=").append(status);
        sb.append(", crUser=").append(crUser);
        sb.append(", crTime=").append(crTime);
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", upTime=").append(upTime);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}