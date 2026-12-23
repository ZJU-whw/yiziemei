package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @description 投入产出情况-外销-商品明细分析VO
 * @author: mamf
 * @date: 2026/10/19
 */
public class AtfxTrczWxDetailVO {

    @ExcelSetting(colTitleName = "商品编码前4位")
    private String spdm4;

    @ExcelSetting(colTitleName = "规范化海关商品名称")
    private String gfhhgspmc;

    @ExcelSetting(colTitleName = "总出口美元")
    private BigDecimal mylaj;

    @ExcelSetting(colTitleName = "总出口人民币")
    private BigDecimal rmbLaj;

    @ExcelSetting(colTitleName = "以重量计千克数")
    private BigDecimal zlKgsh;

    @ExcelSetting(colTitleName = "以重量计出口人民币")
    private BigDecimal zlRmb;

    @ExcelSetting(colTitleName = "计算重量单价")
    private BigDecimal zlDj;

    public String getSpdm4() {
        return spdm4;
    }

    public void setSpdm4(String spdm4) {
        this.spdm4 = spdm4;
    }

    public String getGfhhgspmc() {
        return gfhhgspmc;
    }

    public void setGfhhgspmc(String gfhhgspmc) {
        this.gfhhgspmc = gfhhgspmc;
    }

    public BigDecimal getMylaj() {
        return mylaj;
    }

    public void setMylaj(BigDecimal mylaj) {
        this.mylaj = mylaj;
    }

    public BigDecimal getRmbLaj() {
        return rmbLaj;
    }

    public void setRmbLaj(BigDecimal rmbLaj) {
        this.rmbLaj = rmbLaj;
    }

    public BigDecimal getZlKgsh() {
        return zlKgsh;
    }

    public void setZlKgsh(BigDecimal zlKgsh) {
        this.zlKgsh = zlKgsh;
    }

    public BigDecimal getZlRmb() {
        return zlRmb;
    }

    public void setZlRmb(BigDecimal zlRmb) {
        this.zlRmb = zlRmb;
    }

    public BigDecimal getZlDj() {
        return zlDj;
    }

    public void setZlDj(BigDecimal zlDj) {
        this.zlDj = zlDj;
    }
}
