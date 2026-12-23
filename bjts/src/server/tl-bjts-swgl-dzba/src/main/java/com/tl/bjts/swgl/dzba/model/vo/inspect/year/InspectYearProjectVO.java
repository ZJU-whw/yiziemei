package com.tl.bjts.swgl.dzba.model.vo.inspect.year;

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
    @ExcelSetting(colTitleName = "税务机关",width = 25)
    private String swjgmc; //税务机关
    @ExcelSetting(colTitleName = "纳税人识别号",width = 18)
    private String nsrsbh; //纳税人识别号
    @ExcelSetting(colTitleName = "企业名称",width = 25)
    private String nsrmc; //企业名称
    @ExcelSetting(colTitleName = "年度",width = 10)
    private String year; //年度
    private String status; //项目状态(前端隐藏)
    @ExcelSetting(colTitleName = "项目状态",width = 12)
    @Dict("inspect_project_status")
    private String statusName; //项目状态(前端显示-已转换为中文)
    @ExcelSetting(colTitleName = "审核人",width = 12)
    private String inspector; // 审核人
    @ExcelSetting(colTitleName = "业务笔数",width = 12)
    private Integer ywbs;
    @ExcelSetting(colTitleName = "立项日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date approveTime; //立项日期  yyyy-mm-dd hh:mm:ss
    @ExcelSetting(colTitleName = "回证日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date receiptTime; //回证日期 yyyy-mm-dd hh:mm:ss
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ExcelSetting(colTitleName = "项目期限",width = 15)
    private Date deadline; //项目期限
    @Dict("inspect_balx")
    @ExcelSetting(colTitleName = "备案方式",width = 12)
    private String balx; //备案方式(已转换为中文)
    @ExcelSetting(colTitleName = "企业海关代码",width = 15)
    private String qyhgdm; //企业海关代码
    @Dict("qylx_dm")
    @ExcelSetting(colTitleName = "企业类型",width = 15)
    private String qylx; //企业类型 (已转换为中文)
    @Dict("qygm_simple")
    @ExcelSetting(colTitleName = "企业规模",width = 10)
    private String qygm; //企业规模
    @ExcelSetting(colTitleName = "管理等级",width = 10,isLast = true)
    private String flglcd; //管理等级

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
