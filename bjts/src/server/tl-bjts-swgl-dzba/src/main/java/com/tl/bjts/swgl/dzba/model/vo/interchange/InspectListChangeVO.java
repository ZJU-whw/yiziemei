package com.tl.bjts.swgl.dzba.model.vo.interchange;

import java.util.Date;
import java.util.List;

/**
 * @描述: 核查任务列表（用于交互）
 * @作者: likun
 * @时间: 2021/3/17 17:05
 */
public class InspectListChangeVO {
    private List<InspectChangeVO> tasks;

    public List<InspectChangeVO> getTasks() {
        return tasks;
    }

    public void setTasks(List<InspectChangeVO> tasks) {
        this.tasks = tasks;
    }

    /**
     * 核查任务
     */
    public class InspectChangeVO{
        private Long taskid;
        private Long inspectNo;
        private String nsrsbh;
        private String nsrmc;
        private String customCode;
        private Date releaseTime;
        private Date deadline;
        private String inspectType;
        private String selfCheck;
        private String range;
        private String inspectState;
        private String inspectResult;
        private String taxNotice;//税务事项通知书
        private InspectMxChangeVO mx;  // 核查任务字表
        private InspectBusinessChangeVO business; //业务数据

        public Long getTaskid() {
            return taskid;
        }

        public void setTaskid(Long taskid) {
            this.taskid = taskid;
        }

        public Long getInspectNo() {
            return inspectNo;
        }

        public void setInspectNo(Long inspectNo) {
            this.inspectNo = inspectNo;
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

        public String getCustomCode() {
            return customCode;
        }

        public void setCustomCode(String customCode) {
            this.customCode = customCode;
        }

        public Date getReleaseTime() {
            return releaseTime;
        }

        public void setReleaseTime(Date releaseTime) {
            this.releaseTime = releaseTime;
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

        public String getInspectResult() {
            return inspectResult;
        }

        public void setInspectResult(String inspectResult) {
            this.inspectResult = inspectResult;
        }

        public String getInspectType() {
            return inspectType;
        }

        public void setInspectType(String inspectType) {
            this.inspectType = inspectType;
        }

        public String getSelfCheck() {
            return selfCheck;
        }

        public void setSelfCheck(String selfCheck) {
            this.selfCheck = selfCheck;
        }

        public String getRange() {
            return range;
        }

        public void setRange(String range) {
            this.range = range;
        }

        public String getTaxNotice() {
            return taxNotice;
        }

        public void setTaxNotice(String taxNotice) {
            this.taxNotice = taxNotice;
        }

        public InspectMxChangeVO getMx() {
            return mx;
        }

        public void setMx(InspectMxChangeVO mx) {
            this.mx = mx;
        }

        public InspectBusinessChangeVO getBusiness() {
            return business;
        }

        public void setBusiness(InspectBusinessChangeVO business) {
            this.business = business;
        }
    }

    /**
     * 核查子任务
     */
    public class InspectMxChangeVO{
        private Long id;
        private Long inspectNo;
        private String sbnypc;
        private Date sbrq;
        private String entryId;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public Long getInspectNo() {
            return inspectNo;
        }

        public void setInspectNo(Long inspectNo) {
            this.inspectNo = inspectNo;
        }

        public String getSbnypc() {
            return sbnypc;
        }

        public void setSbnypc(String sbnypc) {
            this.sbnypc = sbnypc;
        }

        public Date getSbrq() {
            return sbrq;
        }

        public void setSbrq(Date sbrq) {
            this.sbrq = sbrq;
        }

        public String getEntryId() {
            return entryId;
        }

        public void setEntryId(String entryId) {
            this.entryId = entryId;
        }
    }

    /**
     * 出口业务明细
     */
    public class InspectBusinessChangeVO{
        private String entryId; //报关单/代理证明号
        private String sbywzl;//申报业务种类
        private String ownerScc; //生产销售单位社会信用代码
        private String ownerName; //生产销售单位名称
        private Date eDate; //出口日期
        private String contrNo;//合同协议号
        private String manualNo;//备案号
        private String trafName;//运输工具名称
        private String cusTrafMode;//	运输方式代码
        private String cusTrafModeName;//运输方式名称
        private String billNo;//提运单号
        private String supvModeCode;//贸易方式代码
        private String supvModeCodeName;//贸易方式名称
        private String cusTradeNationCode;//贸易国别(地区)代码
        private String cusTradeNationCodeName;//贸易国别(地区)名称
        private String ywlxCode;//业务类型代码
        private String ywlxName;//业务类型名称
        private String remark; //备注
        private String sbdwdm; // 委托报关单位代码
        private String sbdwmc; // 委托报关单位名称
        private String transMode; // 成交方式代码
        private String transModeName; // 成交方式名称
        private Date bgdsbrq; // 报关单申报日期

        public String getEntryId() {
            return entryId;
        }

        public void setEntryId(String entryId) {
            this.entryId = entryId;
        }

        public String getOwnerScc() {
            return ownerScc;
        }

        public void setOwnerScc(String ownerScc) {
            this.ownerScc = ownerScc;
        }

        public String getOwnerName() {
            return ownerName;
        }

        public void setOwnerName(String ownerName) {
            this.ownerName = ownerName;
        }

        public Date geteDate() {
            return eDate;
        }

        public void seteDate(Date eDate) {
            this.eDate = eDate;
        }

        public String getContrNo() {
            return contrNo;
        }

        public void setContrNo(String contrNo) {
            this.contrNo = contrNo;
        }

        public String getManualNo() {
            return manualNo;
        }

        public void setManualNo(String manualNo) {
            this.manualNo = manualNo;
        }

        public String getTrafName() {
            return trafName;
        }

        public void setTrafName(String trafName) {
            this.trafName = trafName;
        }

        public String getCusTrafMode() {
            return cusTrafMode;
        }

        public void setCusTrafMode(String cusTrafMode) {
            this.cusTrafMode = cusTrafMode;
        }

        public String getCusTrafModeName() {
            return cusTrafModeName;
        }

        public void setCusTrafModeName(String cusTrafModeName) {
            this.cusTrafModeName = cusTrafModeName;
        }

        public String getBillNo() {
            return billNo;
        }

        public void setBillNo(String billNo) {
            this.billNo = billNo;
        }

        public String getSupvModeCode() {
            return supvModeCode;
        }

        public void setSupvModeCode(String supvModeCode) {
            this.supvModeCode = supvModeCode;
        }

        public String getSupvModeCodeName() {
            return supvModeCodeName;
        }

        public void setSupvModeCodeName(String supvModeCodeName) {
            this.supvModeCodeName = supvModeCodeName;
        }

        public String getCusTradeNationCode() {
            return cusTradeNationCode;
        }

        public void setCusTradeNationCode(String cusTradeNationCode) {
            this.cusTradeNationCode = cusTradeNationCode;
        }

        public String getCusTradeNationCodeName() {
            return cusTradeNationCodeName;
        }

        public void setCusTradeNationCodeName(String cusTradeNationCodeName) {
            this.cusTradeNationCodeName = cusTradeNationCodeName;
        }

        public String getYwlxCode() {
            return ywlxCode;
        }

        public void setYwlxCode(String ywlxCode) {
            this.ywlxCode = ywlxCode;
        }

        public String getYwlxName() {
            return ywlxName;
        }

        public void setYwlxName(String ywlxName) {
            this.ywlxName = ywlxName;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

        public String getSbywzl() {
            return sbywzl;
        }

        public void setSbywzl(String sbywzl) {
            this.sbywzl = sbywzl;
        }

        public String getSbdwdm() {
            return sbdwdm;
        }

        public void setSbdwdm(String sbdwdm) {
            this.sbdwdm = sbdwdm;
        }

        public String getSbdwmc() {
            return sbdwmc;
        }

        public void setSbdwmc(String sbdwmc) {
            this.sbdwmc = sbdwmc;
        }

        public String getTransMode() {
            return transMode;
        }

        public void setTransMode(String transMode) {
            this.transMode = transMode;
        }

        public String getTransModeName() {
            return transModeName;
        }

        public void setTransModeName(String transModeName) {
            this.transModeName = transModeName;
        }

        public Date getBgdsbrq() {
            return bgdsbrq;
        }

        public void setBgdsbrq(Date bgdsbrq) {
            this.bgdsbrq = bgdsbrq;
        }
    }
}
