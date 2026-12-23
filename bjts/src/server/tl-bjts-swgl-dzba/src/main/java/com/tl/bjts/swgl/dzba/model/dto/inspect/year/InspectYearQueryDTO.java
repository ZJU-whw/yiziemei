package com.tl.bjts.swgl.dzba.model.dto.inspect.year;

import com.tl.common.ext.model.BaseListDTO;

import java.util.Date;

/**
 * @描述: 年度单证核查立项-查询
 * @作者: likun
 * @时间: 2022/2/16 10:00
 */
public class InspectYearQueryDTO extends BaseListDTO {
    private String swjgdm; //税务机关
    private String year; //年度
    private String nsrsbh; //纳税人识别号
    private String nsrmc; //企业名称
    private String qyhgdm; //企业海关代码
    private String qylx; //企业类型(下拉框) 1:内资生产企业  2: 外商投资企业 3:外贸（工贸）企业 9:其他（特许退税）企业
    private String flglcd; //管理等级(下拉框 A、B、C、D)
    private String qygm; //企业规模(下拉框) 取值待定
    private String status; //项目状态(下拉框)  0 创建、1 审核、2复核、3发放、9结案
    private String balx; //备案方式(下拉框) 0-数字化备案 1-纸质备案
    private String source; //项目来源(下拉框)  0 指定 1随机
    private String inspector; //审核人
    private String yqbz ; //逾期标志(下拉框) 1:一周后逾期 2：一月后逾期  3：三月后逾期 9：已逾期

    // 以下为单证核查审核功能中使用
    private String reportStatus; // 上报状态(下拉框) 0：未上报 1：部分上报 2：已上报
    private String examineStatus; // 审核状态(下拉框) 0：未审核 1：部分审核 2：已审核
    private String projectResult; // 项目结论(下拉框) 1-合格 2-整改后合格、3-不合格

    // 以下为单证核查复核功能中使用
    private String reviewer; // 复核人
    private String reviewNote; // 复核意见

    private String queryType; // sh:审核列表  fh:复核列表
    private String inspectorQuery; // 审核、复核查询时使用
    private String reviewerQuery;  // 审核、复核查询时使用
    // 回证状态 0-未回证 1-已回证
    private String receiptFlag;

    /**
     *  电子税务局特色应用标志  Y-是  其他不是
     *  主要用于查询排除状态为创建的项目
     */
    private String dzswjTsglFlag;

    // 立项日期起
    private Date approveTimeStart;
    // 立项日期止
    private Date approveTimeEnd;
    // 回证日期起
    private Date receiptTimeStart;
    // 回证日期止
    private Date receiptTimeEnd;

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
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

    public String getQygm() {
        return qygm;
    }

    public void setQygm(String qygm) {
        this.qygm = qygm;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getBalx() {
        return balx;
    }

    public void setBalx(String balx) {
        this.balx = balx;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getInspector() {
        return inspector;
    }

    public void setInspector(String inspector) {
        this.inspector = inspector;
    }

    public String getYqbz() {
        return yqbz;
    }

    public void setYqbz(String yqbz) {
        this.yqbz = yqbz;
    }

    public String getReportStatus() {
        return reportStatus;
    }

    public void setReportStatus(String reportStatus) {
        this.reportStatus = reportStatus;
    }

    public String getExamineStatus() {
        return examineStatus;
    }

    public void setExamineStatus(String examineStatus) {
        this.examineStatus = examineStatus;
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

    public String getReviewNote() {
        return reviewNote;
    }

    public void setReviewNote(String reviewNote) {
        this.reviewNote = reviewNote;
    }

    public String getQueryType() {
        return queryType;
    }

    public void setQueryType(String queryType) {
        this.queryType = queryType;
    }

    public String getInspectorQuery() {
        return inspectorQuery;
    }

    public void setInspectorQuery(String inspectorQuery) {
        this.inspectorQuery = inspectorQuery;
    }

    public String getReviewerQuery() {
        return reviewerQuery;
    }

    public void setReviewerQuery(String reviewerQuery) {
        this.reviewerQuery = reviewerQuery;
    }

    public String getReceiptFlag() {
        return receiptFlag;
    }

    public void setReceiptFlag(String receiptFlag) {
        this.receiptFlag = receiptFlag;
    }

    public String getDzswjTsglFlag() {
        return dzswjTsglFlag;
    }

    public void setDzswjTsglFlag(String dzswjTsglFlag) {
        this.dzswjTsglFlag = dzswjTsglFlag;
    }

    public Date getApproveTimeStart() {
        return approveTimeStart;
    }

    public void setApproveTimeStart(Date approveTimeStart) {
        this.approveTimeStart = approveTimeStart;
    }

    public Date getApproveTimeEnd() {
        return approveTimeEnd;
    }

    public void setApproveTimeEnd(Date approveTimeEnd) {
        this.approveTimeEnd = approveTimeEnd;
    }

    public Date getReceiptTimeStart() {
        return receiptTimeStart;
    }

    public void setReceiptTimeStart(Date receiptTimeStart) {
        this.receiptTimeStart = receiptTimeStart;
    }

    public Date getReceiptTimeEnd() {
        return receiptTimeEnd;
    }

    public void setReceiptTimeEnd(Date receiptTimeEnd) {
        this.receiptTimeEnd = receiptTimeEnd;
    }

    @Override
    public String toString() {
        return "InspectYearQueryDTO{" +
                "swjgdm='" + swjgdm + '\'' +
                ", year='" + year + '\'' +
                ", nsrsbh='" + nsrsbh + '\'' +
                ", nsrmc='" + nsrmc + '\'' +
                ", qyhgdm='" + qyhgdm + '\'' +
                ", qylx='" + qylx + '\'' +
                ", flglcd='" + flglcd + '\'' +
                ", qygm='" + qygm + '\'' +
                ", status='" + status + '\'' +
                ", balx='" + balx + '\'' +
                ", source='" + source + '\'' +
                ", inspector='" + inspector + '\'' +
                ", yqbz='" + yqbz + '\'' +
                ", reportStatus='" + reportStatus + '\'' +
                ", examineStatus='" + examineStatus + '\'' +
                ", projectResult='" + projectResult + '\'' +
                ", reviewer='" + reviewer + '\'' +
                ", reviewNote='" + reviewNote + '\'' +
                ", queryType='" + queryType + '\'' +
                ", inspectorQuery='" + inspectorQuery + '\'' +
                ", reviewerQuery='" + reviewerQuery + '\'' +
                ", receiptFlag='" + receiptFlag + '\'' +
                ", dzswjTsglFlag='" + dzswjTsglFlag + '\'' +
                ", approveTimeStart=" + approveTimeStart +
                ", approveTimeEnd=" + approveTimeEnd +
                ", receiptTimeStart=" + receiptTimeStart +
                ", receiptTimeEnd=" + receiptTimeEnd +
                '}';
    }
}
