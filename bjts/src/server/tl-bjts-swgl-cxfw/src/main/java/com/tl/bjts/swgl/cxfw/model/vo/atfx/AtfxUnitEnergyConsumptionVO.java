package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @description 单位能耗变动情况分析VO
 * @author: Mamf
 * @date: 2025/12/15 17:35
 */
public class AtfxUnitEnergyConsumptionVO {
    /**
     * 统计年份
     */
    @ExcelSetting(colTitleName = "年度")
    private String tjyear;

    /**
     * 剔除水电气后销售总额
     */
    @ExcelSetting(colTitleName = "总销售额（元）")
    private BigDecimal allXs;

    /**
     * 电净进货金额（进货-销售）
     */
    @ExcelSetting(colTitleName = "总耗电量（元）")
    private Double dianJh;

    @ExcelSetting(colTitleName = "单位产值耗电量")
    private Double perDianJh;

    /**
     * 气净进货金额（进货-销售）
     */
    @ExcelSetting(colTitleName = "总耗电量（元）")
    private Double qiJh;

    @ExcelSetting(colTitleName = "单位产值耗气量")
    private Double perQiJh;

    /**
     * 水净进货金额（进货-销售）
     */
    @ExcelSetting(colTitleName = "总耗水量（元）")
    private Double shuiJh;

    @ExcelSetting(colTitleName = "单位产值耗水量")
    private Double perShuiJh;

    public Double getPerDianJh() {
        return this.perDianJh;

    }

    public void setPerDianJh(Double perDianJh) {
        this.perDianJh = perDianJh;
    }

    public Double getPerQiJh() {
        return this.perQiJh;

    }

    public void setPerQiJh(Double perQiJh) {
        this.perQiJh = perQiJh;
    }

    public Double getPerShuiJh() {
        return this.perShuiJh;

    }

    public void setPerShuiJh(Double perShuiJh) {
        this.perShuiJh = perShuiJh;
    }

    public String getTjyear() {
        return this.tjyear;

    }

    public void setTjyear(String tjyear) {
        this.tjyear = tjyear;
    }

    public BigDecimal getAllXs() {
        return this.allXs;

    }

    public void setAllXs(BigDecimal allXs) {
        this.allXs = allXs;
    }

    public Double getDianJh() {
        return this.dianJh;

    }

    public void setDianJh(Double dianJh) {
        this.dianJh = dianJh;
    }

    public Double getQiJh() {
        return this.qiJh;

    }

    public void setQiJh(Double qiJh) {
        this.qiJh = qiJh;
    }

    public Double getShuiJh() {
        return this.shuiJh;

    }

    public void setShuiJh(Double shuiJh) {
        this.shuiJh = shuiJh;
    }
}
