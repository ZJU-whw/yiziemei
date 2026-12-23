package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/6/6 11:41
 * @description：退免税办理情况（下属企业）
 */
public class CollectAQyInfo {

    /**
     * 税务机关代码
     */
    @ExcelSetting(colTitleName = "税务机关代码",isFirst = true)
    private String swjgDm;

    /**
     * 地区
     */
    @ExcelSetting(colTitleName = "地区")
    private String areaOrMc;

    /**
     * 本年退税额
     */
    @ExcelSetting(colTitleName = "本年退税额")
    private BigDecimal bntse;

    /**
     * 本年免抵额
     */
    @ExcelSetting(colTitleName = "本年免抵额")
    private BigDecimal bnmde;

    /**
     * 本年返纳额
     */
    @ExcelSetting(colTitleName = "本年返纳额")
    private BigDecimal bnfne;

    /**
     * 上年退税额
     */
    @ExcelSetting(colTitleName = "上年退税额")
    private BigDecimal sntse;

    /**
     * 上年免抵额
     */
    @ExcelSetting(colTitleName = "上年免抵额")
    private BigDecimal snmde;

    /**
     * 上年返纳额
     */
    @ExcelSetting(colTitleName = "上年返纳额")
    private BigDecimal snfne;

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getAreaOrMc() {
        return areaOrMc;
    }

    public void setAreaOrMc(String areaOrMc) {
        this.areaOrMc = areaOrMc;
    }

    public BigDecimal getBntse() {
        return bntse;
    }

    public void setBntse(BigDecimal bntse) {
        this.bntse = bntse;
    }

    public BigDecimal getBnmde() {
        return bnmde;
    }

    public void setBnmde(BigDecimal bnmde) {
        this.bnmde = bnmde;
    }

    public BigDecimal getBnfne() {
        return bnfne;
    }

    public void setBnfne(BigDecimal bnfne) {
        this.bnfne = bnfne;
    }

    public BigDecimal getSntse() {
        return sntse;
    }

    public void setSntse(BigDecimal sntse) {
        this.sntse = sntse;
    }

    public BigDecimal getSnmde() {
        return snmde;
    }

    public void setSnmde(BigDecimal snmde) {
        this.snmde = snmde;
    }

    public BigDecimal getSnfne() {
        return snfne;
    }

    public void setSnfne(BigDecimal snfne) {
        this.snfne = snfne;
    }
}
