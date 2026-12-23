package com.tl.bjts.swgl.dzba.model.vo.interchange;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @描述: 备案任务列表（用于交互）
 * @作者: likun
 * @时间: 2021/3/17 16:41
 */
public class RecordListChangeVO {
    private List<RecordChangeVO> tasks;

    public List<RecordChangeVO> getTasks() {
        return tasks;
    }

    public void setTasks(List<RecordChangeVO> tasks) {
        this.tasks = tasks;
    }

    /**
     * 备案任务（用于交互）
     */
    public class RecordChangeVO{
        private Long taskid;
        private String baxh;
        private String nsrsbh;
        private String sbywzl;
        private String sbnypc;
        private BigDecimal jeTotal;
        private BigDecimal seTotal;
        private Date ddrq;
        private Date sbrq;
        private Date slrq;
        private Date baqx;
        private Date sbqx;
        private List<CatalogFirstChangeVO> business;
        private List<CatalogRangeChangeVO> range;

        public Long getTaskid() {
            return taskid;
        }

        public void setTaskid(Long taskid) {
            this.taskid = taskid;
        }

        public String getBaxh() {
            return baxh;
        }

        public void setBaxh(String baxh) {
            this.baxh = baxh;
        }

        public String getNsrsbh() {
            return nsrsbh;
        }

        public void setNsrsbh(String nsrsbh) {
            this.nsrsbh = nsrsbh;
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

        public BigDecimal getJeTotal() {
            return jeTotal;
        }

        public void setJeTotal(BigDecimal jeTotal) {
            this.jeTotal = jeTotal;
        }

        public BigDecimal getSeTotal() {
            return seTotal;
        }

        public void setSeTotal(BigDecimal seTotal) {
            this.seTotal = seTotal;
        }

        public Date getDdrq() {
            return ddrq;
        }

        public void setDdrq(Date ddrq) {
            this.ddrq = ddrq;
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

        public Date getBaqx() {
            return baqx;
        }

        public void setBaqx(Date baqx) {
            this.baqx = baqx;
        }

        public List<CatalogFirstChangeVO> getBusiness() {
            return business;
        }

        public void setBusiness(List<CatalogFirstChangeVO> business) {
            this.business = business;
        }

        public List<CatalogRangeChangeVO> getRange() {
            return range;
        }

        public void setRange(List<CatalogRangeChangeVO> range) {
            this.range = range;
        }

        public Date getSbqx() {
            return sbqx;
        }

        public void setSbqx(Date sbqx) {
            this.sbqx = sbqx;
        }
    }

    /**
     * 备案业务
     */
    public class CatalogFirstChangeVO{
        private Long id;
        private String entryId; //18位的报关单号
        private String dlzmh; //18位的代理证明号
        private String sbxh; //申报序号
        private String ckfpNo; //出口发票号
        private String jhfpNo; //进货发票
        private BigDecimal je; //金额
        private BigDecimal se; //税额
        private String sfqqbz; //是否齐全标志(冗余)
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
        private String sbdwdm; // 委托报关单位代码
        private String sbdwmc; // 委托报关单位名称
        private String transMode; // 成交方式代码
        private String transModeName; // 成交方式名称
        private Date bgdsbrq; // 报关单申报日期

        public String getDlzmh() {
            return dlzmh;
        }

        public void setDlzmh(String dlzmh) {
            this.dlzmh = dlzmh;
        }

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

        public String getSfqqbz() {
            return sfqqbz;
        }

        public void setSfqqbz(String sfqqbz) {
            this.sfqqbz = sfqqbz;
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

        public String getSbxh() {
            return sbxh;
        }

        public void setSbxh(String sbxh) {
            this.sbxh = sbxh;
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

    /**
     * 单证索引范围
     */
    public class CatalogRangeChangeVO{
        private String dzdl;
        private String edocType;
        private String edocFlag;

        public String getDzdl() {
            return dzdl;
        }

        public void setDzdl(String dzdl) {
            this.dzdl = dzdl;
        }

        public String getEdocType() {
            return edocType;
        }

        public void setEdocType(String edocType) {
            this.edocType = edocType;
        }

        public String getEdocFlag() {
            return edocFlag;
        }

        public void setEdocFlag(String edocFlag) {
            this.edocFlag = edocFlag;
        }
    }
}
