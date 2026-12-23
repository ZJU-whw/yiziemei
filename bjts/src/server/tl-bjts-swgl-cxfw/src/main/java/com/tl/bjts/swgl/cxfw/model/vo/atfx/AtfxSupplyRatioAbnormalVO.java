package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @description 供货企业供货比例异常增大查询VO
 * @author: Mamf
 * @date: 2025/12/15 16:23
 */
public class AtfxSupplyRatioAbnormalVO {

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
    @ExcelSetting(colTitleName = "开业日期")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date gysDjRq;

    /**
     * 本期月份（YYYYMM）
     */
    @ExcelSetting(colTitleName = "开票月份")
    private String byue;

    /**
     * 供应商首次开票日期
     */
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date gysSckprq;

    /**
     * 本期计税金额
     */
    @ExcelSetting(colTitleName = "开票金额")
    private BigDecimal jsje;


    /**
     * 上期计税金额
     */
    @ExcelSetting(colTitleName = "上月开票金额")
    private BigDecimal jsjeSyue;

    /**
     * 环比增长金额
     */
    @ExcelSetting(colTitleName = "开票增加金额")
    private BigDecimal jsjeHbzz;

    /**
     * 环比增长率(%)
     */
    @ExcelSetting(colTitleName = "环比增长率(%)")
    private Double jsjeHb;


    /**
     * 上期月份（YYYYMM）
     */
    private String syue;


    /**
     * 供应商首次申报退税日期
     */
    private String gysSctssbrq;

    /**
     * 供应商本年开票份数
     */
    private Integer gysBskphs;

    public String getGhfnsrsbh1() {
        return this.ghfnsrsbh1;

    }

    public void setGhfnsrsbh1(String ghfnsrsbh1) {
        this.ghfnsrsbh1 = ghfnsrsbh1;
    }

    public String getByue() {
        return this.byue;

    }

    public void setByue(String byue) {
        this.byue = byue;
    }


    public String getSyue() {
        return this.syue;

    }

    public void setSyue(String syue) {
        this.syue = syue;
    }

    public BigDecimal getJsje() {
        return this.jsje;

    }

    public void setJsje(BigDecimal jsje) {
        this.jsje = jsje;
    }

    public BigDecimal getJsjeSyue() {
        return this.jsjeSyue;

    }

    public void setJsjeSyue(BigDecimal jsjeSyue) {
        this.jsjeSyue = jsjeSyue;
    }

    public BigDecimal getJsjeHbzz() {
        return this.jsjeHbzz;

    }

    public void setJsjeHbzz(BigDecimal jsjeHbzz) {
        this.jsjeHbzz = jsjeHbzz;
    }

    public Double getJsjeHb() {
        return this.jsjeHb;

    }

    public void setJsjeHb(Double jsjeHb) {
        this.jsjeHb = jsjeHb;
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

    public String getGysSctssbrq() {
        return this.gysSctssbrq;

    }

    public void setGysSctssbrq(String gysSctssbrq) {
        this.gysSctssbrq = gysSctssbrq;
    }

    public Integer getGysBskphs() {
        return this.gysBskphs;

    }

    public void setGysBskphs(Integer gysBskphs) {
        this.gysBskphs = gysBskphs;
    }
}
