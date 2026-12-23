package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/6/7 14:34
 * @description：异常增长实时监控
 */
public class CollectChDYczzInfo {

    /**
     * 排名
     */
    @ExcelSetting(colTitleName = "排名",isFirst = true)
    private Integer pm;
    /**
     * 企业名称
     */
    @ExcelSetting(colTitleName = "企业名称")
    private String nsrmc;
    /**
     * 纳税人识别号
     */
    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh;
    /**
     * 地区
     */
    @ExcelSetting(colTitleName = "地区")
    private String area;
    /**
     * 出口额
     */
    @ExcelSetting(colTitleName = "出口额")
    private BigDecimal cke;
    /**
     * 上年出口额
     */
    @ExcelSetting(colTitleName = "上年出口额")
    private BigDecimal sncke;
    /**
     * 增长出口额
     */
    @ExcelSetting(colTitleName = "增长出口额")
    private BigDecimal zzcke;

    /**
     * 出口额同比
     */
    @ExcelSetting(colTitleName = "出口额同比")
    private BigDecimal ckeTb;

    public Integer getPm() {
        return pm;
    }

    public void setPm(Integer pm) {
        this.pm = pm;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public BigDecimal getCke() {
        return cke;
    }

    public void setCke(BigDecimal cke) {
        this.cke = cke;
    }

    public BigDecimal getSncke() {
        return sncke;
    }

    public void setSncke(BigDecimal sncke) {
        this.sncke = sncke;
    }

    public BigDecimal getZzcke() {
        return zzcke;
    }

    public void setZzcke(BigDecimal zzcke) {
        this.zzcke = zzcke;
    }

    public BigDecimal getCkeTb() {
        return ckeTb;
    }

    public void setCkeTb(BigDecimal ckeTb) {
        this.ckeTb = ckeTb;
    }
}
