package com.tl.bjts.swgl.dzba.model.vo.inspect.year;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.util.Date;

/**
 * @描述: 年度单证核查审核-查询返回vo
 * @作者: likun
 * @时间: 2022/2/21 17:46
 */
public class InspectYearQueryVO {
    private Long id; //单证核查项目序号，前端展示为序号
    private String swjgdm; //税务机关代码，前端隐藏
    @ExcelSetting(colTitleName = "状态",width = 10,isFirst = true)
    private String swjgmc; //税务机关
    @ExcelSetting(colTitleName = "纳税人识别号",width = 18)
    private String nsrsbh; //纳税人识别号
    @ExcelSetting(colTitleName = "企业名称",width = 25)
    private String nsrmc; //企业名称(可钻取，弹窗展示该项目的详情，参考下面客户端说明)
    @ExcelSetting(colTitleName = "企业海关代码",width = 15)
    private String qyhgdm; //企业海关代码
    @Dict("qylx_dm")
    @ExcelSetting(colTitleName = "企业类型",width = 15)
    private String qylx; //企业类型 (已转换为中文)
    @ExcelSetting(colTitleName = "管理等级",width = 10)
    private String flglcd; //管理等级
    @ExcelSetting(colTitleName = "年度",width = 10)
    private String year; //年度
    @Dict("inspect_balx")
    private String balx; //备案方式(已转换为中文)
    private String status; //项目状态(前端隐藏)
    @ExcelSetting(colTitleName = "项目状态",width = 10)
    @Dict("inspect_project_status")
    private String statusName; //项目状态(前端显示-已转换为中文)
    @ExcelSetting(colTitleName = "业务笔数",width = 10)
    private Integer ywbs; //业务笔数
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ExcelSetting(colTitleName = "立项日期")
    private Date approveTime; //立项日期  yyyy-mm-dd hh:mm:ss
    @ExcelSetting(colTitleName = "回证日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date receiptTime; //回证日期 yyyy-mm-dd hh:mm:ss
    @ExcelSetting(colTitleName = "项目期限",width = 15)
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date deadline; //项目期限 yyyy-mm-dd
    @ExcelSetting(colTitleName = "审核人",width = 12)
    private String inspector; //审核人
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ExcelSetting(colTitleName = "核查完成日期")
    private Date inspectTime; //核查完成日期 yyyy-mm-dd hh:mm:ss
    @Dict("project_result")
    @ExcelSetting(colTitleName = "项目结论",width = 15)
    private String projectResult; //项目结论(已转换为中文)
    @ExcelSetting(colTitleName = "复核人",width = 12)
    private String reviewer; //复核人
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ExcelSetting(colTitleName = "复核日期")
    private Date reviewTime; //复核日期 yyyy-mm-dd hh:mm:ss
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ExcelSetting(colTitleName = "发放日期")
    private Date issueTime; //发放日期 yyyy-mm-dd hh:mm:ss
    @Dict("qygm_simple")
    @ExcelSetting(colTitleName = "企业规模",width = 12,isLast = true)
    private String qygm; //企业规模
    // 核查意见
    private String inspectNote;
    // 回证状态
    private String receiptFlag;
    // 回证状态
    @Dict("receiptFlag")
    private String receiptFlagName;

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

    public Integer getYwbs() {
        return ywbs;
    }

    public void setYwbs(Integer ywbs) {
        this.ywbs = ywbs;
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

    public Date getIssueTime() {
        return issueTime;
    }

    public void setIssueTime(Date issueTime) {
        this.issueTime = issueTime;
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


    public String getInspectNote() {
        return inspectNote;
    }

    public void setInspectNote(String inspectNote) {
        this.inspectNote = inspectNote;
    }

    public String getReceiptFlag() {
        return receiptFlag;
    }

    public void setReceiptFlag(String receiptFlag) {
        this.receiptFlag = receiptFlag;
    }

    public String getReceiptFlagName() {
        return receiptFlagName;
    }

    public void setReceiptFlagName(String receiptFlagName) {
        this.receiptFlagName = receiptFlagName;
    }

    @Override
    public String toString() {
        return "InspectYearQueryVO{" +
                "id=" + id +
                ", swjgdm='" + swjgdm + '\'' +
                ", swjgmc='" + swjgmc + '\'' +
                ", nsrsbh='" + nsrsbh + '\'' +
                ", nsrmc='" + nsrmc + '\'' +
                ", qyhgdm='" + qyhgdm + '\'' +
                ", qylx='" + qylx + '\'' +
                ", flglcd='" + flglcd + '\'' +
                ", year='" + year + '\'' +
                ", balx='" + balx + '\'' +
                ", status='" + status + '\'' +
                ", statusName='" + statusName + '\'' +
                ", ywbs=" + ywbs +
                ", approveTime=" + approveTime +
                ", receiptTime=" + receiptTime +
                ", deadline=" + deadline +
                ", inspector='" + inspector + '\'' +
                ", inspectTime=" + inspectTime +
                ", projectResult='" + projectResult + '\'' +
                ", reviewer='" + reviewer + '\'' +
                ", reviewTime=" + reviewTime +
                ", issueTime=" + issueTime +
                ", qygm='" + qygm + '\'' +
                ", inspectNote='" + inspectNote + '\'' +
                ", receiptFlag='" + receiptFlag + '\'' +
                ", receiptFlagName='" + receiptFlagName + '\'' +
                '}';
    }
}
