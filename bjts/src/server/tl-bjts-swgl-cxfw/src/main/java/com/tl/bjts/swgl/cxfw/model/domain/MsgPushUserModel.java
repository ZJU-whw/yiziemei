package com.tl.bjts.swgl.cxfw.model.domain;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "MSG_PUSH_USER")
public class MsgPushUserModel implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Column(name = "SWJG_MC")
    private String swjgMc;

    @Column(name = "USERNAME")
    private String username;

    @Column(name = "JOB_TYPE")
    private String jobType;

    @Column(name = "JOB_MS")
    private String jobMs;

    @Column(name = "PHONE")
    private String phone;

    @Column(name = "GDDH")
    private String gddh;

    @Column(name = "CRTIME")
    private Date crtime;

    @Column(name = "UPTIME")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    private Date uptime;

    @Column(name = "QYBZ")
    private String qybz;

    @Column(name = "JJYQ_TSSB")
    private String jjyqTssb;

    @Column(name = "JJYQ_FUH")
    private String jjyqFuh;

    @Column(name = "JJYQ_SDHC")
    private String jjyqSdhc;

    @Column(name = "FXCK")
    private String fxck;

    @Column(name = "NKSQTX")
    private String nksqtx;

    @Column(name = "NKSHJD")
    private String nkshjd;

    @Column(name = "JJYQ_FUHCL")
    private String jjyqFuhcl;

    @Column(name = "JJRTXBZ")
    private String jjrtxbz;

    @Column(name = "FXCKSB")
    private String fxcksb;

    @Column(name = "FXGH")
    private String fxgh;

    @Column(name = "FXGHSB")
    private String fxghsb;

    private static final long serialVersionUID = 1L;

    public String getFxcksb() {
        return this.fxcksb;

    }

    public void setFxcksb(String fxcksb) {
        this.fxcksb = fxcksb;
    }

    public String getFxgh() {
        return this.fxgh;

    }

    public void setFxgh(String fxgh) {
        this.fxgh = fxgh;
    }

    public String getFxghsb() {
        return this.fxghsb;

    }

    public void setFxghsb(String fxghsb) {
        this.fxghsb = fxghsb;
    }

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
     * @return SWJG_MC
     */
    public String getSwjgMc() {
        return swjgMc;
    }

    /**
     * @param swjgMc
     */
    public void setSwjgMc(String swjgMc) {
        this.swjgMc = swjgMc == null ? null : swjgMc.trim();
    }

    /**
     * @return USERNAME
     */
    public String getUsername() {
        return username;
    }

    /**
     * @param username
     */
    public void setUsername(String username) {
        this.username = username == null ? null : username.trim();
    }

    /**
     * @return JOB_TYPE
     */
    public String getJobType() {
        return jobType;
    }

    /**
     * @param jobType
     */
    public void setJobType(String jobType) {
        this.jobType = jobType == null ? null : jobType.trim();
    }

    /**
     * @return JOB_MS
     */
    public String getJobMs() {
        return jobMs;
    }

    /**
     * @param jobMs
     */
    public void setJobMs(String jobMs) {
        this.jobMs = jobMs == null ? null : jobMs.trim();
    }

    /**
     * @return PHONE
     */
    public String getPhone() {
        return phone;
    }

    /**
     * @param phone
     */
    public void setPhone(String phone) {
        this.phone = phone == null ? null : phone.trim();
    }

    /**
     * @return GDDH
     */
    public String getGddh() {
        return gddh;
    }

    /**
     * @param gddh
     */
    public void setGddh(String gddh) {
        this.gddh = gddh == null ? null : gddh.trim();
    }

    /**
     * @return CRTIME
     */
    public Date getCrtime() {
        return crtime;
    }

    /**
     * @param crtime
     */
    public void setCrtime(Date crtime) {
        this.crtime = crtime;
    }

    /**
     * @return UPTIME
     */
    public Date getUptime() {
        return uptime;
    }

    /**
     * @param uptime
     */
    public void setUptime(Date uptime) {
        this.uptime = uptime;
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
     * @return JJYQ_TSSB
     */
    public String getJjyqTssb() {
        return jjyqTssb;
    }

    /**
     * @param jjyqTssb
     */
    public void setJjyqTssb(String jjyqTssb) {
        this.jjyqTssb = jjyqTssb == null ? null : jjyqTssb.trim();
    }

    /**
     * @return JJYQ_FUH
     */
    public String getJjyqFuh() {
        return jjyqFuh;
    }

    /**
     * @param jjyqFuh
     */
    public void setJjyqFuh(String jjyqFuh) {
        this.jjyqFuh = jjyqFuh == null ? null : jjyqFuh.trim();
    }

    /**
     * @return JJYQ_SDHC
     */
    public String getJjyqSdhc() {
        return jjyqSdhc;
    }

    /**
     * @param jjyqSdhc
     */
    public void setJjyqSdhc(String jjyqSdhc) {
        this.jjyqSdhc = jjyqSdhc == null ? null : jjyqSdhc.trim();
    }

    /**
     * @return FXCK
     */
    public String getFxck() {
        return fxck;
    }

    /**
     * @param fxck
     */
    public void setFxck(String fxck) {
        this.fxck = fxck == null ? null : fxck.trim();
    }

    /**
     * @return NKSQTX
     */
    public String getNksqtx() {
        return nksqtx;
    }

    /**
     * @param nksqtx
     */
    public void setNksqtx(String nksqtx) {
        this.nksqtx = nksqtx == null ? null : nksqtx.trim();
    }

    /**
     * @return NKSHJD
     */
    public String getNkshjd() {
        return nkshjd;
    }

    /**
     * @param nkshjd
     */
    public void setNkshjd(String nkshjd) {
        this.nkshjd = nkshjd == null ? null : nkshjd.trim();
    }

    /**
     * @return JJYQ_FUHCL
     */
    public String getJjyqFuhcl() {
        return jjyqFuhcl;
    }

    /**
     * @param jjyqFuhcl
     */
    public void setJjyqFuhcl(String jjyqFuhcl) {
        this.jjyqFuhcl = jjyqFuhcl == null ? null : jjyqFuhcl.trim();
    }

    public String getJjrtxbz() {
        return jjrtxbz;
    }

    public void setJjrtxbz(String jjrtxbz) {
        this.jjrtxbz = jjrtxbz;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", swjgMc=").append(swjgMc);
        sb.append(", username=").append(username);
        sb.append(", jobType=").append(jobType);
        sb.append(", jobMs=").append(jobMs);
        sb.append(", phone=").append(phone);
        sb.append(", gddh=").append(gddh);
        sb.append(", crtime=").append(crtime);
        sb.append(", uptime=").append(uptime);
        sb.append(", qybz=").append(qybz);
        sb.append(", jjyqTssb=").append(jjyqTssb);
        sb.append(", jjyqFuh=").append(jjyqFuh);
        sb.append(", jjyqSdhc=").append(jjyqSdhc);
        sb.append(", fxck=").append(fxck);
        sb.append(", nksqtx=").append(nksqtx);
        sb.append(", nkshjd=").append(nkshjd);
        sb.append(", jjyqFuhcl=").append(jjyqFuhcl);
        sb.append(", jjrtxbz=").append(jjrtxbz);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}