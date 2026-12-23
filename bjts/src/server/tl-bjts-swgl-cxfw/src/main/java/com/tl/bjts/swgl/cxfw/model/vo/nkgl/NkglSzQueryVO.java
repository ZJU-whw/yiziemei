package com.tl.bjts.swgl.cxfw.model.vo.nkgl;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2024/3/29 9:27
 * @description：
 */
public class NkglSzQueryVO {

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
     * 流程税务事项代码
     */
    @ExcelSetting(colTitleName = "流程税务事项代码")
    private String lcswsxDm;

    /**
     * 流程实例ID
     */
    @ExcelSetting(colTitleName = "流程实例ID")
    private String lcslid;

    /**
     * 触发时间
     */
    @ExcelSetting(colTitleName = "触发时间")
    private String cfsj;

    /**
     * 触发人员
     */
    @ExcelSetting(colTitleName = "触发人员")
    private String cfry;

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
     * 后续操作说明
     */
    @ExcelSetting(colTitleName = "后续操作说明")
    private String hxczsm;

    /**
     * 处理动作
     */
    @ExcelSetting(colTitleName = "处理动作")
    private String cldz;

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

    public String getLcswsxDm() {
        return lcswsxDm;
    }

    public void setLcswsxDm(String lcswsxDm) {
        this.lcswsxDm = lcswsxDm;
    }

    public String getLcslid() {
        return lcslid;
    }

    public void setLcslid(String lcslid) {
        this.lcslid = lcslid;
    }

    public String getCfsj() {
        return cfsj;
    }

    public void setCfsj(String cfsj) {
        this.cfsj = cfsj;
    }

    public String getCfry() {
        return cfry;
    }

    public void setCfry(String cfry) {
        this.cfry = cfry;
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

    public String getHxczsm() {
        return hxczsm;
    }

    public void setHxczsm(String hxczsm) {
        this.hxczsm = hxczsm;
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

    public String getCldz() {
        return cldz;
    }

    public void setCldz(String cldz) {
        this.cldz = cldz;
    }
}
