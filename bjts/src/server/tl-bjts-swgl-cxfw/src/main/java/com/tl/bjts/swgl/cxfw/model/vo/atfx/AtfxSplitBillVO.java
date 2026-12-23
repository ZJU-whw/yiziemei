package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @description 同一提单分单报关查询VO
 * @author: Mamf
 * @date: 2025/12/15 12:22
 */
public class AtfxSplitBillVO {

    /**
     * 出口日期
     */
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "出口日期")
    private Date ckrq1;

    /**
     * 出口报关单号
     */
    @ExcelSetting(colTitleName = "出口报关单号")
    private String ckbgdh;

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
     * 美元离岸价
     */
    @ExcelSetting(colTitleName = "美元离岸价")
    private BigDecimal mylaj;

    /**
     * 报关国别/地区代码
     */
    @ExcelSetting(colTitleName = "离境口岸")
    private String hggqkaDm;

    /**
     * 报关国别/地区名称
     */
    @ExcelSetting(colTitleName = "口岸名称")
    private String hgmc;

    /**
     * 贸易国/地区代码
     */
    @ExcelSetting(colTitleName = "贸易国")
    private String mygdqszDm;

    /**
     * 贸易国/地区名称
     */
    @ExcelSetting(colTitleName = "国家名称")
    private String gbName;

    /**
     * 出口合同号
     */
    @ExcelSetting(colTitleName = "合同号")
    private String ckhth;

    /**
     * 提运单号
     */
    @ExcelSetting(colTitleName = "提单号")
    private String tydh;

    public Date getCkrq1() {
        return this.ckrq1;

    }

    public void setCkrq1(Date ckrq1) {
        this.ckrq1 = ckrq1;
    }

    public String getCkbgdh() {
        return this.ckbgdh;

    }

    public void setCkbgdh(String ckbgdh) {
        this.ckbgdh = ckbgdh;
    }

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

    public BigDecimal getMylaj() {
        return this.mylaj;

    }

    public void setMylaj(BigDecimal mylaj) {
        this.mylaj = mylaj;
    }

    public String getHggqkaDm() {
        return this.hggqkaDm;

    }

    public void setHggqkaDm(String hggqkaDm) {
        this.hggqkaDm = hggqkaDm;
    }

    public String getHgmc() {
        return this.hgmc;

    }

    public void setHgmc(String hgmc) {
        this.hgmc = hgmc;
    }

    public String getMygdqszDm() {
        return this.mygdqszDm;

    }

    public void setMygdqszDm(String mygdqszDm) {
        this.mygdqszDm = mygdqszDm;
    }

    public String getGbName() {
        return this.gbName;

    }

    public void setGbName(String gbName) {
        this.gbName = gbName;
    }

    public String getCkhth() {
        return this.ckhth;

    }

    public void setCkhth(String ckhth) {
        this.ckhth = ckhth;
    }

    public String getTydh() {
        return this.tydh;

    }

    public void setTydh(String tydh) {
        this.tydh = tydh;
    }
}
