package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/9/26 14:24
 * @description：
 */
public class TsgzSecEMxVO {

    /**
     * 纳税人识别号
     */
    @ExcelSetting(colTitleName = "纳税人识别号",isFirst = true)
    private String nsrsbh;

    /**
     * 企业名称
     */
    @ExcelSetting(colTitleName = "企业名称")
    private String nsrmc;

    /**
     * 业务描述
     */
    @ExcelSetting(colTitleName = "业务描述")
    private String nkywms;

    /**
     * 发生时间
     */
    @ExcelSetting(colTitleName = "发生时间")
    private String fssj;

    /**
     * 处理状态
     */
    @ExcelSetting(colTitleName = "处理状态")
    private String nkclzt;

    /**
     * 处理说明
     */
    @ExcelSetting(colTitleName = "处理说明")
    private String nkclsm;

    /**
     * 金额
     */
    @ExcelSetting(colTitleName = "金额")
    private BigDecimal nkje;

    /**
     * 税额
     */
    @ExcelSetting(colTitleName = "税额")
    private BigDecimal nkse;

    /**
     * 地区
     */
    @ExcelSetting(colTitleName = "地区")
    private String area;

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

    public String getNkywms() {
        return nkywms;
    }

    public void setNkywms(String nkywms) {
        this.nkywms = nkywms;
    }

    public String getFssj() {
        return fssj;
    }

    public void setFssj(String fssj) {
        this.fssj = fssj;
    }

    public String getNkclzt() {
        return nkclzt;
    }

    public void setNkclzt(String nkclzt) {
        this.nkclzt = nkclzt;
    }

    public String getNkclsm() {
        return nkclsm;
    }

    public void setNkclsm(String nkclsm) {
        this.nkclsm = nkclsm;
    }

    public BigDecimal getNkje() {
        return nkje;
    }

    public void setNkje(BigDecimal nkje) {
        this.nkje = nkje;
    }

    public BigDecimal getNkse() {
        return nkse;
    }

    public void setNkse(BigDecimal nkse) {
        this.nkse = nkse;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }
}
