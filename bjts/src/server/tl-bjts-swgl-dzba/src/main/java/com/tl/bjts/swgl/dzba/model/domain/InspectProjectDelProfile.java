package com.tl.bjts.swgl.dzba.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "EDOC_INSPECT_PROJECT_DEL")
public class InspectProjectDelProfile implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "NSRMC")
    private String nsrmc;

    @Column(name = "QYHGDM")
    private String qyhgdm;

    @Column(name = "SWJGDM")
    private String swjgdm;

    @Column(name = "QYLX")
    private String qylx;

    @Column(name = "FLGLCD")
    private String flglcd;

    @Column(name = "BALX")
    private String balx;

    @Column(name = "YEAR")
    private String year;

    @Column(name = "SOURCE")
    private String source;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "APPROVE_TIME")
    private Date approveTime;

    @Column(name = "DEADLINE")
    private Date deadline;

    @Column(name = "YWBS")
    private Integer ywbs;

    @Column(name = "INSPECTOR")
    private String inspector;

    @Column(name = "INSPECT_TIME")
    private Date inspectTime;

    @Column(name = "INSPECT_NOTE")
    private String inspectNote;

    @Column(name = "PROJECT_RESULT")
    private String projectResult;

    @Column(name = "REVIEWER")
    private String reviewer;

    @Column(name = "REVIEW_TIME")
    private Date reviewTime;

    @Column(name = "REVIEW_NOTE")
    private String reviewNote;

    @Column(name = "ISSUER")
    private String issuer;

    @Column(name = "ISSUE_TIME")
    private Date issueTime;

    @Column(name = "VOID_FLAG")
    private String voidFlag;

    @Column(name = "VOIDER")
    private String voider;

    @Column(name = "VOID_TIME")
    private Date voidTime;

    @Column(name = "RECEIPT_FLAG")
    private String receiptFlag;

    @Column(name = "RECEIPT_TIME")
    private Date receiptTime;

    @Column(name = "QYGM")
    private String qygm;

    @Column(name = "YWCCBL")
    private BigDecimal ywccbl;

    @Column(name = "LXR")
    private String lxr;

    @Column(name = "LXDH")
    private String lxdh;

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
     * @return FLGLCD
     */
    public String getFlglcd() {
        return flglcd;
    }

    /**
     * @param flglcd
     */
    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd == null ? null : flglcd.trim();
    }

    /**
     * @return BALX
     */
    public String getBalx() {
        return balx;
    }

    /**
     * @param balx
     */
    public void setBalx(String balx) {
        this.balx = balx == null ? null : balx.trim();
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
     * @return SOURCE
     */
    public String getSource() {
        return source;
    }

    /**
     * @param source
     */
    public void setSource(String source) {
        this.source = source == null ? null : source.trim();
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
     * @return APPROVE_TIME
     */
    public Date getApproveTime() {
        return approveTime;
    }

    /**
     * @param approveTime
     */
    public void setApproveTime(Date approveTime) {
        this.approveTime = approveTime;
    }

    /**
     * @return DEADLINE
     */
    public Date getDeadline() {
        return deadline;
    }

    /**
     * @param deadline
     */
    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    /**
     * @return YWBS
     */
    public Integer getYwbs() {
        return ywbs;
    }

    /**
     * @param ywbs
     */
    public void setYwbs(Integer ywbs) {
        this.ywbs = ywbs;
    }

    /**
     * @return INSPECTOR
     */
    public String getInspector() {
        return inspector;
    }

    /**
     * @param inspector
     */
    public void setInspector(String inspector) {
        this.inspector = inspector == null ? null : inspector.trim();
    }

    /**
     * @return INSPECT_TIME
     */
    public Date getInspectTime() {
        return inspectTime;
    }

    /**
     * @param inspectTime
     */
    public void setInspectTime(Date inspectTime) {
        this.inspectTime = inspectTime;
    }

    /**
     * @return INSPECT_NOTE
     */
    public String getInspectNote() {
        return inspectNote;
    }

    /**
     * @param inspectNote
     */
    public void setInspectNote(String inspectNote) {
        this.inspectNote = inspectNote == null ? null : inspectNote.trim();
    }

    /**
     * @return PROJECT_RESULT
     */
    public String getProjectResult() {
        return projectResult;
    }

    /**
     * @param projectResult
     */
    public void setProjectResult(String projectResult) {
        this.projectResult = projectResult == null ? null : projectResult.trim();
    }

    /**
     * @return REVIEWER
     */
    public String getReviewer() {
        return reviewer;
    }

    /**
     * @param reviewer
     */
    public void setReviewer(String reviewer) {
        this.reviewer = reviewer == null ? null : reviewer.trim();
    }

    /**
     * @return REVIEW_TIME
     */
    public Date getReviewTime() {
        return reviewTime;
    }

    /**
     * @param reviewTime
     */
    public void setReviewTime(Date reviewTime) {
        this.reviewTime = reviewTime;
    }

    /**
     * @return REVIEW_NOTE
     */
    public String getReviewNote() {
        return reviewNote;
    }

    /**
     * @param reviewNote
     */
    public void setReviewNote(String reviewNote) {
        this.reviewNote = reviewNote == null ? null : reviewNote.trim();
    }

    /**
     * @return ISSUER
     */
    public String getIssuer() {
        return issuer;
    }

    /**
     * @param issuer
     */
    public void setIssuer(String issuer) {
        this.issuer = issuer == null ? null : issuer.trim();
    }

    /**
     * @return ISSUE_TIME
     */
    public Date getIssueTime() {
        return issueTime;
    }

    /**
     * @param issueTime
     */
    public void setIssueTime(Date issueTime) {
        this.issueTime = issueTime;
    }

    /**
     * @return VOID_FLAG
     */
    public String getVoidFlag() {
        return voidFlag;
    }

    /**
     * @param voidFlag
     */
    public void setVoidFlag(String voidFlag) {
        this.voidFlag = voidFlag == null ? null : voidFlag.trim();
    }

    /**
     * @return VOIDER
     */
    public String getVoider() {
        return voider;
    }

    /**
     * @param voider
     */
    public void setVoider(String voider) {
        this.voider = voider == null ? null : voider.trim();
    }

    /**
     * @return VOID_TIME
     */
    public Date getVoidTime() {
        return voidTime;
    }

    /**
     * @param voidTime
     */
    public void setVoidTime(Date voidTime) {
        this.voidTime = voidTime;
    }

    /**
     * @return RECEIPT_FLAG
     */
    public String getReceiptFlag() {
        return receiptFlag;
    }

    /**
     * @param receiptFlag
     */
    public void setReceiptFlag(String receiptFlag) {
        this.receiptFlag = receiptFlag == null ? null : receiptFlag.trim();
    }

    /**
     * @return RECEIPT_TIME
     */
    public Date getReceiptTime() {
        return receiptTime;
    }

    /**
     * @param receiptTime
     */
    public void setReceiptTime(Date receiptTime) {
        this.receiptTime = receiptTime;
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
     * @return YWCCBL
     */
    public BigDecimal getYwccbl() {
        return ywccbl;
    }

    /**
     * @param ywccbl
     */
    public void setYwccbl(BigDecimal ywccbl) {
        this.ywccbl = ywccbl;
    }

    /**
     * @return LXR
     */
    public String getLxr() {
        return lxr;
    }

    /**
     * @param lxr
     */
    public void setLxr(String lxr) {
        this.lxr = lxr == null ? null : lxr.trim();
    }

    /**
     * @return LXDH
     */
    public String getLxdh() {
        return lxdh;
    }

    /**
     * @param lxdh
     */
    public void setLxdh(String lxdh) {
        this.lxdh = lxdh == null ? null : lxdh.trim();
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
        sb.append(", nsrmc=").append(nsrmc);
        sb.append(", qyhgdm=").append(qyhgdm);
        sb.append(", swjgdm=").append(swjgdm);
        sb.append(", qylx=").append(qylx);
        sb.append(", flglcd=").append(flglcd);
        sb.append(", balx=").append(balx);
        sb.append(", year=").append(year);
        sb.append(", source=").append(source);
        sb.append(", status=").append(status);
        sb.append(", approveTime=").append(approveTime);
        sb.append(", deadline=").append(deadline);
        sb.append(", ywbs=").append(ywbs);
        sb.append(", inspector=").append(inspector);
        sb.append(", inspectTime=").append(inspectTime);
        sb.append(", inspectNote=").append(inspectNote);
        sb.append(", projectResult=").append(projectResult);
        sb.append(", reviewer=").append(reviewer);
        sb.append(", reviewTime=").append(reviewTime);
        sb.append(", reviewNote=").append(reviewNote);
        sb.append(", issuer=").append(issuer);
        sb.append(", issueTime=").append(issueTime);
        sb.append(", voidFlag=").append(voidFlag);
        sb.append(", voider=").append(voider);
        sb.append(", voidTime=").append(voidTime);
        sb.append(", receiptFlag=").append(receiptFlag);
        sb.append(", receiptTime=").append(receiptTime);
        sb.append(", qygm=").append(qygm);
        sb.append(", ywccbl=").append(ywccbl);
        sb.append(", lxr=").append(lxr);
        sb.append(", lxdh=").append(lxdh);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", xgsj=").append(xgsj);
        sb.append(", note=").append(note);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}