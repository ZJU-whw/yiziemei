package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @description 企业出口及申报排名
 * @author: Mamf
 * @date: 2026/7/6 15:02
 */
public class TsgzSecAQyckSbVO {

    private String area;

    /**
     * 退税机关代码
     */
    @ExcelSetting(colTitleName = "退税机关代码")
    private String tsswjgDm1;

    /**
     * 社会信用代码
     */
    @ExcelSetting(colTitleName = "社会信用代码")
    private String nsrsbh;

    /**
     * 企业名称
     */
    @ExcelSetting(colTitleName = "企业名称")
    private String nsrmc;

    /**
     * 出口额
     */
    @ExcelSetting(colTitleName = "出口额（万元）")
    private BigDecimal rmblajAll;

    /**
     * 其中零税率出口额
     */
    @ExcelSetting(colTitleName = "其中零税率出口额（万元）")
    private BigDecimal rmblajTsl;

    /**
     * 已退(免)税申报出口额
     */
    @ExcelSetting(colTitleName = "退(免)税申报额（万元）")
    private BigDecimal rmblajTssb;

    /**
     * 退免税申报率
     */
    @ExcelSetting(colTitleName = "退免税申报率")
    private BigDecimal sblTssb;

    /**
     * 增值税免税申报出口额
     */
    @ExcelSetting(colTitleName = "增值税免税申报出口额（万元）")
    private BigDecimal zzsmsxse;

    /**
     * 增值税申报率
     */
    @ExcelSetting(colTitleName = "增值税申报率")
    private BigDecimal sblZzs;

    @ExcelSetting(colTitleName = "排名")
    private String pm;

    public String getArea() {
        return this.area;

    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getTsswjgDm1() {
        return this.tsswjgDm1;

    }

    public void setTsswjgDm1(String tsswjgDm1) {
        this.tsswjgDm1 = tsswjgDm1;
    }

    public String getNsrsbh() {
        return this.nsrsbh;

    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getNsrmc() {
        return this.nsrmc;

    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public BigDecimal getRmblajAll() {
        return this.rmblajAll;

    }

    public void setRmblajAll(BigDecimal rmblajAll) {
        this.rmblajAll = rmblajAll;
    }

    public BigDecimal getRmblajTsl() {
        return this.rmblajTsl;

    }

    public void setRmblajTsl(BigDecimal rmblajTsl) {
        this.rmblajTsl = rmblajTsl;
    }

    public BigDecimal getRmblajTssb() {
        return this.rmblajTssb;

    }

    public void setRmblajTssb(BigDecimal rmblajTssb) {
        this.rmblajTssb = rmblajTssb;
    }

    public BigDecimal getSblTssb() {
        return this.sblTssb;

    }

    public void setSblTssb(BigDecimal sblTssb) {
        this.sblTssb = sblTssb;
    }

    public BigDecimal getZzsmsxse() {
        return this.zzsmsxse;

    }

    public void setZzsmsxse(BigDecimal zzsmsxse) {
        this.zzsmsxse = zzsmsxse;
    }

    public BigDecimal getSblZzs() {
        return this.sblZzs;

    }

    public void setSblZzs(BigDecimal sblZzs) {
        this.sblZzs = sblZzs;
    }

    public String getPm() {
        return this.pm;

    }

    public void setPm(String pm) {
        this.pm = pm;
    }
}
