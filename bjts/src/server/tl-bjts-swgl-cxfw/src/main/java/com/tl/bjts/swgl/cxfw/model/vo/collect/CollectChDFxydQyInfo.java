package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/6/7 14:11
 * @description：风险管理-风险应对成效-下属企业
 */
public class CollectChDFxydQyInfo {

    /**
     * 单位
     */
    @ExcelSetting(colTitleName = "单位",isFirst = true)
    private String unit;
    /**
     * 登记序号
     */
    @ExcelSetting(colTitleName = "登记序号")
    private String djxh;
    /**
     * 纳税人识别号
     */
    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh;
    /**
     * 不予退税
     */
    @ExcelSetting(colTitleName = "不予退税（万元）")
    private BigDecimal byts;
    /**
     * 追回已退税款
     */
    @ExcelSetting(colTitleName = "追回已退税款（万元）")
    private BigDecimal zhts;


    @ExcelSetting(colTitleName = "补税（万元）")
    private BigDecimal bjse;

    /**
     * 累计退税
     */
    @ExcelSetting(colTitleName = "累计退税（万元）")
    private BigDecimal ljts;

    public BigDecimal getBjse() {
        return this.bjse;

    }

    public void setBjse(BigDecimal bjse) {
        this.bjse = bjse;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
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

    public BigDecimal getByts() {
        return byts;
    }

    public void setByts(BigDecimal byts) {
        this.byts = byts;
    }

    public BigDecimal getZhts() {
        return zhts;
    }

    public void setZhts(BigDecimal zhts) {
        this.zhts = zhts;
    }

    public BigDecimal getLjts() {
        return ljts;
    }

    public void setLjts(BigDecimal ljts) {
        this.ljts = ljts;
    }
}
