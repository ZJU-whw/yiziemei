package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @description 人均销售收入变动情况分析VO
 * @author: Mamf
 * @date: 2025/12/15 17:23
 */
public class AtfxPerCapitaSalesVO {

    /**
     * 年度
     */
    @ExcelSetting(colTitleName = "年度")
    private String byear;

    /**
     * 本年营业收入
     */
    @ExcelSetting(colTitleName = "本年销售额")
    private BigDecimal yysr;

    /**
     * 上年营业收入
     */
    @ExcelSetting(colTitleName = "上年销售额")
    private BigDecimal yysrSn;

    /**
     * 营业收入变动率(%)
     */
    @ExcelSetting(colTitleName = "销售额变动率(%)")
    private Double yysrBdl;

    /**
     * 本年从业人员数
     */
    @ExcelSetting(colTitleName = "本年从业人数")
    private Double cyrs;

    /**
     * 上年从业人员数
     */
    @ExcelSetting(colTitleName = "上年从业人数")
    private Double cyrsSn;

    /**
     * 从业人员数变动率(%)
     */
    @ExcelSetting(colTitleName = "从业人数变动率(%)")
    private Double cyrsBdl;
    /**
     * 本年人均收入
     */
    @ExcelSetting(colTitleName = "本年人均销售收入")
    private BigDecimal rjsr;

    /**
     * 上年人均收入
     */
    @ExcelSetting(colTitleName = "上年人均销售收入")
    private BigDecimal rjsrSn;

    /**
     * 人均收入变动率(%)
     */
    @ExcelSetting(colTitleName = "人均销售收入变动率(%)")
    private Double rjsrBdl;

    public String getByear() {
        return this.byear;

    }

    public void setByear(String byear) {
        this.byear = byear;
    }


    public Double getCyrs() {
        return this.cyrs;

    }

    public void setCyrs(Double cyrs) {
        this.cyrs = cyrs;
    }

    public Double getCyrsSn() {
        return this.cyrsSn;

    }

    public void setCyrsSn(Double cyrsSn) {
        this.cyrsSn = cyrsSn;
    }

    public BigDecimal getYysr() {
        return this.yysr;

    }

    public void setYysr(BigDecimal yysr) {
        this.yysr = yysr;
    }

    public BigDecimal getYysrSn() {
        return this.yysrSn;

    }

    public void setYysrSn(BigDecimal yysrSn) {
        this.yysrSn = yysrSn;
    }

    public BigDecimal getRjsr() {
        return this.rjsr;

    }

    public void setRjsr(BigDecimal rjsr) {
        this.rjsr = rjsr;
    }

    public BigDecimal getRjsrSn() {
        return this.rjsrSn;

    }

    public void setRjsrSn(BigDecimal rjsrSn) {
        this.rjsrSn = rjsrSn;
    }

    public Double getYysrBdl() {
        return this.yysrBdl;

    }

    public void setYysrBdl(Double yysrBdl) {
        this.yysrBdl = yysrBdl;
    }

    public Double getCyrsBdl() {
        return this.cyrsBdl;

    }

    public void setCyrsBdl(Double cyrsBdl) {
        this.cyrsBdl = cyrsBdl;
    }

    public Double getRjsrBdl() {
        return this.rjsrBdl;

    }

    public void setRjsrBdl(Double rjsrBdl) {
        this.rjsrBdl = rjsrBdl;
    }
}
