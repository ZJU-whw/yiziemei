package com.tl.bjts.swgl.cxfw.model.vo;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.tl.common.ext.annotation.BigDecimalFormat;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @描述: 出口退税办理情况查询(退税计划情况查询)
 * @作者: likun
 * @时间: 2020/11/10 10:10
 */
public class BlqkcxVO {
    private String swjgdm;
    @ExcelSetting(colTitleName = "税务机关", isFirst = true, nextColName = "ny")
    private String swjgmc;
    @ExcelSetting(colTitleName = "年月", nextColName = "byxdjhe")
    private String ny;
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    @ExcelSetting(colTitleName = "本月下达计划额",  nextColName = "syjzjhe")
    private BigDecimal byxdjhe;
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    @ExcelSetting(colTitleName = "上月结转计划额",  nextColName = "byzhcktse")
    private BigDecimal syjzjhe;
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    @ExcelSetting(colTitleName = "本月追回出口退税款",  nextColName = "byjhze")
    private BigDecimal byzhcktse;
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    @ExcelSetting(colTitleName = "本月计划总额",  nextColName = "byybltse")
    private BigDecimal byjhze;
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    @ExcelSetting(colTitleName = "本月已办理退税额",  nextColName = "byjhye")
    private BigDecimal byybltse;
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    @ExcelSetting(colTitleName = "退税计划余额",  nextColName = "byjhwcl")
    private BigDecimal byjhye;
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    @ExcelSetting(colTitleName = "计划完成率",  nextColName = "bnljbltse")
    private BigDecimal byjhwcl;
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    @ExcelSetting(colTitleName = "本年累计办理退税",  nextColName = "bnljyzhse")
    private BigDecimal bnljbltse;
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    @ExcelSetting(colTitleName = "本年累计已退税款追回税额")
    private BigDecimal bnljyzhse;
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    @ExcelSetting(colTitleName = "本年累计下达计划")
    private BigDecimal bnljxdjhe;
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    @ExcelSetting(colTitleName = "本年累计计划完成率", isLast = true)
    private BigDecimal bnljjhwcl;

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public String getNy() {
        return ny;
    }

    public void setNy(String ny) {
        this.ny = ny;
    }

    public BigDecimal getByxdjhe() {
        return byxdjhe;
    }

    public void setByxdjhe(BigDecimal byxdjhe) {
        this.byxdjhe = byxdjhe;
    }

    public BigDecimal getSyjzjhe() {
        return syjzjhe;
    }

    public void setSyjzjhe(BigDecimal syjzjhe) {
        this.syjzjhe = syjzjhe;
    }

    public BigDecimal getByzhcktse() {
        return byzhcktse;
    }

    public void setByzhcktse(BigDecimal byzhcktse) {
        this.byzhcktse = byzhcktse;
    }

    public BigDecimal getByjhze() {
        return byjhze;
    }

    public void setByjhze(BigDecimal byjhze) {
        this.byjhze = byjhze;
    }

    public BigDecimal getByybltse() {
        return byybltse;
    }

    public void setByybltse(BigDecimal byybltse) {
        this.byybltse = byybltse;
    }

    public BigDecimal getByjhye() {
        return byjhye;
    }

    public void setByjhye(BigDecimal byjhye) {
        this.byjhye = byjhye;
    }

    public BigDecimal getByjhwcl() {
        return byjhwcl;
    }

    public void setByjhwcl(BigDecimal byjhwcl) {
        this.byjhwcl = byjhwcl;
    }

    public BigDecimal getBnljbltse() {
        return bnljbltse;
    }

    public void setBnljbltse(BigDecimal bnljbltse) {
        this.bnljbltse = bnljbltse;
    }

    public BigDecimal getBnljyzhse() {
        return bnljyzhse;
    }

    public void setBnljyzhse(BigDecimal bnljyzhse) {
        this.bnljyzhse = bnljyzhse;
    }

    public BigDecimal getBnljxdjhe() {
        return bnljxdjhe;
    }

    public void setBnljxdjhe(BigDecimal bnljxdjhe) {
        this.bnljxdjhe = bnljxdjhe;
    }

    public BigDecimal getBnljjhwcl() {
        return bnljjhwcl;
    }

    public void setBnljjhwcl(BigDecimal bnljjhwcl) {
        this.bnljjhwcl = bnljjhwcl;
    }
}
