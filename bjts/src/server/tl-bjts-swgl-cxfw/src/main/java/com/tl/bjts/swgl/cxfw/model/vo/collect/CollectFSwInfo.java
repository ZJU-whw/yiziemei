package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/6/8 18:39
 * @description：
 */
public class CollectFSwInfo {

    /**
     * 税务机关代码
     */
    @ExcelSetting(colTitleName = "税务机关代码",isFirst = true)
    private String swjgDm;
    /**
     * 地区
     */
    @ExcelSetting(colTitleName = "地区")
    private String area;
    /**
     * 申报户数
     */
    @ExcelSetting(colTitleName = "申报户数")
    private Integer sbhs;

    /**
     * 开单数
     */
    @ExcelSetting(colTitleName = "开单数")
    private Integer kds;
    /**
     * 退免税额
     */
    @ExcelSetting(colTitleName = "退免税额")
    private BigDecimal tmse;
    /**
     * 上年退免税额
     */
    @ExcelSetting(colTitleName = "上年退免税额")
    private BigDecimal sntmse;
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

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public Integer getSbhs() {
        return sbhs;
    }

    public void setSbhs(Integer sbhs) {
        this.sbhs = sbhs;
    }

    public Integer getKds() {
        return kds;
    }

    public void setKds(Integer kds) {
        this.kds = kds;
    }

    public BigDecimal getTmse() {
        return tmse;
    }

    public void setTmse(BigDecimal tmse) {
        this.tmse = tmse;
    }

    public BigDecimal getSntmse() {
        return sntmse;
    }

    public void setSntmse(BigDecimal sntmse) {
        this.sntmse = sntmse;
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
}
