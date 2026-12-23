package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/6/8 18:39
 * @description：
 */
public class CollectFQyInfo {

    /**
     * 全省排名
     */
    @ExcelSetting(colTitleName = "全省排名",isFirst = true)
    private Integer qsPm;

    /**
     * 地市排名
     */
    @ExcelSetting(colTitleName = "地市排名",isFirst = true)
    private Integer dsPm;

    /**
     * 区县排名
     */
    @ExcelSetting(colTitleName = "区县排名",isFirst = true)
    private Integer qxPm;

    /**
     * 企业社会信用代码
     */
    @ExcelSetting(colTitleName = "企业社会信用代码")
    private String nsrsbh;
    /**
     * 企业名称
     */
    @ExcelSetting(colTitleName = "企业名称")
    private String nsrmc;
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

    /**
     * 税务机关代码
     */
    @ExcelSetting(colTitleName = "税务机关代码")
    private String swjgDm;

    public Integer getQsPm() {
        return qsPm;
    }

    public void setQsPm(Integer qsPm) {
        this.qsPm = qsPm;
    }

    public Integer getDsPm() {
        return dsPm;
    }

    public void setDsPm(Integer dsPm) {
        this.dsPm = dsPm;
    }

    public Integer getQxPm() {
        return qxPm;
    }

    public void setQxPm(Integer qxPm) {
        this.qxPm = qxPm;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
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

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }
}
