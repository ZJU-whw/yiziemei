package com.tl.bjts.swgl.dzba.model.vo.inspect.daily;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 日常审单核查查询
 * @作者: likun
 * @时间: 2022/2/11 17:16
 */
public class InspectDailyQueryVO {
    @ExcelSetting(colTitleName = "序号",width = 10,isFirst = true)
    private Long id; //序号
    private String swjgdm; //税务机关代码(前端隐藏)
    @ExcelSetting(colTitleName = "税务机关",width = 25)
    private String swjgmc; //税务机关(前端展示)
    @ExcelSetting(colTitleName = "纳税人识别号",width = 18)
    private String nsrsbh; //纳税人识别号
    @ExcelSetting(colTitleName = "企业名称",width = 25)
    private String nsrmc; //企业名称
    private String sbywzl; //申报业务种类
    @Dict("dzlx")
    @ExcelSetting(colTitleName = "申报业务种类")
    private String sbywzlName; //申报业务种类
    @ExcelSetting(colTitleName = "退税申报批次",width = 15)
    private String sbnypc; //退税申报批次
    @ExcelSetting(colTitleName = "报关单号")
    private String entryId; //报关单号
    private String status; //状态(前端隐藏)
    @Dict("inspect_status")
    @ExcelSetting(colTitleName = "状态",width = 10)
    private String statusName; //状态(前端显示，已转换为中文)
    @ExcelSetting(colTitleName = "下达人",width = 12)
    private String releaser; //下达人
    @ExcelSetting(colTitleName = "下达日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date releaseTime; //下达日期 yyyy-mm-dd hh:mm:ss
    @ExcelSetting(colTitleName = "上报日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date reportTime; //上报日期 yyyy-mm-dd hh:mm:ss
    @ExcelSetting(colTitleName = "逾期日期",width = 15)
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date overdule; //逾期日期 yyyy-mm-dd
    @ExcelSetting(colTitleName = "三新预警",width = 12)
    private Integer yjsl; //三新预警
    @ExcelSetting(colTitleName = "出口销售额(美元)")
    private BigDecimal je; //出口销售额(美元)
    @ExcelSetting(colTitleName = "退免税额")
    private BigDecimal se; //退免税额
    @ExcelSetting(colTitleName = "审核人",width = 12)
    private String examiner; //审核人
    @ExcelSetting(colTitleName = "审核日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date examineTime; //审核日期  yyyy-mm-dd hh:mm:ss
    @ExcelSetting(colTitleName = "审核结论",width = 15)
    @Dict("examine_result")
    private String examineResult; //审核结论
    @ExcelSetting(colTitleName = "审核结论",width = 25,isLast = true)
    private String examineNote; //审核意见
    private String range; //核查类型范围(前端隐藏)

    private String rangeName; //核查类型范围
    private String ywlxCode; //业务类型代码（前端隐藏）
    @JsonIgnore
    private Integer backCount; // 退回次数
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date sbrq; // 申报日期
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date ckrq; // 出口日期
    // 单证齐全标志 0-未齐全 1-已齐全
    private String dzqqbz;
    @Dict("dzqqbz")
    private String dzqqbzName;

    /**
     * 退税计算方式变更字段
     */
    private String tsjsfsChg;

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

    public String getReleaser() {
        return releaser;
    }

    public void setReleaser(String releaser) {
        this.releaser = releaser;
    }

    public Date getReleaseTime() {
        return releaseTime;
    }

    public void setReleaseTime(Date releaseTime) {
        this.releaseTime = releaseTime;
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

    public String getExaminer() {
        return examiner;
    }

    public void setExaminer(String examiner) {
        this.examiner = examiner;
    }

    public Date getExamineTime() {
        return examineTime;
    }

    public void setExamineTime(Date examineTime) {
        this.examineTime = examineTime;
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

    public String getYwlxCode() {
        return ywlxCode;
    }

    public void setYwlxCode(String ywlxCode) {
        this.ywlxCode = ywlxCode;
    }

    public Date getReportTime() {
        return reportTime;
    }

    public void setReportTime(Date reportTime) {
        this.reportTime = reportTime;
    }

    public String getSbywzlName() {
        return sbywzlName;
    }

    public void setSbywzlName(String sbywzlName) {
        this.sbywzlName = sbywzlName;
    }

    public Integer getBackCount() {
        return backCount;
    }

    public void setBackCount(Integer backCount) {
        this.backCount = backCount;
    }

    public Date getSbrq() {
        return sbrq;
    }

    public void setSbrq(Date sbrq) {
        this.sbrq = sbrq;
    }

    public String getTsjsfsChg() {
        return tsjsfsChg;
    }

    public void setTsjsfsChg(String tsjsfsChg) {
        this.tsjsfsChg = tsjsfsChg;
    }

    public String getRangeName() {
        return rangeName;
    }

    public void setRangeName(String rangeName) {
        this.rangeName = rangeName;
    }

    public Date getCkrq() {
        return ckrq;
    }

    public void setCkrq(Date ckrq) {
        this.ckrq = ckrq;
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
        return "InspectDailyQueryVO{" +
                "id=" + id +
                ", swjgdm='" + swjgdm + '\'' +
                ", swjgmc='" + swjgmc + '\'' +
                ", nsrsbh='" + nsrsbh + '\'' +
                ", nsrmc='" + nsrmc + '\'' +
                ", sbywzl='" + sbywzl + '\'' +
                ", sbywzlName='" + sbywzlName + '\'' +
                ", sbnypc='" + sbnypc + '\'' +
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
                ", sbrq=" + sbrq +
                ", ckrq=" + ckrq +
                ", dzqqbz='" + dzqqbz + '\'' +
                ", dzqqbzName='" + dzqqbzName + '\'' +
                ", tsjsfsChg='" + tsjsfsChg + '\'' +
                '}';
    }
}
