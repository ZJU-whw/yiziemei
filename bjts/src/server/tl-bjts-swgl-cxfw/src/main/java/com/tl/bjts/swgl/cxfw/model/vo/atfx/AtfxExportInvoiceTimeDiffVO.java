package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @description 出口时间与进货发票时间相差较大查询VO
 * @author: Mamf
 * @date: 2025/12/15 16:01
 */
public class AtfxExportInvoiceTimeDiffVO {

    /**
     * 关联号
     */
    @ExcelSetting(colTitleName = "关联号")
    private String glh;

    /**
     * 出口报关单号/代理证明号
     */
    @ExcelSetting(colTitleName = "出口报关单号")
    private String ckbgdh;

    /**
     * 出口日期
     */
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "出口日期")
    private Date ckrq1;

    /**
     * 进货凭证号
     */
    @ExcelSetting(colTitleName = "进货凭证号")
    private String jhpzh;

    /**
     * 开票日期
     */
    @ExcelSetting(colTitleName = "供方开票时间")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date kprq;

    /**
     * 计税金额
     */
    @ExcelSetting(colTitleName = "供货不含税金额")
    private BigDecimal jsje;

    /**
     * 退税额
     */
    @ExcelSetting(colTitleName = "退税额")
    private BigDecimal tse;

    /**
     * 开票间隔天数
     */
    @ExcelSetting(colTitleName = "开票滞后天数")
    private Integer kpzhts;

    /**
     * 出口商品代码
     */
    @ExcelSetting(colTitleName = "商品代码")
    private String ckspDm;

    /**
     * 规范申报商品名称
     */
    @ExcelSetting(colTitleName = "海关商品名称")
    private String gfhhgspmc;

    /**
     * 规格型号
     */
    @ExcelSetting(colTitleName = "规格型号")
    private String ggxh;

    /**
     * 人民币离岸价
     */
    @ExcelSetting(colTitleName = "人民币离岸价")
    private BigDecimal rmblaj;

    /**
     * 美元离岸价
     */
    @ExcelSetting(colTitleName = "美元离岸价")
    private BigDecimal mylaj;

    /**
     * 申报计量单位代码
     */
    @ExcelSetting(colTitleName = "申报计量单位代码")
    private String sbjldwDm;

    /**
     * 申报数量
     */
    @ExcelSetting(colTitleName = "申报数量")
    private Double sbsl1;

    /**
     * 第一计量单位代码
     */
    @ExcelSetting(colTitleName = "第一计量单位代码")
    private String dyjldwDm;

    /**
     * 出口数量
     */
    @ExcelSetting(colTitleName = "出口数量")
    private Double cksl;

    /**
     * 第二计量单位代码
     */
    @ExcelSetting(colTitleName = "第二计量单位代码")
    private String dejldwDm;

    /**
     * 第二出口数量
     */
    @ExcelSetting(colTitleName = "第二出口数量")
    private Double decksl;

    /**
     * 交易单位名称
     */
    @ExcelSetting(colTitleName = "经营单位名称")
    private String jydwmc;

    /**
     * 运输方式代码
     */
    @ExcelSetting(colTitleName = "运输方式")
    private String ysfsDm;

    /**
     * 提运单号
     */
    @ExcelSetting(colTitleName = "提运单号")
    private String tydh;

    /**
     * 海关成交方式代码
     */
    @ExcelSetting(colTitleName = "海关成交方式")
    private String hgcjfsDm;

    /**
     * 贸易国/地区代码
     */
    @ExcelSetting(colTitleName = "贸易国别")
    private String mygdqszDm;

    /**
     * 征免性质国别/地区代码
     */
    @ExcelSetting(colTitleName = "最终目的国")
    private String zzmdgdqszDm;

    /**
     * 供货方纳税人识别号
     */
    @ExcelSetting(colTitleName = "供货方识别号")
    private String ghfnsrsbh1;

    /**
     * 供应商名称
     */
    @ExcelSetting(colTitleName = "供货方名称")
    private String gysmc;

    public String getGlh() {
        return this.glh;

    }

    public void setGlh(String glh) {
        this.glh = glh;
    }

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

    public String getJhpzh() {
        return this.jhpzh;

    }

    public void setJhpzh(String jhpzh) {
        this.jhpzh = jhpzh;
    }

    public Date getKprq() {
        return this.kprq;

    }

    public void setKprq(Date kprq) {
        this.kprq = kprq;
    }



    public Integer getKpzhts() {
        return this.kpzhts;

    }

    public void setKpzhts(Integer kpzhts) {
        this.kpzhts = kpzhts;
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

    public String getGgxh() {
        return this.ggxh;

    }

    public void setGgxh(String ggxh) {
        this.ggxh = ggxh;
    }

    public BigDecimal getJsje() {
        return this.jsje;

    }

    public void setJsje(BigDecimal jsje) {
        this.jsje = jsje;
    }

    public BigDecimal getTse() {
        return this.tse;

    }

    public void setTse(BigDecimal tse) {
        this.tse = tse;
    }

    public BigDecimal getRmblaj() {
        return this.rmblaj;

    }

    public void setRmblaj(BigDecimal rmblaj) {
        this.rmblaj = rmblaj;
    }

    public BigDecimal getMylaj() {
        return this.mylaj;

    }

    public void setMylaj(BigDecimal mylaj) {
        this.mylaj = mylaj;
    }

    public String getSbjldwDm() {
        return this.sbjldwDm;

    }

    public void setSbjldwDm(String sbjldwDm) {
        this.sbjldwDm = sbjldwDm;
    }

    public Double getSbsl1() {
        return this.sbsl1;

    }

    public void setSbsl1(Double sbsl1) {
        this.sbsl1 = sbsl1;
    }

    public String getDyjldwDm() {
        return this.dyjldwDm;

    }

    public void setDyjldwDm(String dyjldwDm) {
        this.dyjldwDm = dyjldwDm;
    }

    public Double getCksl() {
        return this.cksl;

    }

    public void setCksl(Double cksl) {
        this.cksl = cksl;
    }

    public String getDejldwDm() {
        return this.dejldwDm;

    }

    public void setDejldwDm(String dejldwDm) {
        this.dejldwDm = dejldwDm;
    }

    public Double getDecksl() {
        return this.decksl;

    }

    public void setDecksl(Double decksl) {
        this.decksl = decksl;
    }

    public String getJydwmc() {
        return this.jydwmc;

    }

    public void setJydwmc(String jydwmc) {
        this.jydwmc = jydwmc;
    }

    public String getYsfsDm() {
        return this.ysfsDm;

    }

    public void setYsfsDm(String ysfsDm) {
        this.ysfsDm = ysfsDm;
    }

    public String getTydh() {
        return this.tydh;

    }

    public void setTydh(String tydh) {
        this.tydh = tydh;
    }

    public String getHgcjfsDm() {
        return this.hgcjfsDm;

    }

    public void setHgcjfsDm(String hgcjfsDm) {
        this.hgcjfsDm = hgcjfsDm;
    }

    public String getMygdqszDm() {
        return this.mygdqszDm;

    }

    public void setMygdqszDm(String mygdqszDm) {
        this.mygdqszDm = mygdqszDm;
    }

    public String getZzmdgdqszDm() {
        return this.zzmdgdqszDm;

    }

    public void setZzmdgdqszDm(String zzmdgdqszDm) {
        this.zzmdgdqszDm = zzmdgdqszDm;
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
}
