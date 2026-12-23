package com.tl.bjts.swgl.dzba.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "EDOC_ENTRY_MAIN")
public class EntryMainProfile implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "ENTRY_ID")
    private String entryId;

    @Column(name = "SBYWZL")
    private String sbywzl;

    @Column(name = "EDOC_SIZE")
    private String edocSize;

    @Column(name = "OWNER_SCC")
    private String ownerScc;

    @Column(name = "OWNER_NAME")
    private String ownerName;

    @Column(name = "E_DATE")
    private Date eDate;

    @Column(name = "CONTR_NO")
    private String contrNo;

    @Column(name = "MANUAL_NO")
    private String manualNo;

    @Column(name = "TRAF_NAME")
    private String trafName;

    @Column(name = "CUS_TRAF_MODE")
    private String cusTrafMode;

    @Column(name = "CUS_TRAF_MODE_NAME")
    private String cusTrafModeName;

    @Column(name = "BILL_NO")
    private String billNo;

    @Column(name = "SUPV_MODE_CODE")
    private String supvModeCode;

    @Column(name = "SUPV_MODE_CODE_NAME")
    private String supvModeCodeName;

    @Column(name = "CUS_TRADE_NATION_CODE")
    private String cusTradeNationCode;

    @Column(name = "CUS_TRADE_NATION_CODE_NAME")
    private String cusTradeNationCodeName;

    @Column(name = "YWLX_CODE")
    private String ywlxCode;

    @Column(name = "YWLX_NAME")
    private String ywlxName;

    @Column(name = "REMARK")
    private String remark;

    @Column(name = "CRTIME")
    private Date crtime;

    @Column(name = "UPTIME")
    private Date uptime;

    @Column(name = "SBDWDM")
    private String sbdwdm;

    @Column(name = "SBDWMC")
    private String sbdwmc;

    @Column(name = "TRANS_MODE")
    private String transMode;

    @Column(name = "TRANS_MODE_NAME")
    private String transModeName;

    @Column(name = "BGDSBRQ")
    private Date bgdsbrq;

    private static final long serialVersionUID = 1L;

    /**
     * @return ID
     */
    public BigDecimal getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(BigDecimal id) {
        this.id = id;
    }

    /**
     * @return NSRSBH
     */
    public String getNsrsbh() {
        return nsrsbh;
    }

    /**
     * @param nsrsbh
     */
    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh == null ? null : nsrsbh.trim();
    }

    /**
     * @return ENTRY_ID
     */
    public String getEntryId() {
        return entryId;
    }

    /**
     * @param entryId
     */
    public void setEntryId(String entryId) {
        this.entryId = entryId == null ? null : entryId.trim();
    }

    /**
     * @return SBYWZL
     */
    public String getSbywzl() {
        return sbywzl;
    }

    /**
     * @param sbywzl
     */
    public void setSbywzl(String sbywzl) {
        this.sbywzl = sbywzl == null ? null : sbywzl.trim();
    }

    /**
     * @return EDOC_SIZE
     */
    public String getEdocSize() {
        return edocSize;
    }

    /**
     * @param edocSize
     */
    public void setEdocSize(String edocSize) {
        this.edocSize = edocSize == null ? null : edocSize.trim();
    }

    /**
     * @return OWNER_SCC
     */
    public String getOwnerScc() {
        return ownerScc;
    }

    /**
     * @param ownerScc
     */
    public void setOwnerScc(String ownerScc) {
        this.ownerScc = ownerScc == null ? null : ownerScc.trim();
    }

    /**
     * @return OWNER_NAME
     */
    public String getOwnerName() {
        return ownerName;
    }

    /**
     * @param ownerName
     */
    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName == null ? null : ownerName.trim();
    }

    /**
     * @return E_DATE
     */
    public Date geteDate() {
        return eDate;
    }

    /**
     * @param eDate
     */
    public void seteDate(Date eDate) {
        this.eDate = eDate;
    }

    /**
     * @return CONTR_NO
     */
    public String getContrNo() {
        return contrNo;
    }

    /**
     * @param contrNo
     */
    public void setContrNo(String contrNo) {
        this.contrNo = contrNo == null ? null : contrNo.trim();
    }

    /**
     * @return MANUAL_NO
     */
    public String getManualNo() {
        return manualNo;
    }

    /**
     * @param manualNo
     */
    public void setManualNo(String manualNo) {
        this.manualNo = manualNo == null ? null : manualNo.trim();
    }

    /**
     * @return TRAF_NAME
     */
    public String getTrafName() {
        return trafName;
    }

    /**
     * @param trafName
     */
    public void setTrafName(String trafName) {
        this.trafName = trafName == null ? null : trafName.trim();
    }

    /**
     * @return CUS_TRAF_MODE
     */
    public String getCusTrafMode() {
        return cusTrafMode;
    }

    /**
     * @param cusTrafMode
     */
    public void setCusTrafMode(String cusTrafMode) {
        this.cusTrafMode = cusTrafMode == null ? null : cusTrafMode.trim();
    }

    /**
     * @return CUS_TRAF_MODE_NAME
     */
    public String getCusTrafModeName() {
        return cusTrafModeName;
    }

    /**
     * @param cusTrafModeName
     */
    public void setCusTrafModeName(String cusTrafModeName) {
        this.cusTrafModeName = cusTrafModeName == null ? null : cusTrafModeName.trim();
    }

    /**
     * @return BILL_NO
     */
    public String getBillNo() {
        return billNo;
    }

    /**
     * @param billNo
     */
    public void setBillNo(String billNo) {
        this.billNo = billNo == null ? null : billNo.trim();
    }

    /**
     * @return SUPV_MODE_CODE
     */
    public String getSupvModeCode() {
        return supvModeCode;
    }

    /**
     * @param supvModeCode
     */
    public void setSupvModeCode(String supvModeCode) {
        this.supvModeCode = supvModeCode == null ? null : supvModeCode.trim();
    }

    /**
     * @return SUPV_MODE_CODE_NAME
     */
    public String getSupvModeCodeName() {
        return supvModeCodeName;
    }

    /**
     * @param supvModeCodeName
     */
    public void setSupvModeCodeName(String supvModeCodeName) {
        this.supvModeCodeName = supvModeCodeName == null ? null : supvModeCodeName.trim();
    }

    /**
     * @return CUS_TRADE_NATION_CODE
     */
    public String getCusTradeNationCode() {
        return cusTradeNationCode;
    }

    /**
     * @param cusTradeNationCode
     */
    public void setCusTradeNationCode(String cusTradeNationCode) {
        this.cusTradeNationCode = cusTradeNationCode == null ? null : cusTradeNationCode.trim();
    }

    /**
     * @return CUS_TRADE_NATION_CODE_NAME
     */
    public String getCusTradeNationCodeName() {
        return cusTradeNationCodeName;
    }

    /**
     * @param cusTradeNationCodeName
     */
    public void setCusTradeNationCodeName(String cusTradeNationCodeName) {
        this.cusTradeNationCodeName = cusTradeNationCodeName == null ? null : cusTradeNationCodeName.trim();
    }

    /**
     * @return YWLX_CODE
     */
    public String getYwlxCode() {
        return ywlxCode;
    }

    /**
     * @param ywlxCode
     */
    public void setYwlxCode(String ywlxCode) {
        this.ywlxCode = ywlxCode == null ? null : ywlxCode.trim();
    }

    /**
     * @return YWLX_NAME
     */
    public String getYwlxName() {
        return ywlxName;
    }

    /**
     * @param ywlxName
     */
    public void setYwlxName(String ywlxName) {
        this.ywlxName = ywlxName == null ? null : ywlxName.trim();
    }

    /**
     * @return REMARK
     */
    public String getRemark() {
        return remark;
    }

    /**
     * @param remark
     */
    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }

    /**
     * @return CRTIME
     */
    public Date getCrtime() {
        return crtime;
    }

    /**
     * @param crtime
     */
    public void setCrtime(Date crtime) {
        this.crtime = crtime;
    }

    /**
     * @return UPTIME
     */
    public Date getUptime() {
        return uptime;
    }

    /**
     * @param uptime
     */
    public void setUptime(Date uptime) {
        this.uptime = uptime;
    }

    /**
     * @return SBDWDM
     */
    public String getSbdwdm() {
        return sbdwdm;
    }

    /**
     * @param sbdwdm
     */
    public void setSbdwdm(String sbdwdm) {
        this.sbdwdm = sbdwdm == null ? null : sbdwdm.trim();
    }

    /**
     * @return SBDWMC
     */
    public String getSbdwmc() {
        return sbdwmc;
    }

    /**
     * @param sbdwmc
     */
    public void setSbdwmc(String sbdwmc) {
        this.sbdwmc = sbdwmc == null ? null : sbdwmc.trim();
    }

    /**
     * @return TRANS_MODE
     */
    public String getTransMode() {
        return transMode;
    }

    /**
     * @param transMode
     */
    public void setTransMode(String transMode) {
        this.transMode = transMode == null ? null : transMode.trim();
    }

    /**
     * @return TRANS_MODE_NAME
     */
    public String getTransModeName() {
        return transModeName;
    }

    /**
     * @param transModeName
     */
    public void setTransModeName(String transModeName) {
        this.transModeName = transModeName == null ? null : transModeName.trim();
    }

    /**
     * @return BGDSBRQ
     */
    public Date getBgdsbrq() {
        return bgdsbrq;
    }

    /**
     * @param bgdsbrq
     */
    public void setBgdsbrq(Date bgdsbrq) {
        this.bgdsbrq = bgdsbrq;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", entryId=").append(entryId);
        sb.append(", sbywzl=").append(sbywzl);
        sb.append(", edocSize=").append(edocSize);
        sb.append(", ownerScc=").append(ownerScc);
        sb.append(", ownerName=").append(ownerName);
        sb.append(", eDate=").append(eDate);
        sb.append(", contrNo=").append(contrNo);
        sb.append(", manualNo=").append(manualNo);
        sb.append(", trafName=").append(trafName);
        sb.append(", cusTrafMode=").append(cusTrafMode);
        sb.append(", cusTrafModeName=").append(cusTrafModeName);
        sb.append(", billNo=").append(billNo);
        sb.append(", supvModeCode=").append(supvModeCode);
        sb.append(", supvModeCodeName=").append(supvModeCodeName);
        sb.append(", cusTradeNationCode=").append(cusTradeNationCode);
        sb.append(", cusTradeNationCodeName=").append(cusTradeNationCodeName);
        sb.append(", ywlxCode=").append(ywlxCode);
        sb.append(", ywlxName=").append(ywlxName);
        sb.append(", remark=").append(remark);
        sb.append(", crtime=").append(crtime);
        sb.append(", uptime=").append(uptime);
        sb.append(", sbdwdm=").append(sbdwdm);
        sb.append(", sbdwmc=").append(sbdwmc);
        sb.append(", transMode=").append(transMode);
        sb.append(", transModeName=").append(transModeName);
        sb.append(", bgdsbrq=").append(bgdsbrq);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}