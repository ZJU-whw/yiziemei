package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @description 能耗与销售变动的弹性系数分析VO
 * @author: Mamf
 * @date: 2025/12/15 17:53
 */
public class AtfxEnergySalesElasticVO {
    /**
     * 统计年份
     */
    @ExcelSetting(colTitleName = "年度")
    private String tjyear;

    /**
     * 本年剔除水电气后销售总额
     */
    @ExcelSetting(colTitleName = "本年销售额")
    private BigDecimal xhAll;

    /**
     * 上年剔除水电气后销售总额
     */
    @ExcelSetting(colTitleName = "上年销售额")
    private BigDecimal xsSn;

    /**
     * 销售变动率(%)
     */
    @ExcelSetting(colTitleName = "销售变动率(%)")
    private Double xsBdl;

    /**
     * 本年能耗净金额（进货-销售）
     */
    @ExcelSetting(colTitleName = "本年能耗额")
    private BigDecimal nhAll;


    /**
     * 上年能耗净金额
     */
    @ExcelSetting(colTitleName = "上年能耗额")
    private BigDecimal nhSn;

    /**
     * 能耗变动率(%)
     */
    @ExcelSetting(colTitleName = "能耗变动率(%)")
    private Double nhBdl;


    public String getTjyear() {
        return this.tjyear;

    }

    public void setTjyear(String tjyear) {
        this.tjyear = tjyear;
    }

    public BigDecimal getXhAll() {
        return this.xhAll;

    }

    public void setXhAll(BigDecimal xhAll) {
        this.xhAll = xhAll;
    }

    public BigDecimal getXsSn() {
        return this.xsSn;

    }

    public void setXsSn(BigDecimal xsSn) {
        this.xsSn = xsSn;
    }

    public BigDecimal getNhAll() {
        return this.nhAll;

    }

    public void setNhAll(BigDecimal nhAll) {
        this.nhAll = nhAll;
    }

    public BigDecimal getNhSn() {
        return this.nhSn;

    }

    public void setNhSn(BigDecimal nhSn) {
        this.nhSn = nhSn;
    }

    public Double getNhBdl() {
        return this.nhBdl;

    }

    public void setNhBdl(Double nhBdl) {
        this.nhBdl = nhBdl;
    }

    public Double getXsBdl() {
        return this.xsBdl;

    }

    public void setXsBdl(Double xsBdl) {
        this.xsBdl = xsBdl;
    }
}
