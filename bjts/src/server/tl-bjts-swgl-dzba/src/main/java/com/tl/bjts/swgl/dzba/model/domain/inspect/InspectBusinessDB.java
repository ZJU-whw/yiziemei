package com.tl.bjts.swgl.dzba.model.domain.inspect;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 核查业务数据-从数据库查询
 * @作者: likun
 * @时间: 2022/3/8 16:31
 */
public class InspectBusinessDB {
    private String entryId; //报关单号(18位)
    private String dlzmh; //代理证明号(18位)
    private String sbxh; //申报序号(8位)
    private String ckfpNo; //出口发票，以逗号隔开
    private String sz; // 税种 V:增值税 C:消费税
    private String jhfpNo; //进货发票(进货凭证号)，以逗号隔开
    private BigDecimal je;//金额
    private BigDecimal se;//税额

    //以下为报关单相关信息
    private String ownerScc; //生产销售单位海关代码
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
    private String ywlxCode; //业务类型代码
    private String ywlxName; //业务类型名称
    private String sbdwdm; // 委托报关单位代码
    private String sbdwmc; // 委托报关单位名称
    private String transMode; // 成交方式代码
    private String transModeName; // 成交方式名称
    private Date bgdsbrq; // 报关单申报日期

    private String sbywzl; // 申报业务种类代码
    private String sbywzlName; // 申报业务种类
    private String sbnypc; // 申报年月批次
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date sbrq;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date slrq; //受理日期
    private String ywgjz; //业务关键字  生产企业为申报序号，外贸企业为关联号
    private String qyhgdm; // 企业海关代码

    private Integer RN1; // 以18位报关单分组，然后以出口明细申报序号、进货明细申报序号排序
    private Integer RN2; // 以21位报关单分组，然后以出口明细申报序号排序

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public String getDlzmh() {
        return dlzmh;
    }

    public void setDlzmh(String dlzmh) {
        this.dlzmh = dlzmh;
    }

    public String getSbxh() {
        return sbxh;
    }

    public void setSbxh(String sbxh) {
        this.sbxh = sbxh;
    }

    public String getCkfpNo() {
        return ckfpNo;
    }

    public void setCkfpNo(String ckfpNo) {
        this.ckfpNo = ckfpNo;
    }

    public String getJhfpNo() {
        return jhfpNo;
    }

    public void setJhfpNo(String jhfpNo) {
        this.jhfpNo = jhfpNo;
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

    public String getSbywzl() {
        return sbywzl;
    }

    public void setSbywzl(String sbywzl) {
        this.sbywzl = sbywzl;
    }

    public String getSbywzlName() {
        return sbywzlName;
    }

    public void setSbywzlName(String sbywzlName) {
        this.sbywzlName = sbywzlName;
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

    public Date getSlrq() {
        return slrq;
    }

    public void setSlrq(Date slrq) {
        this.slrq = slrq;
    }

    public String getYwgjz() {
        return ywgjz;
    }

    public void setYwgjz(String ywgjz) {
        this.ywgjz = ywgjz;
    }

    public Integer getRN1() {
        return RN1;
    }

    public void setRN1(Integer RN1) {
        this.RN1 = RN1;
    }

    public Integer getRN2() {
        return RN2;
    }

    public void setRN2(Integer RN2) {
        this.RN2 = RN2;
    }

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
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

    public String getSz() {
        return sz;
    }

    public void setSz(String sz) {
        this.sz = sz;
    }
}
