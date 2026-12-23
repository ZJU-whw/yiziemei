package com.tl.bjts.swgl.dzba.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "EDOC_INSPECT_INTENTION")
public class InspectIntentionProfile implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "FOBQD")
    private BigDecimal fobqd;

    @Column(name = "CJSJ")
    private Date cjsj;

    @Column(name = "XGSJ")
    private Date xgsj;

    @Column(name = "NOTE")
    private String note;

    @Column(name = "SPDM")
    private String spdm;

    @Column(name = "MYGJDQ")
    private String mygjdq;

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
     * @return FOBQD
     */
    public BigDecimal getFobqd() {
        return fobqd;
    }

    /**
     * @param fobqd
     */
    public void setFobqd(BigDecimal fobqd) {
        this.fobqd = fobqd;
    }

    /**
     * @return CJSJ
     */
    public Date getCjsj() {
        return cjsj;
    }

    /**
     * @param cjsj
     */
    public void setCjsj(Date cjsj) {
        this.cjsj = cjsj;
    }

    /**
     * @return XGSJ
     */
    public Date getXgsj() {
        return xgsj;
    }

    /**
     * @param xgsj
     */
    public void setXgsj(Date xgsj) {
        this.xgsj = xgsj;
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
     * @return MYGJDQ
     */
    public String getMygjdq() {
        return mygjdq;
    }

    /**
     * @param mygjdq
     */
    public void setMygjdq(String mygjdq) {
        this.mygjdq = mygjdq == null ? null : mygjdq.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", fobqd=").append(fobqd);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", xgsj=").append(xgsj);
        sb.append(", note=").append(note);
        sb.append(", spdm=").append(spdm);
        sb.append(", mygjdq=").append(mygjdq);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}