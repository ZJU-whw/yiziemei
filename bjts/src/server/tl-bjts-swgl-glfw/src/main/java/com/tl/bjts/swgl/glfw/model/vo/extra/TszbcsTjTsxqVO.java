package com.tl.bjts.swgl.glfw.model.vo.extra;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.tl.common.ext.annotation.BigDecimalFormat;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * 描述:退税指标测算-统计-退税需求情况
 * 作者 likun
 * 时间 2020-06-04 15:57
 */
public class TszbcsTjTsxqVO {
    @ExcelSetting(colTitleName = "月份",isFirst=true)
    private String tjyf;

    @ExcelSetting(colTitleName = "出口额(万美元)")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal ckxse;

    @ExcelSetting(colTitleName = "免抵额(万元)")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal mde;

    @ExcelSetting(colTitleName = "退税额(万元)")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal tse;

    @ExcelSetting(colTitleName = "出口额环比(%)")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal ckhblv;

    @ExcelSetting(colTitleName = "退税额环比(%)")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal tshblv;

    @ExcelSetting(colTitleName = "可申报出口额(万美元)")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal jdtj_ksbcke;

    @ExcelSetting(colTitleName = "申报出口额(万美元)")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal jdtj_sbcke;

    @ExcelSetting(colTitleName = "申报免抵额(万元)")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal jdtj_mde;

    @ExcelSetting(colTitleName = "申报退税额(万元)",isLast = true)
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal jdtj_tse;

    public String getTjyf() {
        return tjyf;
    }

    public void setTjyf(String tjyf) {
        this.tjyf = tjyf;
    }

    public BigDecimal getCkxse() {
        return ckxse;
    }

    public void setCkxse(BigDecimal ckxse) {
        this.ckxse = ckxse;
    }

    public BigDecimal getMde() {
        return mde;
    }

    public void setMde(BigDecimal mde) {
        this.mde = mde;
    }

    public BigDecimal getTse() {
        return tse;
    }

    public void setTse(BigDecimal tse) {
        this.tse = tse;
    }

    public BigDecimal getCkhblv() {
        return ckhblv;
    }

    public void setCkhblv(BigDecimal ckhblv) {
        this.ckhblv = ckhblv;
    }

    public BigDecimal getTshblv() {
        return tshblv;
    }

    public void setTshblv(BigDecimal tshblv) {
        this.tshblv = tshblv;
    }

    public BigDecimal getJdtj_ksbcke() {
        return jdtj_ksbcke;
    }

    public void setJdtj_ksbcke(BigDecimal jdtj_ksbcke) {
        this.jdtj_ksbcke = jdtj_ksbcke;
    }

    public BigDecimal getJdtj_sbcke() {
        return jdtj_sbcke;
    }

    public void setJdtj_sbcke(BigDecimal jdtj_sbcke) {
        this.jdtj_sbcke = jdtj_sbcke;
    }

    public BigDecimal getJdtj_mde() {
        return jdtj_mde;
    }

    public void setJdtj_mde(BigDecimal jdtj_mde) {
        this.jdtj_mde = jdtj_mde;
    }

    public BigDecimal getJdtj_tse() {
        return jdtj_tse;
    }

    public void setJdtj_tse(BigDecimal jdtj_tse) {
        this.jdtj_tse = jdtj_tse;
    }
}
