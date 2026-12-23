package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/10/19 11:37
 * @description：
 */
public class TsgzSecESingleMxVO {

    /**
     * 内控业务关键字
     */
    private String uuid;

    /**
     * 内控指标类别
     */
    private String nkzblb;

    /**
     * 内控指标名称
     */
    private String nkzbmc;

    /**
     * 纳税人识别号
     */
    private String nsrsbh;

    /**
     * 纳税人名称
     */
    private String nsrmc;

    /**
     * 内控金额
     */
    private BigDecimal nkje;

    /**
     * 内控税额
     */
    private BigDecimal nkse;

    /**
     * 内控业务描述
     */
    private String nkywms;

    /**
     * 发生时间
     */
    private String fssj;

    /**
     * 数据同步时间
     */
    private String sjtbsj;

    /**
     * 内控处理状态
     */
    private String nkclzt;

    /**
     * 内控处理说明
     */
    private String nkclsm;

    /**
     * 内控处理人员
     */
    private String nkclry;

    /**
     * 内控处理时间
     */
    private String nkclsj;

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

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

    public String getSjtbsj() {
        return sjtbsj;
    }

    public void setSjtbsj(String sjtbsj) {
        this.sjtbsj = sjtbsj;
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

    public String getNkclry() {
        return nkclry;
    }

    public void setNkclry(String nkclry) {
        this.nkclry = nkclry;
    }

    public String getNkclsj() {
        return nkclsj;
    }

    public void setNkclsj(String nkclsj) {
        this.nkclsj = nkclsj;
    }
}
