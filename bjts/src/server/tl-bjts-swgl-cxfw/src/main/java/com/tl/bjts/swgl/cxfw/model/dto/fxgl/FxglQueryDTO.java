package com.tl.bjts.swgl.cxfw.model.dto.fxgl;

import com.tl.common.ext.model.BaseListDTO;

import java.math.BigDecimal;

/**
 * @description 风险管理查询对象
 * @author: Mamf
 * @date: 2024/7/11 15:26
 */
public class FxglQueryDTO extends BaseListDTO{

    private BigDecimal id;

    private String qxdm;

    private String swjgdm;

    private String fxly;

    private String shxyno;

    private String nsrmc;

    private String startDate;

    private String endDate;

    private String qybs;

    private String spdm;

    private String startTbrq;

    private String endTbrq;

    private String selectType;

    private BigDecimal fxydseQ;

    private BigDecimal fxydseZ;

    private String ssny;

    private String nsrsbh;

    private String hcyysm;

    public String getHcyysm() {
        return this.hcyysm;

    }

    public void setHcyysm(String hcyysm) {
        this.hcyysm = hcyysm;
    }

    public String getNsrsbh() {
        return this.nsrsbh;

    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getSsny() {
        return this.ssny;

    }

    public void setSsny(String ssny) {
        this.ssny = ssny;
    }

    public String getStartTbrq() {
        return this.startTbrq;

    }

    public void setStartTbrq(String startTbrq) {
        this.startTbrq = startTbrq;
    }

    public String getEndTbrq() {
        return this.endTbrq;

    }

    public void setEndTbrq(String endTbrq) {
        this.endTbrq = endTbrq;
    }

    public String getSelectType() {
        return this.selectType;

    }

    public void setSelectType(String selectType) {
        this.selectType = selectType;
    }


    public String getSpdm() {
        return this.spdm;

    }

    public void setSpdm(String spdm) {
        this.spdm = spdm;
    }

    public String getQybs() {
        return this.qybs;

    }

    public void setQybs(String qybs) {
        this.qybs = qybs;
    }

    public BigDecimal getId() {
        return this.id;

    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getQxdm() {
        return this.qxdm;

    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    public String getSwjgdm() {
        return this.swjgdm;

    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getFxly() {
        return this.fxly;

    }

    public void setFxly(String fxly) {
        this.fxly = fxly;
    }

    public String getShxyno() {
        return this.shxyno;

    }

    public void setShxyno(String shxyno) {
        this.shxyno = shxyno;
    }

    public String getNsrmc() {
        return this.nsrmc;

    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getStartDate() {
        return this.startDate;

    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return this.endDate;

    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public BigDecimal getFxydseQ() {
        return this.fxydseQ;

    }

    public void setFxydseQ(BigDecimal fxydseQ) {
        this.fxydseQ = fxydseQ;
    }

    public BigDecimal getFxydseZ() {
        return this.fxydseZ;

    }

    public void setFxydseZ(BigDecimal fxydseZ) {
        this.fxydseZ = fxydseZ;
    }
}
