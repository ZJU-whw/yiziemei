package com.tl.bjts.swgl.dzba.model.vo.inspect;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.util.Date;

/**
 * @描述: 核查任务返回对象
 * @作者: likun
 * @时间: 2021/3/12 16:58
 */
public class InspectQueryVO {
    @ExcelSetting(colTitleName = "核查序号",width = 12,isFirst = true)
    private Long inspectNo;
    @ExcelSetting(colTitleName = "税务机关",width = 25)
    private String swjgmc;
    @ExcelSetting(colTitleName = "企业名称",width = 25)
    private String nsrmc;
    @ExcelSetting(colTitleName = "退税申报批次",width = 15)
    private String sbnypc;
    @ExcelSetting(colTitleName = "报关单号")
    private String entryId;
    private String status;
    @ExcelSetting(colTitleName = "状态",width = 8)
    @Dict("inspect_status")
    private String statusName;
    @ExcelSetting(colTitleName = "下达人",width = 12)
    private String releaser;
    @ExcelSetting(colTitleName = "下达日期",width = 12)
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date releaseTime;
    @ExcelSetting(colTitleName = "企业海关代码",width = 15)
    private String qyhgdm;
    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh;
    @ExcelSetting(colTitleName = "退税申报业务种类",width = 18)
    private String sbywzl;
    @ExcelSetting(colTitleName = "上报日期",width = 12)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date reportTime;
    @ExcelSetting(colTitleName = "核查日期",width = 12)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date inspectTime;
    @ExcelSetting(colTitleName = "资料报送期限",width = 12)
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date deadline;
    @ExcelSetting(colTitleName = "审核意见",width = 30)
    private String inspectState;
    @ExcelSetting(colTitleName = "单证核查范围",width = 50)
    private String range;
    @ExcelSetting(colTitleName = "退回原因",width = 40)
    private String withdrawReason;
    @JsonIgnore
    private Long withdrawCount;
    private String ywlxCode;
    @JsonIgnore
    private Date sbrq;

    public Long getInspectNo() {
        return inspectNo;
    }

    public void setInspectNo(Long inspectNo) {
        this.inspectNo = inspectNo;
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

    public Date getInspectTime() {
        return inspectTime;
    }

    public void setInspectTime(Date inspectTime) {
        this.inspectTime = inspectTime;
    }

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    public String getInspectState() {
        return inspectState;
    }

    public void setInspectState(String inspectState) {
        this.inspectState = inspectState;
    }

    public String getReleaser() {
        return releaser;
    }

    public void setReleaser(String releaser) {
        this.releaser = releaser;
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

    public String getRange() {
        return range;
    }

    public void setRange(String range) {
        this.range = range;
    }

    public Long getWithdrawCount() {
        return withdrawCount;
    }

    public void setWithdrawCount(Long withdrawCount) {
        this.withdrawCount = withdrawCount;
    }

    public String getWithdrawReason() {
        return withdrawReason;
    }

    public void setWithdrawReason(String withdrawReason) {
        this.withdrawReason = withdrawReason;
    }

    public String getYwlxCode() {
        return ywlxCode;
    }

    public void setYwlxCode(String ywlxCode) {
        this.ywlxCode = ywlxCode;
    }

    public Date getSbrq() {
        return sbrq;
    }

    public void setSbrq(Date sbrq) {
        this.sbrq = sbrq;
    }
}
