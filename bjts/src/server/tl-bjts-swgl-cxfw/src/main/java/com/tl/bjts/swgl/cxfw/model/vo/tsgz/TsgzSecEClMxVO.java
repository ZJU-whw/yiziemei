package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/10/19 10:14
 * @description：
 */
public class TsgzSecEClMxVO {

    /**
     * 内控指标类别
     */
    @ExcelSetting(colTitleName = "内控指标类别",isFirst = true)
    private String nkzblb;

    /**
     * 内控指标名称
     */
    @ExcelSetting(colTitleName = "内控指标名称")
    private String nkzbmc;

    /**
     * 纳税人识别号
     */
    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh;

    /**
     * 纳税人名称
     */
    @ExcelSetting(colTitleName = "纳税人名称")
    private String nsrmc;

    /**
     * 地区
     */
    @ExcelSetting(colTitleName = "地区")
    private String area;

    /**
     * 内控金额
     */
    @ExcelSetting(colTitleName = "内控金额")
    private BigDecimal nkje;

    /**
     * 内控税额
     */
    @ExcelSetting(colTitleName = "内控税额")
    private BigDecimal nkse;

    /**
     * 内控业务描述
     */
    @ExcelSetting(colTitleName = "内控业务描述")
    private String nkywms;

    /**
     * 发生时间
     */
    @ExcelSetting(colTitleName = "发生时间")
    private String fssj;

    /**
     * 内控处理状态
     */
    private String nkclzt;

    /**
     * 内控处理状态
     */
    @ExcelSetting(colTitleName = "内控处理状态")
    private String nkclztStr;

    /**
     * 内控处理人员
     */
    @ExcelSetting(colTitleName = "内控处理人员")
    private String nkclry;

    /**
     * 内控处理说明
     */
    @ExcelSetting(colTitleName = "内控处理说明")
    private String nkclsm;

    /**
     * 内控处理时间
     */
    @ExcelSetting(colTitleName = "内控处理时间")
    private String nkclsj;

    /**
     * 数据同步时间
     */
    @ExcelSetting(colTitleName = "数据同步时间")
    private String sjtbsj;

    /**
     * 唯一标识
     */
    private String uuid;

    /**
     * 内控指标编号
     */
    private String nkzbbh;

    public String getNkzblb() {
        return nkzblb;
    }

    public void setNkzblb(String nkzblb) {
        this.nkzblb = nkzblb;
    }

    public String getNkzbmc() {
        return nkzbmc;
    }

    public void setNkzbmc(String nkzbmc) {
        this.nkzbmc = nkzbmc;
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

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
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

    public String getNkclztStr() {
        return nkclztStr;
    }

    public void setNkclztStr(String nkclztStr) {
        this.nkclztStr = nkclztStr;
    }

    public String getNkclry() {
        return nkclry;
    }

    public void setNkclry(String nkclry) {
        this.nkclry = nkclry;
    }

    public String getNkclsm() {
        return nkclsm;
    }

    public void setNkclsm(String nkclsm) {
        this.nkclsm = nkclsm;
    }

    public String getNkclsj() {
        return nkclsj;
    }

    public void setNkclsj(String nkclsj) {
        this.nkclsj = nkclsj;
    }

    public String getSjtbsj() {
        return sjtbsj;
    }

    public void setSjtbsj(String sjtbsj) {
        this.sjtbsj = sjtbsj;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getNkzbbh() {
        return nkzbbh;
    }

    public void setNkzbbh(String nkzbbh) {
        this.nkzbbh = nkzbbh;
    }
}
