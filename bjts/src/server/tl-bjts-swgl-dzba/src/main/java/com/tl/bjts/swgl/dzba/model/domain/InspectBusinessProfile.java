package com.tl.bjts.swgl.dzba.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "EDOC_INSPECT_BUSINESS")
public class InspectBusinessProfile implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "PROJECT_ID")
    private BigDecimal projectId;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "SBYWZL")
    private String sbywzl;

    @Column(name = "SBNYPC")
    private String sbnypc;

    @Column(name = "SBRQ")
    private Date sbrq;

    @Column(name = "ENTRY_ID")
    private String entryId;

    @Column(name = "YWLX_CODE")
    private String ywlxCode;

    @Column(name = "JE")
    private BigDecimal je;

    @Column(name = "SE")
    private BigDecimal se;

    @Column(name = "RELEASER")
    private String releaser;

    @Column(name = "RELEASE_TIME")
    private Date releaseTime;

    @Column(name = "REPORT_TIME")
    private Date reportTime;

    @Column(name = "EXAMINER")
    private String examiner;

    @Column(name = "EXAMINE_TIME")
    private Date examineTime;

    @Column(name = "EXAMINE_RESULT")
    private String examineResult;

    @Column(name = "EXAMINE_NOTE")
    private String examineNote;

    @Column(name = "RETURNEE")
    private String returnee;

    @Column(name = "BACK_TIME")
    private Date backTime;

    @Column(name = "BACK_COUNT")
    private Integer backCount;

    @Column(name = "RANGE")
    private String range;

    @Column(name = "SKCLBZ")
    private String skclbz;

    @Column(name = "SKCLJE")
    private BigDecimal skclje;

    @Column(name = "CJSJ")
    private Date cjsj;

    @Column(name = "XGSJ")
    private Date xgsj;

    @Column(name = "NOTE")
    private String note;

    @Column(name = "BACK_REASON")
    private String backReason;

    @Column(name = "QTXGZL_MSG")
    private String qtxgzlMsg;

    /** 货物运输代理资料说明（0310），独立列不复用 qtxgzlMsg */
    @Column(name = "HWYSDLCL_MSG")
    private String hwysdlclMsg;

    private static final long serialVersionUID = 1L;

    public String getQtxgzlMsg() {
        return this.qtxgzlMsg;

    }

    public void setQtxgzlMsg(String qtxgzlMsg) {
        this.qtxgzlMsg = qtxgzlMsg;
    }

    public String getHwysdlclMsg() {
        return this.hwysdlclMsg;
    }

    public void setHwysdlclMsg(String hwysdlclMsg) {
        this.hwysdlclMsg = hwysdlclMsg;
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
     * @return PROJECT_ID
     */
    public BigDecimal getProjectId() {
        return projectId;
    }

    /**
     * @param projectId
     */
    public void setProjectId(BigDecimal projectId) {
        this.projectId = projectId;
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
     * @return SBYWZL
     */
    public String getSbywzl() {
        return sbywzl;
    }

    /**
     * @param sbywzl
     */
    public void setSbywzl(String sbywzl) {
        this.sbywzl = sbywzl == null ? null : sbywzl.trim();
    }

    /**
     * @return SBNYPC
     */
    public String getSbnypc() {
        return sbnypc;
    }

    /**
     * @param sbnypc
     */
    public void setSbnypc(String sbnypc) {
        this.sbnypc = sbnypc == null ? null : sbnypc.trim();
    }

    /**
     * @return SBRQ
     */
    public Date getSbrq() {
        return sbrq;
    }

    /**
     * @param sbrq
     */
    public void setSbrq(Date sbrq) {
        this.sbrq = sbrq;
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
     * @return YWLX_CODE
     */
    public String getYwlxCode() {
        return ywlxCode;
    }

    /**
     * @param ywlxCode
     */
    public void setYwlxCode(String ywlxCode) {
        this.ywlxCode = ywlxCode == null ? null : ywlxCode.trim();
    }

    /**
     * @return JE
     */
    public BigDecimal getJe() {
        return je;
    }

    /**
     * @param je
     */
    public void setJe(BigDecimal je) {
        this.je = je;
    }

    /**
     * @return SE
     */
    public BigDecimal getSe() {
        return se;
    }

    /**
     * @param se
     */
    public void setSe(BigDecimal se) {
        this.se = se;
    }

    /**
     * @return RELEASER
     */
    public String getReleaser() {
        return releaser;
    }

    /**
     * @param releaser
     */
    public void setReleaser(String releaser) {
        this.releaser = releaser == null ? null : releaser.trim();
    }

    /**
     * @return RELEASE_TIME
     */
    public Date getReleaseTime() {
        return releaseTime;
    }

    /**
     * @param releaseTime
     */
    public void setReleaseTime(Date releaseTime) {
        this.releaseTime = releaseTime;
    }

    /**
     * @return REPORT_TIME
     */
    public Date getReportTime() {
        return reportTime;
    }

    /**
     * @param reportTime
     */
    public void setReportTime(Date reportTime) {
        this.reportTime = reportTime;
    }

    /**
     * @return EXAMINER
     */
    public String getExaminer() {
        return examiner;
    }

    /**
     * @param examiner
     */
    public void setExaminer(String examiner) {
        this.examiner = examiner == null ? null : examiner.trim();
    }

    /**
     * @return EXAMINE_TIME
     */
    public Date getExamineTime() {
        return examineTime;
    }

    /**
     * @param examineTime
     */
    public void setExamineTime(Date examineTime) {
        this.examineTime = examineTime;
    }

    /**
     * @return EXAMINE_RESULT
     */
    public String getExamineResult() {
        return examineResult;
    }

    /**
     * @param examineResult
     */
    public void setExamineResult(String examineResult) {
        this.examineResult = examineResult == null ? null : examineResult.trim();
    }

    /**
     * @return EXAMINE_NOTE
     */
    public String getExamineNote() {
        return examineNote;
    }

    /**
     * @param examineNote
     */
    public void setExamineNote(String examineNote) {
        this.examineNote = examineNote == null ? null : examineNote.trim();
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
     * @return BACK_COUNT
     */
    public Integer getBackCount() {
        return backCount;
    }

    /**
     * @param backCount
     */
    public void setBackCount(Integer backCount) {
        this.backCount = backCount;
    }

    /**
     * @return RANGE
     */
    public String getRange() {
        return range;
    }

    /**
     * @param range
     */
    public void setRange(String range) {
        this.range = range == null ? null : range.trim();
    }

    /**
     * @return SKCLBZ
     */
    public String getSkclbz() {
        return skclbz;
    }

    /**
     * @param skclbz
     */
    public void setSkclbz(String skclbz) {
        this.skclbz = skclbz == null ? null : skclbz.trim();
    }

    /**
     * @return SKCLJE
     */
    public BigDecimal getSkclje() {
        return skclje;
    }

    /**
     * @param skclje
     */
    public void setSkclje(BigDecimal skclje) {
        this.skclje = skclje;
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

    @Override
    public String toString() {
        String sb = getClass().getSimpleName() +
                " [" +
                "Hash = " + hashCode() +
                ", id=" + id +
                ", projectId=" + projectId +
                ", status=" + status +
                ", sbywzl=" + sbywzl +
                ", sbnypc=" + sbnypc +
                ", sbrq=" + sbrq +
                ", entryId=" + entryId +
                ", ywlxCode=" + ywlxCode +
                ", je=" + je +
                ", se=" + se +
                ", releaser=" + releaser +
                ", releaseTime=" + releaseTime +
                ", reportTime=" + reportTime +
                ", examiner=" + examiner +
                ", examineTime=" + examineTime +
                ", examineResult=" + examineResult +
                ", examineNote=" + examineNote +
                ", returnee=" + returnee +
                ", backTime=" + backTime +
                ", backCount=" + backCount +
                ", range=" + range +
                ", skclbz=" + skclbz +
                ", skclje=" + skclje +
                ", cjsj=" + cjsj +
                ", xgsj=" + xgsj +
                ", note=" + note +
                ", backReason=" + backReason +
                ", serialVersionUID=" + serialVersionUID +
                "]";
        return sb;
    }
}