package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/6/7 14:11
 * @description：风险管理-风险应对成效-下属税局
 */
public class CollectChDFxydSwInfo {

    /**
     * 单位
     */
    @ExcelSetting(colTitleName = "单位",isFirst = true)
    private String unit;
    /**
     * 税务机关代码
     */
    @ExcelSetting(colTitleName = "税务机关代码")
    private String swjgDm;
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

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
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
