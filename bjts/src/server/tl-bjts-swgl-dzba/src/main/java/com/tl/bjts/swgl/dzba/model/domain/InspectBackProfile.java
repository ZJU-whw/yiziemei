package com.tl.bjts.swgl.dzba.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "EDOC_INSPECT_BACK")
public class InspectBackProfile implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "HCLX")
    private String hclx;

    @Column(name = "INSPECT_NO")
    private BigDecimal inspectNo;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "ENTRY_ID")
    private String entryId;

    @Column(name = "RETURNEE")
    private String returnee;

    @Column(name = "BACK_REASON")
    private String backReason;

    @Column(name = "BACK_TIME")
    private Date backTime;

    @Column(name = "CJSJ")
    private Date cjsj;

    @Column(name = "XGSJ")
    private Date xgsj;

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
     * @return HCLX
     */
    public String getHclx() {
        return hclx;
    }

    /**
     * @param hclx
     */
    public void setHclx(String hclx) {
        this.hclx = hclx == null ? null : hclx.trim();
    }

    /**
     * @return INSPECT_NO
     */
    public BigDecimal getInspectNo() {
        return inspectNo;
    }

    /**
     * @param inspectNo
     */
    public void setInspectNo(BigDecimal inspectNo) {
        this.inspectNo = inspectNo;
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
     * @return ENTRY_ID
     */
    public String getEntryId() {
        return entryId;
    }

    /**
     * @param entryId
     */
    public void setEntryId(String entryId) {
        this.entryId = entryId == null ? null : entryId.trim();
    }

    /**
     * @return RETURNEE
     */
    public String getReturnee() {
        return returnee;
    }

    /**
     * @param returnee
     */
    public void setReturnee(String returnee) {
        this.returnee = returnee == null ? null : returnee.trim();
    }

    /**
     * @return BACK_REASON
     */
    public String getBackReason() {
        return backReason;
    }

    /**
     * @param backReason
     */
    public void setBackReason(String backReason) {
        this.backReason = backReason == null ? null : backReason.trim();
    }

    /**
     * @return BACK_TIME
     */
    public Date getBackTime() {
        return backTime;
    }

    /**
     * @param backTime
     */
    public void setBackTime(Date backTime) {
        this.backTime = backTime;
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

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", hclx=").append(hclx);
        sb.append(", inspectNo=").append(inspectNo);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", entryId=").append(entryId);
        sb.append(", returnee=").append(returnee);
        sb.append(", backReason=").append(backReason);
        sb.append(", backTime=").append(backTime);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", xgsj=").append(xgsj);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}