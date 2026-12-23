package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @author : wgc
 * @description : 跨境电商9810态势感知数据导出
 * @date : 2025/11/20 9:36
 */
public class TsgzSecFKjdsExportVO {

    @ExcelSetting(colTitleName = "单位名称",isFirst = true)
    private String swjgmc;
    /**
     * 税务机关代码
     */
    @ExcelSetting(colTitleName = "企业社会信用代码")
    private String swjgDm;

    @ExcelSetting(colTitleName = "户数")
    private Integer blHs;
    @ExcelSetting(colTitleName = "美元销售额")
    private BigDecimal blMyxse;
    @ExcelSetting(colTitleName = "计税金额")
    private BigDecimal blJsje;
    @ExcelSetting(colTitleName = "退（免）税额")
    private BigDecimal blTmse;

    @ExcelSetting(colTitleName = "户数（预退税）")
    private Integer blHsYt;
    @ExcelSetting(colTitleName = "美元销售额（预退税）")
    private BigDecimal blMyxseYt;
    @ExcelSetting(colTitleName = "计税金额（预退税）")
    private BigDecimal blJsjeYt;
    @ExcelSetting(colTitleName = "退（免）税额（预退税）")
    private BigDecimal blTmseYt;

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public Integer getBlHs() {
        return blHs;
    }

    public void setBlHs(Integer blHs) {
        this.blHs = blHs;
    }

    public BigDecimal getBlMyxse() {
        return blMyxse;
    }

    public void setBlMyxse(BigDecimal blMyxse) {
        this.blMyxse = blMyxse;
    }

    public BigDecimal getBlJsje() {
        return blJsje;
    }

    public void setBlJsje(BigDecimal blJsje) {
        this.blJsje = blJsje;
    }

    public BigDecimal getBlTmse() {
        return blTmse;
    }

    public void setBlTmse(BigDecimal blTmse) {
        this.blTmse = blTmse;
    }

    public Integer getBlHsYt() {
        return blHsYt;
    }

    public void setBlHsYt(Integer blHsYt) {
        this.blHsYt = blHsYt;
    }

    public BigDecimal getBlMyxseYt() {
        return blMyxseYt;
    }

    public void setBlMyxseYt(BigDecimal blMyxseYt) {
        this.blMyxseYt = blMyxseYt;
    }

    public BigDecimal getBlJsjeYt() {
        return blJsjeYt;
    }

    public void setBlJsjeYt(BigDecimal blJsjeYt) {
        this.blJsjeYt = blJsjeYt;
    }

    public BigDecimal getBlTmseYt() {
        return blTmseYt;
    }

    public void setBlTmseYt(BigDecimal blTmseYt) {
        this.blTmseYt = blTmseYt;
    }
}
