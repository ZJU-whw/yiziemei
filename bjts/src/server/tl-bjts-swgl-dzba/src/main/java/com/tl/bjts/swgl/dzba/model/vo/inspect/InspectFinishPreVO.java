package com.tl.bjts.swgl.dzba.model.vo.inspect;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.dzba.model.vo.interchange.WlxxVO;
import com.tl.bjts.swgl.general.annotation.Dict;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 核查结束前置返回对象
 * @作者: likun
 * @时间: 2021/3/30 17:40
 */
public class InspectFinishPreVO {
    private String nsrsbh;
    private String nsrmc;
    @Dict("js_mode")
    private String tsjsfs;
    private String gllb;
    private String sbnypc; //申报年月批次
    private BigDecimal tmse; //退免税额
    private String entryId; //报关单/代理证明号
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date eDate; //出口日期
    private String supvModeCodeName; //贸易方式
    private String contrNo;//合同号
    private String manualNo;//备案号
    private String cusTrafModeName;//运输方式
    private String trafName;//运输工具
    private String billNo;//提运单号
    private String cusTradeNationCodeName;//贸易国

    private String resultState; //审核意见(1.0版本使用)
    private String releaser;

    private String range; // 单证类型范围

    // 以下单证备案2.0使用
    @Dict("js_mode")
    private String sbywzl; // 申报业务种类
    private String examineNote; // 审核意见（2.0版本使用）

    private String djxh;

    private String sbdwdm; // 委托报关单位代码
    private String sbdwmc; // 委托报关单位名称
    private String transMode; // 成交方式代码
    private String transModeName; // 成交方式名称

    private WlxxVO wlxxVO;//物流信息

    public WlxxVO getWlxxVO() {
        return this.wlxxVO;

    }

    public void setWlxxVO(WlxxVO wlxxVO) {
        this.wlxxVO = wlxxVO;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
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

    public String getTsjsfs() {
        return tsjsfs;
    }

    public void setTsjsfs(String tsjsfs) {
        this.tsjsfs = tsjsfs;
    }

    public String getGllb() {
        return gllb;
    }

    public void setGllb(String gllb) {
        this.gllb = gllb;
    }

    public String getSbnypc() {
        return sbnypc;
    }

    public void setSbnypc(String sbnypc) {
        this.sbnypc = sbnypc;
    }

    public BigDecimal getTmse() {
        return tmse;
    }

    public void setTmse(BigDecimal tmse) {
        this.tmse = tmse;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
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

    public String getBillNo() {
        return billNo;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public String getResultState() {
        return resultState;
    }

    public void setResultState(String resultState) {
        this.resultState = resultState;
    }

    public Date geteDate() {
        return eDate;
    }

    public void seteDate(Date eDate) {
        this.eDate = eDate;
    }

    public String getSupvModeCodeName() {
        return supvModeCodeName;
    }

    public void setSupvModeCodeName(String supvModeCodeName) {
        this.supvModeCodeName = supvModeCodeName;
    }

    public String getCusTrafModeName() {
        return cusTrafModeName;
    }

    public void setCusTrafModeName(String cusTrafModeName) {
        this.cusTrafModeName = cusTrafModeName;
    }

    public String getCusTradeNationCodeName() {
        return cusTradeNationCodeName;
    }

    public void setCusTradeNationCodeName(String cusTradeNationCodeName) {
        this.cusTradeNationCodeName = cusTradeNationCodeName;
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
}
