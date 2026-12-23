package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @description 运输费用变动弹性系数分析VO
 * @author: Mamf
 * @date: 2025/12/15 18:17
 */
public class AtfxTransportFeeElasticVO {

    /**
     * 统计年份
     */
    @ExcelSetting(colTitleName = "年度")
    private String tjyear;

    /**
     * 本年美元离岸价
     */
    @ExcelSetting(colTitleName = "本年报关单美元离岸价")
    private BigDecimal mylaj;

    /**
     * 上年美元离岸价
     */
    @ExcelSetting(colTitleName = "上年报关单美元离岸价")
    private BigDecimal mylajSn;

    /**
     * 美元离岸价变动率(%)
     */
    @ExcelSetting(colTitleName = "美元离岸价变动率(%)")
    private Double mylajBdl;

    /**
     * 本年运输费用金额
     */
    @ExcelSetting(colTitleName = "本年运输费用")
    private Double ysfy;

    /**
     * 上年运输费用金额
     */
    @ExcelSetting(colTitleName = "上年运输费用")
    private Double ysfySn;

    /**
     * 运输费用变动率(%)
     */
    @ExcelSetting(colTitleName = "运输费用变动率(%)")
    private Double fyBdl;

    public String getTjyear() {
        return this.tjyear;

    }

    public void setTjyear(String tjyear) {
        this.tjyear = tjyear;
    }


    public Double getYsfy() {
        return this.ysfy;

    }

    public void setYsfy(Double ysfy) {
        this.ysfy = ysfy;
    }

    public BigDecimal getMylaj() {
        return this.mylaj;

    }

    public void setMylaj(BigDecimal mylaj) {
        this.mylaj = mylaj;
    }

    public BigDecimal getMylajSn() {
        return this.mylajSn;

    }

    public void setMylajSn(BigDecimal mylajSn) {
        this.mylajSn = mylajSn;
    }

    public Double getYsfySn() {
        return this.ysfySn;

    }

    public void setYsfySn(Double ysfySn) {
        this.ysfySn = ysfySn;
    }

    public Double getMylajBdl() {
        return this.mylajBdl;

    }

    public void setMylajBdl(Double mylajBdl) {
        this.mylajBdl = mylajBdl;
    }

    public Double getFyBdl() {
        return this.fyBdl;

    }

    public void setFyBdl(Double fyBdl) {
        this.fyBdl = fyBdl;
    }
}
