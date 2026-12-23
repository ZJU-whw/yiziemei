package com.tl.bjts.swgl.glfw.model.domain.shfhfz;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Table(name = "CS_SH_FZTSGWRY")
public class CsShFztsgwry implements Serializable {
    @Id
    @Column(name = "ID")
//    @GeneratedValue(strategy = GenerationType.IDENTITY, generator = "oracle")
    private Long id;

    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Column(name = "QYHGDM")
    private String qyhgdm;

    @Column(name = "NSRMC")
    private String nsrmc;

    @Column(name = "SLG")
    private String slg;

    @Column(name = "SHG")
    private String shg;

    @Column(name = "FHG")
    private String fhg;

    @Column(name = "HZG")
    private String hzg;

    @Column(name = "FFG")
    private String ffg;

    @Column(name = "FLAG")
    private String flag;

    @Column(name = "LRSJ")
    private Date lrsj;

    @Column(name = "BGSJ")
    private Date bgsj;

    @Column(name = "CPCODE")
    private String cpcode;

    @Column(name = "NOTE")
    private String note;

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
     * @return SLG
     */
    public String getSlg() {
        return slg;
    }

    /**
     * @param slg
     */
    public void setSlg(String slg) {
        this.slg = slg == null ? null : slg.trim();
    }

    /**
     * @return SHG
     */
    public String getShg() {
        return shg;
    }

    /**
     * @param shg
     */
    public void setShg(String shg) {
        this.shg = shg == null ? null : shg.trim();
    }

    /**
     * @return FHG
     */
    public String getFhg() {
        return fhg;
    }

    /**
     * @param fhg
     */
    public void setFhg(String fhg) {
        this.fhg = fhg == null ? null : fhg.trim();
    }

    /**
     * @return HZG
     */
    public String getHzg() {
        return hzg;
    }

    /**
     * @param hzg
     */
    public void setHzg(String hzg) {
        this.hzg = hzg == null ? null : hzg.trim();
    }

    /**
     * @return FFG
     */
    public String getFfg() {
        return ffg;
    }

    /**
     * @param ffg
     */
    public void setFfg(String ffg) {
        this.ffg = ffg == null ? null : ffg.trim();
    }

    /**
     * @return FLAG
     */
    public String getFlag() {
        return flag;
    }

    /**
     * @param flag
     */
    public void setFlag(String flag) {
        this.flag = flag == null ? null : flag.trim();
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
     * @return BGSJ
     */
    public Date getBgsj() {
        return bgsj;
    }

    /**
     * @param bgsj
     */
    public void setBgsj(Date bgsj) {
        this.bgsj = bgsj;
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

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", qyhgdm=").append(qyhgdm);
        sb.append(", nsrmc=").append(nsrmc);
        sb.append(", slg=").append(slg);
        sb.append(", shg=").append(shg);
        sb.append(", fhg=").append(fhg);
        sb.append(", hzg=").append(hzg);
        sb.append(", ffg=").append(ffg);
        sb.append(", flag=").append(flag);
        sb.append(", lrsj=").append(lrsj);
        sb.append(", bgsj=").append(bgsj);
        sb.append(", cpcode=").append(cpcode);
        sb.append(", note=").append(note);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}