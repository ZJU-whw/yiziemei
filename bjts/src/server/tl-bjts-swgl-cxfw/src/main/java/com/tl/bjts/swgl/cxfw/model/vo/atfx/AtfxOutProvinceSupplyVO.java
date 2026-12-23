package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @description 省外企业供货比例偏高查询VO
 * @author: Mamf
 * @date: 2025/12/15 16:11
 */
public class AtfxOutProvinceSupplyVO {

    /**
     * 全部供货金额
     */
    @ExcelSetting(colTitleName = "全部供货金额")
    private BigDecimal jsjeAll;

    /**
     * 省内供货金额
     */
    @ExcelSetting(colTitleName = "省内供货金额")
    private BigDecimal jsjeSn;

    /**
     * 省外供货金额
     */
    @ExcelSetting(colTitleName = "省外供货金额")
    private BigDecimal jsjeSw;

    /**
     * 省外供货占比(%)
     */
    @ExcelSetting(colTitleName = "省外供货占比（%）")
    private Double swZb;

    /**
     * 供应商识别号
     */
    @ExcelSetting(colTitleName = "省外供应商纳税人识别号")
    private String gyssbh;

    /**
     * 供应商名称
     */
    @ExcelSetting(colTitleName = "省外供应商纳税人名称")
    private String gysmc;

    /**
     * 供应商行政区划号
     */
    private String gysxzqh;

    /**
     * 行政区划名称
     */
    @ExcelSetting(colTitleName = "省外供应商所在省份")
    private String mc;

    /**
     * 该省外供应商计税金额
     */
    @ExcelSetting(colTitleName = "发票开具总金额")
    private BigDecimal jsje;

    /**
     * 该省外供应商占总金额比例(%)
     */
    @ExcelSetting(colTitleName = "总金额占比")
    private Double zb;



    public Double getSwZb() {
        return this.swZb;

    }

    public void setSwZb(Double swZb) {
        this.swZb = swZb;
    }

    public String getGyssbh() {
        return this.gyssbh;

    }

    public void setGyssbh(String gyssbh) {
        this.gyssbh = gyssbh;
    }

    public String getGysmc() {
        return this.gysmc;

    }

    public void setGysmc(String gysmc) {
        this.gysmc = gysmc;
    }

    public String getGysxzqh() {
        return this.gysxzqh;

    }

    public void setGysxzqh(String gysxzqh) {
        this.gysxzqh = gysxzqh;
    }

    public String getMc() {
        return this.mc;

    }

    public void setMc(String mc) {
        this.mc = mc;
    }

    public BigDecimal getJsjeAll() {
        return this.jsjeAll;

    }

    public void setJsjeAll(BigDecimal jsjeAll) {
        this.jsjeAll = jsjeAll;
    }

    public BigDecimal getJsjeSn() {
        return this.jsjeSn;

    }

    public void setJsjeSn(BigDecimal jsjeSn) {
        this.jsjeSn = jsjeSn;
    }

    public BigDecimal getJsjeSw() {
        return this.jsjeSw;

    }

    public void setJsjeSw(BigDecimal jsjeSw) {
        this.jsjeSw = jsjeSw;
    }

    public BigDecimal getJsje() {
        return this.jsje;

    }

    public void setJsje(BigDecimal jsje) {
        this.jsje = jsje;
    }

    public Double getZb() {
        return this.zb;

    }

    public void setZb(Double zb) {
        this.zb = zb;
    }
}
