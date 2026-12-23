package com.tl.bjts.swgl.dzba.model.vo.inspect.year;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;

import java.util.Date;

/**
 * @描述: 年度单证核查项目基础信息
 * @作者: likun
 * @时间: 2022/2/17 13:52
 */
public class InspectProjectBaseinfoVO {
    private String swjgdm; //税务机关代码(前端隐藏)
    private String swjgmc; //税务机关
    private String nsrsbh; //纳税人识别号
    private String nsrmc; //企业名称
    private String qyhgdm; //企业海关代码
    @Dict("qylx_dm")
    private String qylx; //企业类型 (已转换为中文)
    private String flglcd; //管理等级
    private String year; //立项年度
    @Dict("inspect_balx")
    private String balx; //备案方式(已转换为中文)
    private String status; //项目状态(前端隐藏)
    @Dict("inspect_project_status")
    private String statusName; //项目状态(前端显示-已转换为中文)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date approveTime; //立项日期  yyyy-mm-dd hh:mm:ss
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date receiptTime; //回证日期 yyyy-mm-dd hh:mm:ss
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date deadline; //项目期限
    @Dict("qygm_full")
    private String qygm; //企业规模
    private String inspector; //审核人
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date inspectTime; //核查完成日期 yyyy-mm-dd hh:mm:ss
    @Dict("project_result")
    private String projectResult; //项目结论
    private String inspectNote; //核查意见
    private String reviewer; //复核人
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date reviewTime; //复核日期 yyyy-mm-dd hh:mm:ss
    private String reviewNote; //复核意见
    private String issuer; //发放人
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date issueTime; //发放日期 yyyy-mm-dd hh:mm:ss
    private String lxr; //联系人
    private String lxdh; //联系电话
    private Integer ywbs; //业务笔数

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

    public Date getInspectTime() {
        return inspectTime;
    }

    public void setInspectTime(Date inspectTime) {
        this.inspectTime = inspectTime;
    }

    public String getProjectResult() {
        return projectResult;
    }

    public void setProjectResult(String projectResult) {
        this.projectResult = projectResult;
    }

    public String getInspectNote() {
        return inspectNote;
    }

    public void setInspectNote(String inspectNote) {
        this.inspectNote = inspectNote;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public Date getReviewTime() {
        return reviewTime;
    }

    public void setReviewTime(Date reviewTime) {
        this.reviewTime = reviewTime;
    }

    public String getReviewNote() {
        return reviewNote;
    }

    public void setReviewNote(String reviewNote) {
        this.reviewNote = reviewNote;
    }

    public String getIssuer() {
        return issuer;
    }

    public void setIssuer(String issuer) {
        this.issuer = issuer;
    }

    public Date getIssueTime() {
        return issueTime;
    }

    public void setIssueTime(Date issueTime) {
        this.issueTime = issueTime;
    }

    public String getLxr() {
        return lxr;
    }

    public void setLxr(String lxr) {
        this.lxr = lxr;
    }

    public String getLxdh() {
        return lxdh;
    }

    public void setLxdh(String lxdh) {
        this.lxdh = lxdh;
    }

    public Integer getYwbs() {
        return ywbs;
    }

    public void setYwbs(Integer ywbs) {
        this.ywbs = ywbs;
    }
}
