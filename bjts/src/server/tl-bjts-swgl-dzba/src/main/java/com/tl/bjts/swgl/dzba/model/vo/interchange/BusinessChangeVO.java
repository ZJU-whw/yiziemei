package com.tl.bjts.swgl.dzba.model.vo.interchange;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 日常审单核查、年度单证核查业务(交互对象)
 * @作者: likun
 * @时间: 2022/2/15 11:22
 */
public class BusinessChangeVO {

    private Long inspectNo; //日常审单核查业务序号,年度单证核查业务序号
    private String sbywzl; //申报业务种类
    private String sbnypc; //申报年月批次
    private Date sbrq; //申报日期
    private String entryId; //报关单号(18位)
    private BigDecimal je; //出口销售额(美元)
    private BigDecimal se; //申报退免税额
    private Integer yjsl; //预警数量
    private String range; //单证类型范围，以逗号隔开，值为单证类型代码
    private String releaser; //下达人
    private Date releaseTime; //下达日期
    private String ownerScc; //生产销售单位社会信用代码
    private String ownerName; //生产销售单位名称
    private Date eDate; //出口日期
    private String contrNo; //合同协议号
    private String manualNo; //备案号
    private String trafName; //运输工具名称
    private String cusTrafMode; //运输方式代码
    private String cusTrafModeName; //运输方式名称
    private String billNo; //提运单号
    private String supvModeCode; //贸易方式代码
    private String supvModeCodeName; //贸易方式名称
    private String cusTradeNationCode; //贸易国别(地区)代码
    private String cusTradeNationCodeName; //贸易国别(地区)名称
    private String ywlxCode; //业务类型代码
    private String ywlxName; //业务类型名称
    private String remark; //备注
    private String sbdwdm; // 委托报关单位代码
    private String sbdwmc; // 委托报关单位名称
    private String transMode; // 成交方式代码
    private String transModeName; // 成交方式名称
    private Date bgdsbrq; // 报关单申报日期

    private WlxxVO wlxx; // 物流信息VO（来自CKLLFX_DATA_BGDWL表）
    private String qtxgzlMsg;
    private String hwysdlclMsg; // 货物运输代理资料说明（0310，字段名与易税云 RPC 对齐）
    private String noFileRanges;

    public String getQtxgzlMsg() {
        return this.qtxgzlMsg;

    }

    public void setQtxgzlMsg(String qtxgzlMsg) {
        this.qtxgzlMsg = qtxgzlMsg;
    }

    public String getHwysdlclMsg() {
        return this.hwysdlclMsg;
    }

    public void setHwysdlclMsg(String hwysdlclMsg) {
        this.hwysdlclMsg = hwysdlclMsg;
    }

    public String getNoFileRanges() {
        return this.noFileRanges;

    }

    public void setNoFileRanges(String noFileRanges) {
        this.noFileRanges = noFileRanges;
    }

    public Long getInspectNo() {
        return inspectNo;
    }

    public void setInspectNo(Long inspectNo) {
        this.inspectNo = inspectNo;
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

    public Integer getYjsl() {
        return yjsl;
    }

    public void setYjsl(Integer yjsl) {
        this.yjsl = yjsl;
    }

    public String getRange() {
        return range;
    }

    public void setRange(String range) {
        this.range = range;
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

    public WlxxVO getWlxx() {
        return wlxx;
    }

    public void setWlxx(WlxxVO wlxx) {
        this.wlxx = wlxx;
    }
}
