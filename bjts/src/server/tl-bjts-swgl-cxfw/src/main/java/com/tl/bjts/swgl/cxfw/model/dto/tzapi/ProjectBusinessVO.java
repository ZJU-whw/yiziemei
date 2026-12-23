package com.tl.bjts.swgl.cxfw.model.dto.tzapi;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;

import java.util.Date;
import java.util.List;

/**
 * @描述: 年度单证核查项目-出口业务数据
 * @作者: likun
 * @时间: 2022/2/17 14:37
 */
public class ProjectBusinessVO {
    private Long id; //单证核查业务序号
    private String nsrsbh; //纳税人识别号
    private String nsrmc; //企业名称
    @Dict("dzlx")
    private String sbywzl; //申报业务种类
    private String sbnypc; //申报年月批次
    private String entryId; //报关单号
    private String status; //状态(前端隐藏)
    @Dict("inspect_status")
    private String statusName; //状态(前端显示-已转换为中文)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date reportTime; //上报日期  yyyy-mm-dd hh:mm:ss
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date examineTime; //审核日期 yyyy-mm-dd hh:mm:ss
    private String range; //单证核查范围(前端隐藏)
    private String rangeName; //单证核查范围(前端显示-已转化为中文)
    private Integer backCount; //退回次数(前端隐藏)
    private String backReason; //退回原因
    private String ywlxCode; //业务类型代码(前端隐藏)
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date ckrq; // 出口日期
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date sbrq; // 申报日期
    /**
     *  申报日期在单证备案开通之前标记，Y/N
     */
    private String sbrqBeforeApply;
    // 退回时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date backTime;
    // 审核结论
    @Dict("examine_result")
    private String examineResult;
    // 审核意见
    private String examineNote;
    private String dzqqbz;
    @Dict("dzqqbz")
    private String dzqqbzName;

    private String swjgdm;

    private String swjgmc;

    private List<DzbaClientFileVo> docFileList;

    public String getSwjgdm() {
        return this.swjgdm;

    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getSwjgmc() {
        return this.swjgmc;

    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public List<DzbaClientFileVo> getDocFileList() {
        return this.docFileList;

    }

    public void setDocFileList(List<DzbaClientFileVo> docFileList) {
        this.docFileList = docFileList;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getSbywzl() {
        return sbywzl;
    }

    public void setSbywzl(String sbywzl) {
        this.sbywzl = sbywzl;
    }

    public String getSbnypc() {
        return sbnypc;
    }

    public void setSbnypc(String sbnypc) {
        this.sbnypc = sbnypc;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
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

    public Date getReportTime() {
        return reportTime;
    }

    public void setReportTime(Date reportTime) {
        this.reportTime = reportTime;
    }

    public Date getExamineTime() {
        return examineTime;
    }

    public void setExamineTime(Date examineTime) {
        this.examineTime = examineTime;
    }

    public String getRange() {
        return range;
    }

    public void setRange(String range) {
        this.range = range;
    }

    public String getRangeName() {
        return rangeName;
    }

    public void setRangeName(String rangeName) {
        this.rangeName = rangeName;
    }

    public Integer getBackCount() {
        return backCount;
    }

    public void setBackCount(Integer backCount) {
        this.backCount = backCount;
    }

    public String getBackReason() {
        return backReason;
    }

    public void setBackReason(String backReason) {
        this.backReason = backReason;
    }

    public String getYwlxCode() {
        return ywlxCode;
    }

    public void setYwlxCode(String ywlxCode) {
        this.ywlxCode = ywlxCode;
    }

    public Date getCkrq() {
        return ckrq;
    }

    public void setCkrq(Date ckrq) {
        this.ckrq = ckrq;
    }

    public Date getSbrq() {
        return sbrq;
    }

    public void setSbrq(Date sbrq) {
        this.sbrq = sbrq;
    }

    public String getSbrqBeforeApply() {
        return sbrqBeforeApply;
    }

    public void setSbrqBeforeApply(String sbrqBeforeApply) {
        this.sbrqBeforeApply = sbrqBeforeApply;
    }

    public Date getBackTime() {
        return backTime;
    }

    public void setBackTime(Date backTime) {
        this.backTime = backTime;
    }

    public String getExamineResult() {
        return examineResult;
    }

    public void setExamineResult(String examineResult) {
        this.examineResult = examineResult;
    }

    public String getExamineNote() {
        return examineNote;
    }

    public void setExamineNote(String examineNote) {
        this.examineNote = examineNote;
    }

    public String getDzqqbz() {
        return dzqqbz;
    }

    public void setDzqqbz(String dzqqbz) {
        this.dzqqbz = dzqqbz;
    }

    public String getDzqqbzName() {
        return dzqqbzName;
    }

    public void setDzqqbzName(String dzqqbzName) {
        this.dzqqbzName = dzqqbzName;
    }

    @Override
    public String toString() {
        return "ProjectBusinessVO{" +
                "id=" + id +
                ", nsrsbh='" + nsrsbh + '\'' +
                ", nsrmc='" + nsrmc + '\'' +
                ", sbywzl='" + sbywzl + '\'' +
                ", sbnypc='" + sbnypc + '\'' +
                ", entryId='" + entryId + '\'' +
                ", status='" + status + '\'' +
                ", statusName='" + statusName + '\'' +
                ", reportTime=" + reportTime +
                ", examineTime=" + examineTime +
                ", range='" + range + '\'' +
                ", rangeName='" + rangeName + '\'' +
                ", backCount=" + backCount +
                ", backReason='" + backReason + '\'' +
                ", ywlxCode='" + ywlxCode + '\'' +
                ", ckrq=" + ckrq +
                ", sbrq=" + sbrq +
                ", sbrqBeforeApply='" + sbrqBeforeApply + '\'' +
                ", backTime=" + backTime +
                ", examineResult='" + examineResult + '\'' +
                ", examineNote='" + examineNote + '\'' +
                ", dzqqbz='" + dzqqbz + '\'' +
                ", dzqqbzName='" + dzqqbzName + '\'' +
                '}';
    }
}
