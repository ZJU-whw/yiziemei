package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @description 重量单价与全省平均单价差异查询VO
 * @author: Mamf
 * @date: 2025/12/15 14:25
 */
public class AtfxWeightPriceDiffVO {

    /**
     * 出口商品代码
     */
    @ExcelSetting(colTitleName = "商品代码")
    private String ckspDm;

    /**
     * 规范申报商品名称
     */
    @ExcelSetting(colTitleName = "规范化海关商品名称")
    private String gfhhgspmc;

    /**
     * 出口数量（kg）
     */
    @ExcelSetting(colTitleName = "出口数量（kg）")
    private Double bqyJzqks;

    /**
     * 美元离岸价
     */
    @ExcelSetting(colTitleName = "美元离岸价")
    private BigDecimal bqyMylaj;



    /**
     * 重量单价平均值
     */
    @ExcelSetting(colTitleName = "平均单价（美元/kg）")
    private Double bqyPj;

    /**
     * 全省美元离岸价
     */
    private Double qsMylaj;

    /**
     * 全省出口数量（kg）
     */
    private Double qsJzqks;

    /**
     * 全省重量单价平均值
     */
    @ExcelSetting(colTitleName = "全省平均单价（美元/kg）")
    private Double qsZldj;

    public String getCkspDm() {
        return this.ckspDm;

    }

    public void setCkspDm(String ckspDm) {
        this.ckspDm = ckspDm;
    }

    public String getGfhhgspmc() {
        return this.gfhhgspmc;

    }

    public void setGfhhgspmc(String gfhhgspmc) {
        this.gfhhgspmc = gfhhgspmc;
    }

    public BigDecimal getBqyMylaj() {
        return this.bqyMylaj;

    }

    public void setBqyMylaj(BigDecimal bqyMylaj) {
        this.bqyMylaj = bqyMylaj;
    }

    public Double getBqyJzqks() {
        return this.bqyJzqks;

    }

    public void setBqyJzqks(Double bqyJzqks) {
        this.bqyJzqks = bqyJzqks;
    }

    public Double getBqyPj() {
        return this.bqyPj;

    }

    public void setBqyPj(Double bqyPj) {
        this.bqyPj = bqyPj;
    }

    public Double getQsMylaj() {
        return this.qsMylaj;

    }

    public void setQsMylaj(Double qsMylaj) {
        this.qsMylaj = qsMylaj;
    }

    public Double getQsJzqks() {
        return this.qsJzqks;

    }

    public void setQsJzqks(Double qsJzqks) {
        this.qsJzqks = qsJzqks;
    }

    public Double getQsZldj() {
        return this.qsZldj;

    }

    public void setQsZldj(Double qsZldj) {
        this.qsZldj = qsZldj;
    }
}
