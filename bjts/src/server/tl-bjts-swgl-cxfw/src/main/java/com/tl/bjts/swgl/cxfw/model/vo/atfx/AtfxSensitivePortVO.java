package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @description 敏感口岸查询VO
 * @author: Mamf
 * @date: 2025/12/15 12:38
 */
public class AtfxSensitivePortVO {

    /**
     * 报关国别/地区代码
     */
    @ExcelSetting(colTitleName = "口岸代码")
    private String hggqkaDm;

    /**
     * 报关国别/地区名称
     */
    @ExcelSetting(colTitleName = "口岸名称")
    private String hgmc;

    /**
     * 出口额
     */
    @ExcelSetting(colTitleName = "出口额")
    private BigDecimal mylaj;

    /**
     * 报关单份数
     */
    private Long bgdfs;

    @ExcelSetting(colTitleName = "出口额占比")
    private Double ckezb;

    /**
     * 申报单位数量
     */
    @ExcelSetting(colTitleName = "申报单位数量")
    private Long sbdwsl;

    public Double getCkezb() {
        return this.ckezb;

    }

    public void setCkezb(Double ckezb) {
        this.ckezb = ckezb;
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

    public Long getBgdfs() {
        return this.bgdfs;

    }

    public void setBgdfs(Long bgdfs) {
        this.bgdfs = bgdfs;
    }

    public BigDecimal getMylaj() {
        return this.mylaj;

    }

    public void setMylaj(BigDecimal mylaj) {
        this.mylaj = mylaj;
    }

    public Long getSbdwsl() {
        return this.sbdwsl;

    }

    public void setSbdwsl(Long sbdwsl) {
        this.sbdwsl = sbdwsl;
    }
}
