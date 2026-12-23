package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @description 运输费用变动情况分析VO
 * @author: Mamf
 * @date: 2025/12/15 18:06
 */
public class AtfxTransportFeeChangeVO {

    /**
     * 统计年份
     */
    @ExcelSetting(colTitleName = "年度")
    private String tjyear;

    /**
     * 美元离岸价
     */
    @ExcelSetting(colTitleName = "销售收入")
    private BigDecimal mylaj;

    /**
     * 本年运输费用金额
     */
    @ExcelSetting(colTitleName = "运输费用")
    private BigDecimal bgfy;

    /**
     * 单位毛重运输费用率(%)
     */
    @ExcelSetting(colTitleName = "费用率(%)")
    private Double ysfyl;

    public String getTjyear() {
        return this.tjyear;

    }

    public void setTjyear(String tjyear) {
        this.tjyear = tjyear;
    }

    public BigDecimal getMylaj() {
        return this.mylaj;

    }

    public void setMylaj(BigDecimal mylaj) {
        this.mylaj = mylaj;
    }

    public BigDecimal getBgfy() {
        return this.bgfy;

    }

    public void setBgfy(BigDecimal bgfy) {
        this.bgfy = bgfy;
    }

    public Double getYsfyl() {
        return this.ysfyl;

    }

    public void setYsfyl(Double ysfyl) {
        this.ysfyl = ysfyl;
    }
}
