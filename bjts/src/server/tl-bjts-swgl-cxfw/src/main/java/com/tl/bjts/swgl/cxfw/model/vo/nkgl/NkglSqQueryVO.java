package com.tl.bjts.swgl.cxfw.model.vo.nkgl;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2024/3/29 9:27
 * @description：
 */
public class NkglSqQueryVO {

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
     * 创建时间
     */
    @ExcelSetting(colTitleName = "创建时间")
    private String cjsj;

    /**
     * 更新时间
     */
    @ExcelSetting(colTitleName = "更新时间")
    private String gxsj;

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
     * 取消状态
     */
    private String qxzt;

    /**
     * 取消状态
     */
    @ExcelSetting(colTitleName = "取消状态")
    private String qxztStr;

    /**
     * 取消时间
     */
    @ExcelSetting(colTitleName = "取消时间")
    private String qxsj;

    /**
     * 取消人员
     */
    @ExcelSetting(colTitleName = "取消人员")
    private String qxry;

    /**
     * 取消原因说明
     */
    @ExcelSetting(colTitleName = "取消原因说明")
    private String qxyysm;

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

    public String getCjsj() {
        return cjsj;
    }

    public void setCjsj(String cjsj) {
        this.cjsj = cjsj;
    }

    public String getGxsj() {
        return gxsj;
    }

    public void setGxsj(String gxsj) {
        this.gxsj = gxsj;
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

    public String getQxzt() {
        return qxzt;
    }

    public void setQxzt(String qxzt) {
        this.qxzt = qxzt;
    }

    public String getQxztStr() {
        return qxztStr;
    }

    public void setQxztStr(String qxztStr) {
        this.qxztStr = qxztStr;
    }

    public String getQxsj() {
        return qxsj;
    }

    public void setQxsj(String qxsj) {
        this.qxsj = qxsj;
    }

    public String getQxry() {
        return qxry;
    }

    public void setQxry(String qxry) {
        this.qxry = qxry;
    }

    public String getQxyysm() {
        return qxyysm;
    }

    public void setQxyysm(String qxyysm) {
        this.qxyysm = qxyysm;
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
