package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/6/7 11:03
 * @description：
 */
public class CollectACkqkInfo {

    /**
     * 出口额
     */
    @ExcelSetting(colTitleName = "出口额")
    private BigDecimal cke;
    /**
     * 上年出口额
     */
    @ExcelSetting(colTitleName = "上年出口额")
    private BigDecimal sncke;
    /**
     * 退免税额
     */
    @ExcelSetting(colTitleName = "退免税额")
    private BigDecimal tmse;
    /**
     * 上年退免税额
     */
    @ExcelSetting(colTitleName = "上年退免税额")
    private BigDecimal sntmse;

    public BigDecimal getCke() {
        return cke;
    }

    public void setCke(BigDecimal cke) {
        this.cke = cke;
    }

    public BigDecimal getSncke() {
        return sncke;
    }

    public void setSncke(BigDecimal sncke) {
        this.sncke = sncke;
    }

    public BigDecimal getTmse() {
        return tmse;
    }

    public void setTmse(BigDecimal tmse) {
        this.tmse = tmse;
    }

    public BigDecimal getSntmse() {
        return sntmse;
    }

    public void setSntmse(BigDecimal sntmse) {
        this.sntmse = sntmse;
    }
}
