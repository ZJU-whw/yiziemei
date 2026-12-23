package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @description 报关费用变动情况分析
 * @author: Mamf
 * @date: 2025/12/15 17:59
 */
public class AtfxCustomsFeeChangeVO {

    /**
     * 统计年份
     */
    @ExcelSetting(colTitleName = "年度")
    private String tjyear;

    /**
     * 本年报关单份数
     */
    @ExcelSetting(colTitleName = "本年报关单份数")
    private Integer bgdfs;

    /**
     * 上年报关单份数
     */
    @ExcelSetting(colTitleName = "上年报关单份数")
    private Integer bgdfsSn;

    /**
     * 报关单份数变动率(%)
     */
    @ExcelSetting(colTitleName = "报关单份数变动率(%)")
    private Double fsBdl;

    /**
     * 本年报关费用金额
     */
    @ExcelSetting(colTitleName = "本年报关单费用")
    private BigDecimal bgfy;


    /**
     * 上年报关费用金额
     */
    @ExcelSetting(colTitleName = "上年报关单费用")
    private BigDecimal bgfySn;


    /**
     * 报关费用变动率(%)
     */
    @ExcelSetting(colTitleName = "报关费用变动率(%)")
    private Double fyBdl;

    @ExcelSetting(colTitleName = "变动率差异")
    private Double bdcy;

    public Double getBdcy() {
        return this.bdcy;

    }

    public void setBdcy(Double bdcy) {
        this.bdcy = bdcy;
    }

    public String getTjyear() {
        return this.tjyear;

    }

    public void setTjyear(String tjyear) {
        this.tjyear = tjyear;
    }

    public Integer getBgdfs() {
        return this.bgdfs;

    }

    public void setBgdfs(Integer bgdfs) {
        this.bgdfs = bgdfs;
    }


    public Integer getBgdfsSn() {
        return this.bgdfsSn;

    }

    public void setBgdfsSn(Integer bgdfsSn) {
        this.bgdfsSn = bgdfsSn;
    }

    public BigDecimal getBgfy() {
        return this.bgfy;

    }

    public void setBgfy(BigDecimal bgfy) {
        this.bgfy = bgfy;
    }

    public BigDecimal getBgfySn() {
        return this.bgfySn;

    }

    public void setBgfySn(BigDecimal bgfySn) {
        this.bgfySn = bgfySn;
    }

    public Double getFsBdl() {
        return this.fsBdl;

    }

    public void setFsBdl(Double fsBdl) {
        this.fsBdl = fsBdl;
    }

    public Double getFyBdl() {
        return this.fyBdl;

    }

    public void setFyBdl(Double fyBdl) {
        this.fyBdl = fyBdl;
    }
}
