package com.tl.bjts.swgl.dzba.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "EDOC_INSPECT_TASK")
public class InspectTaskProfile implements Serializable {
    @Id
    @Column(name = "INSPECT_NO")
    private BigDecimal inspectNo;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "NSRMC")
    private String nsrmc;

    @Column(name = "CUSTOM_CODE")
    private String customCode;

    @Column(name = "RELEASE_TIME")
    private Date releaseTime;

    @Column(name = "DEADLINE")
    private Date deadline;

    @Column(name = "INSPECT_STATE")
    private String inspectState;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "INSPECT_RESULT")
    private String inspectResult;

    @Column(name = "INSPECT_TIME")
    private Date inspectTime;

    @Column(name = "REPORT_TIME")
    private Date reportTime;

    @Column(name = "CREATE_TIME")
    private Date createTime;

    @Column(name = "INSPECT_TYPE")
    private String inspectType;

    @Column(name = "SELF_CHECK")
    private String selfCheck;

    @Column(name = "RANGE")
    private String range;

    @Column(name = "RELEASER")
    private String releaser;

    @Column(name = "REMARK")
    private String remark;

    @Column(name = "WITHDRAW_COUNT")
    private Integer withdrawCount;

    @Column(name = "TAX_NOTICE")
    private String taxNotice;

    private static final long serialVersionUID = 1L;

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
     * @return CUSTOM_CODE
     */
    public String getCustomCode() {
        return customCode;
    }

    /**
     * @param customCode
     */
    public void setCustomCode(String customCode) {
        this.customCode = customCode == null ? null : customCode.trim();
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
     * @return INSPECT_STATE
     */
    public String getInspectState() {
        return inspectState;
    }

    /**
     * @param inspectState
     */
    public void setInspectState(String inspectState) {
        this.inspectState = inspectState == null ? null : inspectState.trim();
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
     * @return INSPECT_RESULT
     */
    public String getInspectResult() {
        return inspectResult;
    }

    /**
     * @param inspectResult
     */
    public void setInspectResult(String inspectResult) {
        this.inspectResult = inspectResult == null ? null : inspectResult.trim();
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
     * @return CREATE_TIME
     */
    public Date getCreateTime() {
        return createTime;
    }

    /**
     * @param createTime
     */
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    /**
     * @return INSPECT_TYPE
     */
    public String getInspectType() {
        return inspectType;
    }

    /**
     * @param inspectType
     */
    public void setInspectType(String inspectType) {
        this.inspectType = inspectType == null ? null : inspectType.trim();
    }

    /**
     * @return SELF_CHECK
     */
    public String getSelfCheck() {
        return selfCheck;
    }

    /**
     * @param selfCheck
     */
    public void setSelfCheck(String selfCheck) {
        this.selfCheck = selfCheck == null ? null : selfCheck.trim();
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
     * @return REMARK
     */
    public String getRemark() {
        return remark;
    }

    /**
     * @param remark
     */
    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }

    /**
     * @return WITHDRAW_COUNT
     */
    public Integer getWithdrawCount() {
        return withdrawCount;
    }

    /**
     * @param withdrawCount
     */
    public void setWithdrawCount(Integer withdrawCount) {
        this.withdrawCount = withdrawCount;
    }

    /**
     * @return TAX_NOTICE
     */
    public String getTaxNotice() {
        return taxNotice;
    }

    /**
     * @param taxNotice
     */
    public void setTaxNotice(String taxNotice) {
        this.taxNotice = taxNotice == null ? null : taxNotice.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", inspectNo=").append(inspectNo);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", nsrmc=").append(nsrmc);
        sb.append(", customCode=").append(customCode);
        sb.append(", releaseTime=").append(releaseTime);
        sb.append(", deadline=").append(deadline);
        sb.append(", inspectState=").append(inspectState);
        sb.append(", status=").append(status);
        sb.append(", inspectResult=").append(inspectResult);
        sb.append(", inspectTime=").append(inspectTime);
        sb.append(", reportTime=").append(reportTime);
        sb.append(", createTime=").append(createTime);
        sb.append(", inspectType=").append(inspectType);
        sb.append(", selfCheck=").append(selfCheck);
        sb.append(", range=").append(range);
        sb.append(", releaser=").append(releaser);
        sb.append(", remark=").append(remark);
        sb.append(", withdrawCount=").append(withdrawCount);
        sb.append(", taxNotice=").append(taxNotice);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}