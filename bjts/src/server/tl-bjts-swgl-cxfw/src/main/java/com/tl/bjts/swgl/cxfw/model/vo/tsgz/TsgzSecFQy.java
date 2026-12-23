package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/6/9 13:54
 * @description：
 */
public class TsgzSecFQy {

    /**
     * 排名
     */
    private Integer pm;
    /**
     * 企业社会信用代码
     */
    @ExcelSetting(colTitleName = "企业社会信用代码",isFirst = true)
    private String nsrsbh;
    /**
     * 企业名称
     */
    @ExcelSetting(colTitleName = "企业名称")
    private String nsrmc;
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

    public Integer getPm() {
        return pm;
    }

    public void setPm(Integer pm) {
        this.pm = pm;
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
