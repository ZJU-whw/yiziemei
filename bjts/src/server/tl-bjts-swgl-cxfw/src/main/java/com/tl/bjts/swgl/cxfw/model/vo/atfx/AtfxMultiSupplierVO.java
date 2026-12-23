package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @description 同一个报关单项号匹配多个供应商查询VO
 * @author: Mamf
 * @date: 2025/12/15 15:48
 */
public class AtfxMultiSupplierVO {

    /**
     * 出口报关单号/代理证明号
     */
    @ExcelSetting(colTitleName = "出口报关单号")
    private String ckbgdh;

    /**
     * 出口日期
     */
    @ExcelSetting(colTitleName = "出口日期")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date ckrq1;

    /**
     * 出口商品代码
     */
    @ExcelSetting(colTitleName = "商品代码")
    private String ckspDm;

    /**
     * 申报商品名称
     */
    @ExcelSetting(colTitleName = "规范化海关商品名称")
    private String sbhgspmc;

    /**
     * 美元离岸价
     */
    @ExcelSetting(colTitleName = "美元离岸价")
    private BigDecimal mylaj;

    /**
     * 供货方纳税人识别号
     */
    @ExcelSetting(colTitleName = "供货企业识别号")
    private String ghfnsrsbh1;

    /**
     * 供应商名称
     */
    @ExcelSetting(colTitleName = "供货企业名称")
    private String gysmc;

    /**
     * 开票日期
     */
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "开票日期")
    private Date kprq;

    /**
     * 计税金额
     */
    @ExcelSetting(colTitleName = "计税金额")
    private BigDecimal jsje;

    /**
     * 数量
     */
    @ExcelSetting(colTitleName = "数量")
    private Double sl;

    /**
     * 海关计量单位名称
     */
    @ExcelSetting(colTitleName = "单位")
    private String hgjldwmc;

    /**
     * 单价
     */
    @ExcelSetting(colTitleName = "单价")
    private Double dj;

    public String getCkbgdh() {
        return this.ckbgdh;

    }

    public void setCkbgdh(String ckbgdh) {
        this.ckbgdh = ckbgdh;
    }

    public Date getCkrq1() {
        return this.ckrq1;

    }

    public void setCkrq1(Date ckrq1) {
        this.ckrq1 = ckrq1;
    }

    public String getCkspDm() {
        return this.ckspDm;

    }

    public void setCkspDm(String ckspDm) {
        this.ckspDm = ckspDm;
    }

    public String getSbhgspmc() {
        return this.sbhgspmc;

    }

    public void setSbhgspmc(String sbhgspmc) {
        this.sbhgspmc = sbhgspmc;
    }



    public String getGhfnsrsbh1() {
        return this.ghfnsrsbh1;

    }

    public void setGhfnsrsbh1(String ghfnsrsbh1) {
        this.ghfnsrsbh1 = ghfnsrsbh1;
    }

    public String getGysmc() {
        return this.gysmc;

    }

    public void setGysmc(String gysmc) {
        this.gysmc = gysmc;
    }

    public Date getKprq() {
        return this.kprq;

    }

    public void setKprq(Date kprq) {
        this.kprq = kprq;
    }

    public BigDecimal getMylaj() {
        return this.mylaj;

    }

    public void setMylaj(BigDecimal mylaj) {
        this.mylaj = mylaj;
    }

    public BigDecimal getJsje() {
        return this.jsje;

    }

    public void setJsje(BigDecimal jsje) {
        this.jsje = jsje;
    }

    public Double getSl() {
        return this.sl;

    }

    public void setSl(Double sl) {
        this.sl = sl;
    }

    public String getHgjldwmc() {
        return this.hgjldwmc;

    }

    public void setHgjldwmc(String hgjldwmc) {
        this.hgjldwmc = hgjldwmc;
    }

    public Double getDj() {
        return this.dj;

    }

    public void setDj(Double dj) {
        this.dj = dj;
    }
}
