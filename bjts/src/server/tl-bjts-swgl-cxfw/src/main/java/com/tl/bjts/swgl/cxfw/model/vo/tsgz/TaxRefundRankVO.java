package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @description 退免税排名统计视图对象
 * @author: Mamf
 * @date: 2026/7/7 11:27
 */
public class TaxRefundRankVO {
    /**
     * 退税机关代码
     */
    @ExcelSetting(colTitleName = "退税机关代码")
    private String swjgdm;

    /**
     * 社会信用代码/纳税人识别号
     */
    @ExcelSetting(colTitleName = "社会信用代码/纳税人识别号")
    private String nsrsbh;

    /**
     * 企业名称
     */
    @ExcelSetting(colTitleName = "企业名称")
    private String nsrmc;

    /**
     * 本年办理退免税额
     */
    @ExcelSetting(colTitleName = "本年办理退免税额")
    private BigDecimal tmseN;

    /**
     * 其中本年退税额
     */
    @ExcelSetting(colTitleName = "其中本年退税额")
    private BigDecimal tseN;

    /**
     * 其中本年免抵额
     */
    @ExcelSetting(colTitleName = "其中本年免抵额")
    private BigDecimal mdeN;

    /**
     * 本年区县级排名
     */
    @ExcelSetting(colTitleName = "本年区县级排名")
    private BigDecimal ckpm1N;

    /**
     * 本年地市级排名
     */
    @ExcelSetting(colTitleName = "本年地市级排名")
    private BigDecimal ckpm2N;

    /**
     * 本年全省排名
     */
    @ExcelSetting(colTitleName = "本年全省排名")
    private BigDecimal ckpm3N;

    /**
     * 上年同期退免税额
     */
    @ExcelSetting(colTitleName = "上年同期退免税额")
    private BigDecimal tmseL;

    /**
     * 其中上年退税额
     */
    @ExcelSetting(colTitleName = "其中上年退税额")
    private BigDecimal tseL;

    /**
     * 其中上年免抵额
     */
    @ExcelSetting(colTitleName = "其中上年免抵额")
    private BigDecimal mdeL;

    /**
     * 上年区县级排名
     */
    @ExcelSetting(colTitleName = "上年区县级排名")
    private BigDecimal ckpm1L;

    /**
     * 上年地市级排名
     */
    @ExcelSetting(colTitleName = "上年地市级排名")
    private BigDecimal ckpm2L;

    /**
     * 上年全省排名
     */
    @ExcelSetting(colTitleName = "上年全省排名")
    private BigDecimal ckpm3L;

    public String getSwjgdm() {
        return this.swjgdm;

    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getNsrsbh() {
        return this.nsrsbh;

    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getNsrmc() {
        return this.nsrmc;

    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public BigDecimal getTmseN() {
        return this.tmseN;

    }

    public void setTmseN(BigDecimal tmseN) {
        this.tmseN = tmseN;
    }

    public BigDecimal getTseN() {
        return this.tseN;

    }

    public void setTseN(BigDecimal tseN) {
        this.tseN = tseN;
    }

    public BigDecimal getMdeN() {
        return this.mdeN;

    }

    public void setMdeN(BigDecimal mdeN) {
        this.mdeN = mdeN;
    }

    public BigDecimal getCkpm1N() {
        return this.ckpm1N;

    }

    public void setCkpm1N(BigDecimal ckpm1N) {
        this.ckpm1N = ckpm1N;
    }

    public BigDecimal getCkpm2N() {
        return this.ckpm2N;

    }

    public void setCkpm2N(BigDecimal ckpm2N) {
        this.ckpm2N = ckpm2N;
    }

    public BigDecimal getCkpm3N() {
        return this.ckpm3N;

    }

    public void setCkpm3N(BigDecimal ckpm3N) {
        this.ckpm3N = ckpm3N;
    }

    public BigDecimal getTmseL() {
        return this.tmseL;

    }

    public void setTmseL(BigDecimal tmseL) {
        this.tmseL = tmseL;
    }

    public BigDecimal getTseL() {
        return this.tseL;

    }

    public void setTseL(BigDecimal tseL) {
        this.tseL = tseL;
    }

    public BigDecimal getMdeL() {
        return this.mdeL;

    }

    public void setMdeL(BigDecimal mdeL) {
        this.mdeL = mdeL;
    }

    public BigDecimal getCkpm1L() {
        return this.ckpm1L;

    }

    public void setCkpm1L(BigDecimal ckpm1L) {
        this.ckpm1L = ckpm1L;
    }

    public BigDecimal getCkpm2L() {
        return this.ckpm2L;

    }

    public void setCkpm2L(BigDecimal ckpm2L) {
        this.ckpm2L = ckpm2L;
    }

    public BigDecimal getCkpm3L() {
        return this.ckpm3L;

    }

    public void setCkpm3L(BigDecimal ckpm3L) {
        this.ckpm3L = ckpm3L;
    }
}
