package com.tl.bjts.swgl.dzba.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "EDOC_INSPECT_SUMMARY")
public class InspectSummaryProfile implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "SWJGDM")
    private String swjgdm;

    @Column(name = "QYLX")
    private String qylx;

    @Column(name = "YEAR")
    private String year;

    @Column(name = "BGD_COUNT")
    private Integer bgdCount;

    @Column(name = "SBPC_COUNT")
    private Integer sbpcCount;

    @Column(name = "JE_TOTAL")
    private BigDecimal jeTotal;

    @Column(name = "SE_TOTAL")
    private BigDecimal seTotal;

    @Column(name = "QYGM")
    private String qygm;

    @Column(name = "CJSJ")
    private Date cjsj;

    @Column(name = "XGSJ")
    private Date xgsj;

    @Column(name = "NOTE")
    private String note;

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
     * @return QYLX
     */
    public String getQylx() {
        return qylx;
    }

    /**
     * @param qylx
     */
    public void setQylx(String qylx) {
        this.qylx = qylx == null ? null : qylx.trim();
    }

    /**
     * @return YEAR
     */
    public String getYear() {
        return year;
    }

    /**
     * @param year
     */
    public void setYear(String year) {
        this.year = year == null ? null : year.trim();
    }

    /**
     * @return BGD_COUNT
     */
    public Integer getBgdCount() {
        return bgdCount;
    }

    /**
     * @param bgdCount
     */
    public void setBgdCount(Integer bgdCount) {
        this.bgdCount = bgdCount;
    }

    /**
     * @return SBPC_COUNT
     */
    public Integer getSbpcCount() {
        return sbpcCount;
    }

    /**
     * @param sbpcCount
     */
    public void setSbpcCount(Integer sbpcCount) {
        this.sbpcCount = sbpcCount;
    }

    /**
     * @return JE_TOTAL
     */
    public BigDecimal getJeTotal() {
        return jeTotal;
    }

    /**
     * @param jeTotal
     */
    public void setJeTotal(BigDecimal jeTotal) {
        this.jeTotal = jeTotal;
    }

    /**
     * @return SE_TOTAL
     */
    public BigDecimal getSeTotal() {
        return seTotal;
    }

    /**
     * @param seTotal
     */
    public void setSeTotal(BigDecimal seTotal) {
        this.seTotal = seTotal;
    }

    /**
     * @return QYGM
     */
    public String getQygm() {
        return qygm;
    }

    /**
     * @param qygm
     */
    public void setQygm(String qygm) {
        this.qygm = qygm == null ? null : qygm.trim();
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

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", swjgdm=").append(swjgdm);
        sb.append(", qylx=").append(qylx);
        sb.append(", year=").append(year);
        sb.append(", bgdCount=").append(bgdCount);
        sb.append(", sbpcCount=").append(sbpcCount);
        sb.append(", jeTotal=").append(jeTotal);
        sb.append(", seTotal=").append(seTotal);
        sb.append(", qygm=").append(qygm);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", xgsj=").append(xgsj);
        sb.append(", note=").append(note);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}