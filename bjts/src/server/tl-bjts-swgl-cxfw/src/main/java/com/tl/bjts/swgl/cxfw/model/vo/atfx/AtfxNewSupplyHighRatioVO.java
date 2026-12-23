package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @description 供货企业成立时间短且供货比例高查询VO
 * @author: Mamf
 * @date: 2025/12/15 16:58
 */
public class AtfxNewSupplyHighRatioVO {

    /**
     * 供货方纳税人识别号
     */
    @ExcelSetting(colTitleName = "供应商税号")
    private String ghfnsrsbh1;

    /**
     * 供应商名称
     */
    @ExcelSetting(colTitleName = "供应商名称")
    private String gysmc;

    /**
     * 供应商行政区划号
     */
    private String gysxzqh;

    /**
     * 行政区划名称
     */
    @ExcelSetting(colTitleName = "供应商省份")
    private String mc;

    /**
     * 供应商登记日期
     */
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "开业日期")
    private Date gysDjRq;

    /**
     * 供应商首次开票日期
     */
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "最早开票日期")
    private Date gysSckprq;

    /**
     * 最晚开票日期
     */
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date kprqz;

    /**
     * 该供应商计税金额
     */
    @ExcelSetting(colTitleName = "开票金额")
    private BigDecimal jsje;

    /**
     * 总计税金额
     */
    @ExcelSetting(colTitleName = "当月总进货金额")
    private BigDecimal jsjeHj;

    /**
     * 该供应商占比(%)
     */
    @ExcelSetting(colTitleName = "占比")
    private Double zb;


    public String getGhfnsrsbh1() {
        return this.ghfnsrsbh1;

    }

    public void setGhfnsrsbh1(String ghfnsrsbh1) {
        this.ghfnsrsbh1 = ghfnsrsbh1;
    }

    public Date getKprqz() {
        return this.kprqz;

    }

    public void setKprqz(Date kprqz) {
        this.kprqz = kprqz;
    }

    public BigDecimal getJsje() {
        return this.jsje;

    }

    public void setJsje(BigDecimal jsje) {
        this.jsje = jsje;
    }

    public BigDecimal getJsjeHj() {
        return this.jsjeHj;

    }

    public void setJsjeHj(BigDecimal jsjeHj) {
        this.jsjeHj = jsjeHj;
    }

    public Double getZb() {
        return this.zb;

    }

    public void setZb(Double zb) {
        this.zb = zb;
    }

    public String getGysmc() {
        return this.gysmc;

    }

    public void setGysmc(String gysmc) {
        this.gysmc = gysmc;
    }

    public String getGysxzqh() {
        return this.gysxzqh;

    }

    public void setGysxzqh(String gysxzqh) {
        this.gysxzqh = gysxzqh;
    }

    public String getMc() {
        return this.mc;

    }

    public void setMc(String mc) {
        this.mc = mc;
    }

    public Date getGysDjRq() {
        return this.gysDjRq;

    }

    public void setGysDjRq(Date gysDjRq) {
        this.gysDjRq = gysDjRq;
    }

    public Date getGysSckprq() {
        return this.gysSckprq;

    }

    public void setGysSckprq(Date gysSckprq) {
        this.gysSckprq = gysSckprq;
    }
}
