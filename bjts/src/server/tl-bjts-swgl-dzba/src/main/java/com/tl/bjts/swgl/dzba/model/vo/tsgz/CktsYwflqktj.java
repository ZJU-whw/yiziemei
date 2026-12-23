package com.tl.bjts.swgl.dzba.model.vo.tsgz;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;

/**
 * @描述: 出口退税-按业务分类退税情况统计(本年累计）
 * @作者: likun
 * @时间: 2021/6/30 14:33
 */
public class CktsYwflqktj {
    /**
     * 以下用于接口返回
     */
    private Integer pcSbWm; //批次数(外贸)
    private Integer pcSqWm; // 批次数(外贸)-上期
    private BigDecimal tblvPcWm; //	变动率-批次(外贸)

    private BigDecimal tseSbWm; //	申报退税额(外贸)
    private BigDecimal tseSqWm; //申报退税额(外贸)-上期
    private BigDecimal 	tblvTseWm; //变动率-申报退税额(外贸)

    private Integer pcSbSc; //批次数(生产)
    private Integer pcSqSc; // 批次数(生产)-上期
    private BigDecimal tblvPcSc; //	变动率-批次(生产)

    private BigDecimal tseSbSc; //	申报退税额(生产)
    private BigDecimal tseSqSc; //申报退税额(生产)-上期
    private BigDecimal 	tblvTseSc; //变动率-申报退税额(生产)

    private Integer pcSbZj; //批次数(总计)
    private Integer pcSqZj; // 批次数(总计)-上期
    private BigDecimal tblvPcZj; //	变动率-批次(总计)

    private BigDecimal tseSbZj; //	申报退税额(总计)
    private BigDecimal tseSqZj; //申报退税额(总计)-上期
    private BigDecimal 	tblvTseZj; //变动率-申报退税额(总计)

    /**
     * 以下用于查询数据库中返回
     */

    @JsonIgnore
    private Integer pcSb;
    @JsonIgnore
    private BigDecimal tseSb;
    @JsonIgnore
    private Integer pcSq;
    @JsonIgnore
    private BigDecimal tseSq;
    @JsonIgnore
    private BigDecimal tblvPc;
    @JsonIgnore
    private BigDecimal tblvTse;

    public Integer getPcSbWm() {
        return pcSbWm;
    }

    public void setPcSbWm(Integer pcSbWm) {
        this.pcSbWm = pcSbWm;
    }

    public Integer getPcSqWm() {
        return pcSqWm;
    }

    public void setPcSqWm(Integer pcSqWm) {
        this.pcSqWm = pcSqWm;
    }

    public BigDecimal getTblvPcWm() {
        return tblvPcWm;
    }

    public void setTblvPcWm(BigDecimal tblvPcWm) {
        this.tblvPcWm = tblvPcWm;
    }

    public BigDecimal getTseSbWm() {
        return tseSbWm;
    }

    public void setTseSbWm(BigDecimal tseSbWm) {
        this.tseSbWm = tseSbWm;
    }

    public BigDecimal getTseSqWm() {
        return tseSqWm;
    }

    public void setTseSqWm(BigDecimal tseSqWm) {
        this.tseSqWm = tseSqWm;
    }

    public BigDecimal getTblvTseWm() {
        return tblvTseWm;
    }

    public void setTblvTseWm(BigDecimal tblvTseWm) {
        this.tblvTseWm = tblvTseWm;
    }

    public Integer getPcSbSc() {
        return pcSbSc;
    }

    public void setPcSbSc(Integer pcSbSc) {
        this.pcSbSc = pcSbSc;
    }

    public Integer getPcSqSc() {
        return pcSqSc;
    }

    public void setPcSqSc(Integer pcSqSc) {
        this.pcSqSc = pcSqSc;
    }

    public BigDecimal getTblvPcSc() {
        return tblvPcSc;
    }

    public void setTblvPcSc(BigDecimal tblvPcSc) {
        this.tblvPcSc = tblvPcSc;
    }

    public BigDecimal getTseSbSc() {
        return tseSbSc;
    }

    public void setTseSbSc(BigDecimal tseSbSc) {
        this.tseSbSc = tseSbSc;
    }

    public BigDecimal getTseSqSc() {
        return tseSqSc;
    }

    public void setTseSqSc(BigDecimal tseSqSc) {
        this.tseSqSc = tseSqSc;
    }

    public BigDecimal getTblvTseSc() {
        return tblvTseSc;
    }

    public void setTblvTseSc(BigDecimal tblvTseSc) {
        this.tblvTseSc = tblvTseSc;
    }

    public Integer getPcSbZj() {
        return pcSbZj;
    }

    public void setPcSbZj(Integer pcSbZj) {
        this.pcSbZj = pcSbZj;
    }

    public Integer getPcSqZj() {
        return pcSqZj;
    }

    public void setPcSqZj(Integer pcSqZj) {
        this.pcSqZj = pcSqZj;
    }

    public BigDecimal getTblvPcZj() {
        return tblvPcZj;
    }

    public void setTblvPcZj(BigDecimal tblvPcZj) {
        this.tblvPcZj = tblvPcZj;
    }

    public BigDecimal getTseSbZj() {
        return tseSbZj;
    }

    public void setTseSbZj(BigDecimal tseSbZj) {
        this.tseSbZj = tseSbZj;
    }

    public BigDecimal getTseSqZj() {
        return tseSqZj;
    }

    public void setTseSqZj(BigDecimal tseSqZj) {
        this.tseSqZj = tseSqZj;
    }

    public BigDecimal getTblvTseZj() {
        return tblvTseZj;
    }

    public void setTblvTseZj(BigDecimal tblvTseZj) {
        this.tblvTseZj = tblvTseZj;
    }

    public Integer getPcSb() {
        return pcSb;
    }

    public void setPcSb(Integer pcSb) {
        this.pcSb = pcSb;
    }

    public BigDecimal getTseSb() {
        return tseSb;
    }

    public void setTseSb(BigDecimal tseSb) {
        this.tseSb = tseSb;
    }

    public Integer getPcSq() {
        return pcSq;
    }

    public void setPcSq(Integer pcSq) {
        this.pcSq = pcSq;
    }

    public BigDecimal getTseSq() {
        return tseSq;
    }

    public void setTseSq(BigDecimal tseSq) {
        this.tseSq = tseSq;
    }

    public BigDecimal getTblvPc() {
        return tblvPc;
    }

    public void setTblvPc(BigDecimal tblvPc) {
        this.tblvPc = tblvPc;
    }

    public BigDecimal getTblvTse() {
        return tblvTse;
    }

    public void setTblvTse(BigDecimal tblvTse) {
        this.tblvTse = tblvTse;
    }
}
