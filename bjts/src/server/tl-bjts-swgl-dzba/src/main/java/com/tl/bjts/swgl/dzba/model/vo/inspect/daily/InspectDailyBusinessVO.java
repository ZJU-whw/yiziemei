package com.tl.bjts.swgl.dzba.model.vo.inspect.daily;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.tl.bjts.swgl.general.annotation.Dict;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 日常审单核查-在办-出口业务返回对象
 * @作者: likun
 * @时间: 2022/1/28 16:54
 */
public class InspectDailyBusinessVO {
    private Long id; // 日常审单核查业务序号
    private String entryId; //报关单号
    private String status; //状态(前端隐藏)
    @Dict("inspect_status")
    private String statusName; //状态(前端展示)，已经转换为中文
    private String releaser; //下达人
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date releaseTime; //下达日期 yyyy-mm-dd hh:mm:ss
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date reportTime; //上报日期 yyyy-mm-dd hh:mm:ss
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date overdule; //逾期日期 yyyy-mm-dd
    private Integer yjsl; //三新预警
    private BigDecimal je; //出口销售额(美元)
    private BigDecimal se; //退免税额
    private String examiner; //审核人
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date examineTime; //审核日期  yyyy-mm-dd hh:mm:ss
    @Dict("examine_result")
    private String examineResult; //审核结论
    private String examineNote; //审核意见
    private String range; //核查类型范围(前端隐藏)
    private String rangeName; //核查类型范围（前端展示，已转换为中文）
    private String ywlxCode; //业务类型代码（前端隐藏）
    @JsonIgnore
    private Integer backCount; // 退回数量
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date sbrq; // 申报日期

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getReleaser() {
        return releaser;
    }

    public void setReleaser(String releaser) {
        this.releaser = releaser;
    }



    public String getExaminer() {
        return examiner;
    }

    public void setExaminer(String examiner) {
        this.examiner = examiner;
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

    public String getYwlxCode() {
        return ywlxCode;
    }

    public void setYwlxCode(String ywlxCode) {
        this.ywlxCode = ywlxCode;
    }

    public Integer getBackCount() {
        return backCount;
    }

    public void setBackCount(Integer backCount) {
        this.backCount = backCount;
    }

    public Date getReleaseTime() {
        return releaseTime;
    }

    public void setReleaseTime(Date releaseTime) {
        this.releaseTime = releaseTime;
    }

    public Date getReportTime() {
        return reportTime;
    }

    public void setReportTime(Date reportTime) {
        this.reportTime = reportTime;
    }

    public Date getOverdule() {
        return overdule;
    }

    public void setOverdule(Date overdule) {
        this.overdule = overdule;
    }

    public Integer getYjsl() {
        return yjsl;
    }

    public void setYjsl(Integer yjsl) {
        this.yjsl = yjsl;
    }

    public BigDecimal getJe() {
        return je;
    }

    public void setJe(BigDecimal je) {
        this.je = je;
    }

    public BigDecimal getSe() {
        return se;
    }

    public void setSe(BigDecimal se) {
        this.se = se;
    }

    public Date getExamineTime() {
        return examineTime;
    }

    public void setExamineTime(Date examineTime) {
        this.examineTime = examineTime;
    }

    public Date getSbrq() {
        return sbrq;
    }

    public void setSbrq(Date sbrq) {
        this.sbrq = sbrq;
    }

    @Override
    public String toString() {
        return "InspectDailyBusinessVO{" +
                "id=" + id +
                ", entryId='" + entryId + '\'' +
                ", status='" + status + '\'' +
                ", statusName='" + statusName + '\'' +
                ", releaser='" + releaser + '\'' +
                ", releaseTime=" + releaseTime +
                ", reportTime=" + reportTime +
                ", overdule=" + overdule +
                ", yjsl=" + yjsl +
                ", je=" + je +
                ", se=" + se +
                ", examiner='" + examiner + '\'' +
                ", examineTime=" + examineTime +
                ", examineResult='" + examineResult + '\'' +
                ", examineNote='" + examineNote + '\'' +
                ", range='" + range + '\'' +
                ", rangeName='" + rangeName + '\'' +
                ", ywlxCode='" + ywlxCode + '\'' +
                ", backCount=" + backCount +
                '}';
    }
}
