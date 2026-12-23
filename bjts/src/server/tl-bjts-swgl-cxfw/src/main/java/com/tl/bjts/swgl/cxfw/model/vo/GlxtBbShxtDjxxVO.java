package com.tl.bjts.swgl.cxfw.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @description 9810预退税企业查询视图
 * @author: Mamf
 * @date: 2025/7/15 11:46
 */
public class GlxtBbShxtDjxxVO {

    @ExcelSetting(colTitleName = "退税税务机关代码")
    private String swjgdm;        // 税务机关代码

    @ExcelSetting(colTitleName = "税务机关名称")
    private String swjgmc;        // 税务机关名称

    @ExcelSetting(colTitleName = "企业名称")
    private String nsrmc;         // 纳税人名称

    @ExcelSetting(colTitleName = "企业税号")
    private String nsrsbh;        // 纳税人识别号

    private String djxh;          // 登记序号

    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "预退税业务最早申报日期")
    private Date sbrq;            // 申报日期

    @ExcelSetting(colTitleName = "预退税业务申报批次数")
    private Integer sbpcs;

    @ExcelSetting(colTitleName = "申报笔数")
    private Integer cnt;          // 申报笔数

    @ExcelSetting(colTitleName = "申报美元离岸价")
    private BigDecimal mylaj;         // 美元离岸价

    @ExcelSetting(colTitleName = "申报退税额")
    private BigDecimal tse;           // 退税额

    public Integer getSbpcs() {
        return this.sbpcs;

    }

    public void setSbpcs(Integer sbpcs) {
        this.sbpcs = sbpcs;
    }

    public String getSwjgdm() {
        return this.swjgdm;

    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getSwjgmc() {
        return this.swjgmc;

    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public String getNsrmc() {
        return this.nsrmc;

    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getNsrsbh() {
        return this.nsrsbh;

    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getDjxh() {
        return this.djxh;

    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public Date getSbrq() {
        return this.sbrq;

    }

    public void setSbrq(Date sbrq) {
        this.sbrq = sbrq;
    }

    public Integer getCnt() {
        return this.cnt;

    }

    public void setCnt(Integer cnt) {
        this.cnt = cnt;
    }

    public BigDecimal getMylaj() {
        return this.mylaj;

    }

    public void setMylaj(BigDecimal mylaj) {
        this.mylaj = mylaj;
    }

    public BigDecimal getTse() {
        return this.tse;

    }

    public void setTse(BigDecimal tse) {
        this.tse = tse;
    }
}
