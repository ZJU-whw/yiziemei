package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @description 第三方收汇查询VO
 * @author: Mamf
 * @date: 2025/12/15 14:51
 */
public class AtfxThirdPartyRemittanceVO {

    /**
     * 贸易国/地区代码（出口）
     */
    @ExcelSetting(colTitleName = "出口国别")
    private String mygdqszDm;

    /**
     * 出口贸易国名称
     */
    @ExcelSetting(colTitleName = "贸易国")
    private String ckgb;

    /**
     * 美元离岸价
     */
    @ExcelSetting(colTitleName = "美元离岸价")
    private BigDecimal ckMylaj;

    /**
     * 贸易国/地区代码（付汇）
     */
    @ExcelSetting(colTitleName = "付汇国别")
    private String hggjhdqszDm;

    /**
     * 付汇贸易国名称
     */
    @ExcelSetting(colTitleName = "付汇国")
    private String shgb;

    /**
     * 收汇美元金额
     */
    @ExcelSetting(colTitleName = "美元收汇金额")
    private BigDecimal shMyje;

    public String getMygdqszDm() {
        return this.mygdqszDm;

    }

    public void setMygdqszDm(String mygdqszDm) {
        this.mygdqszDm = mygdqszDm;
    }

    public String getCkgb() {
        return this.ckgb;

    }

    public void setCkgb(String ckgb) {
        this.ckgb = ckgb;
    }



    public String getHggjhdqszDm() {
        return this.hggjhdqszDm;

    }

    public void setHggjhdqszDm(String hggjhdqszDm) {
        this.hggjhdqszDm = hggjhdqszDm;
    }

    public String getShgb() {
        return this.shgb;

    }

    public void setShgb(String shgb) {
        this.shgb = shgb;
    }

    public BigDecimal getCkMylaj() {
        return this.ckMylaj;

    }

    public void setCkMylaj(BigDecimal ckMylaj) {
        this.ckMylaj = ckMylaj;
    }

    public BigDecimal getShMyje() {
        return this.shMyje;

    }

    public void setShMyje(BigDecimal shMyje) {
        this.shMyje = shMyje;
    }
}
