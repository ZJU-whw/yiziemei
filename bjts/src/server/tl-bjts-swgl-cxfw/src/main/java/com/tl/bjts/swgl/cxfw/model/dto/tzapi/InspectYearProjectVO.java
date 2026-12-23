package com.tl.bjts.swgl.cxfw.model.dto.tzapi;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.util.Date;

/**
 * @描述: 单证核查立项-查询返回
 * @作者: likun
 * @时间: 2022/2/16 10:10
 */
public class InspectYearProjectVO {
    private Long id; //单证核查项目序号，前端展示为序号
    private String swjgdm; //税务机关代码(前端隐藏)
    private String swjgmc; //税务机关
    private String nsrsbh; //纳税人识别号
    private String nsrmc; //企业名称
    private String year; //年度
    private String status; //项目状态(前端隐藏)
    @Dict("inspect_project_status")
    private String statusName; //项目状态(前端显示-已转换为中文)
    private String inspector; // 审核人
    private Integer ywbs;
    @ExcelSetting(colTitleName = "立项日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date approveTime; //立项日期  yyyy-mm-dd hh:mm:ss
    @ExcelSetting(colTitleName = "回证日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date receiptTime; //回证日期 yyyy-mm-dd hh:mm:ss
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date deadline; //项目期限
    @Dict("inspect_balx")
    private String balx; //备案方式(已转换为中文)
    private String qyhgdm; //企业海关代码
    @Dict("qylx_dm")
    private String qylx; //企业类型 (已转换为中文)
    @Dict("qygm_simple")
    private String qygm; //企业规模
    private String flglcd; //管理等级

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date inspectTime; //核查完成日期 yyyy-mm-dd hh:mm:ss

    @Dict("project_result")
    private String projectResult; //项目结论(已转换为中文)
    private String reviewer; //复核人
    //复核日期 yyyy-mm-dd hh:mm:ss
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date reviewTime;
    //发放日期 yyyy-mm-dd hh:mm:ss
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date issueTime;
    // 核查意见
    private String inspectNote;
    // 回证状态
    private String receiptFlag;
    // 回证状态
    @Dict("receiptFlag")
    private String receiptFlagName;

    public Date getInspectTime() {
        return this.inspectTime;

    }

    public void setInspectTime(Date inspectTime) {
        this.inspectTime = inspectTime;
    }

    public String getProjectResult() {
        return this.projectResult;

    }

    public void setProjectResult(String projectResult) {
        this.projectResult = projectResult;
    }

    public String getReviewer() {
        return this.reviewer;

    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public Date getReviewTime() {
        return this.reviewTime;

    }

    public void setReviewTime(Date reviewTime) {
        this.reviewTime = reviewTime;
    }

    public Date getIssueTime() {
        return this.issueTime;

    }

    public void setIssueTime(Date issueTime) {
        this.issueTime = issueTime;
    }

    public String getInspectNote() {
        return this.inspectNote;

    }

    public void setInspectNote(String inspectNote) {
        this.inspectNote = inspectNote;
    }

    public String getReceiptFlag() {
        return this.receiptFlag;

    }

    public void setReceiptFlag(String receiptFlag) {
        this.receiptFlag = receiptFlag;
    }

    public String getReceiptFlagName() {
        return this.receiptFlagName;

    }

    public void setReceiptFlagName(String receiptFlagName) {
        this.receiptFlagName = receiptFlagName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getQylx() {
        return qylx;
    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public String getFlglcd() {
        return flglcd;
    }

    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getBalx() {
        return balx;
    }

    public void setBalx(String balx) {
        this.balx = balx;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatusName() {
        return statusName;
    }

    public void setStatusName(String statusName) {
        this.statusName = statusName;
    }

    public Date getApproveTime() {
        return approveTime;
    }

    public void setApproveTime(Date approveTime) {
        this.approveTime = approveTime;
    }

    public Date getReceiptTime() {
        return receiptTime;
    }

    public void setReceiptTime(Date receiptTime) {
        this.receiptTime = receiptTime;
    }

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    public String getQygm() {
        return qygm;
    }

    public void setQygm(String qygm) {
        this.qygm = qygm;
    }

    public String getInspector() {
        return inspector;
    }

    public void setInspector(String inspector) {
        this.inspector = inspector;
    }

    public Integer getYwbs() {
        return ywbs;
    }

    public void setYwbs(Integer ywbs) {
        this.ywbs = ywbs;
    }

    @Override
    public String toString() {
        return "InspectYearProjectVO{" +
                "id=" + id +
                ", swjgdm='" + swjgdm + '\'' +
                ", swjgmc='" + swjgmc + '\'' +
                ", nsrsbh='" + nsrsbh + '\'' +
                ", nsrmc='" + nsrmc + '\'' +
                ", year='" + year + '\'' +
                ", status='" + status + '\'' +
                ", statusName='" + statusName + '\'' +
                ", inspector='" + inspector + '\'' +
                ", ywbs=" + ywbs +
                ", approveTime=" + approveTime +
                ", receiptTime=" + receiptTime +
                ", deadline=" + deadline +
                ", balx='" + balx + '\'' +
                ", qyhgdm='" + qyhgdm + '\'' +
                ", qylx='" + qylx + '\'' +
                ", qygm='" + qygm + '\'' +
                ", flglcd='" + flglcd + '\'' +
                '}';
    }
}
