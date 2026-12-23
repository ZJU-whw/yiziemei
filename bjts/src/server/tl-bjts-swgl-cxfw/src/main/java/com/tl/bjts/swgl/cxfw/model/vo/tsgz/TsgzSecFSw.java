package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/6/9 13:54
 * @description：
 */
public class TsgzSecFSw {

    /**
     * 税务机关代码
     */
    private String swjgDm;
    /**
     * 地区
     */
    @ExcelSetting(colTitleName = "地区",isFirst = true)
    private String area;
    /**
     * 申报户数
     */
    @ExcelSetting(colTitleName = "户数")
    private Integer sbhs;
    /**
     * 开单数
     */
    @ExcelSetting(colTitleName = "开单数")
    private Integer kds;
    /**
     * 出口额
     */
    @ExcelSetting(colTitleName = "出口额")
    private BigDecimal cke;
    /**
     * 退免税额
     */
    @ExcelSetting(colTitleName = "办理退（免）税")
    private BigDecimal tmse;
    /**
     * 退免税额同比
     */
    @ExcelSetting(colTitleName = "同比（%）")
    private BigDecimal tmseTb;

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

    public BigDecimal getCke() {
        return cke;
    }

    public void setCke(BigDecimal cke) {
        this.cke = cke;
    }

    public BigDecimal getTmseTb() {
        return tmseTb;
    }

    public void setTmseTb(BigDecimal tmseTb) {
        this.tmseTb = tmseTb;
    }
}
