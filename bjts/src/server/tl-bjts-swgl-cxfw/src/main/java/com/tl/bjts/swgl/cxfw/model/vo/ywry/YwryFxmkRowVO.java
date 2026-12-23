package com.tl.bjts.swgl.cxfw.model.vo.ywry;

import com.tl.bjts.swgl.general.annotation.Dict;

/**
 * 说明：风险名库记录行出参
 * 说明：菜单三「档案详情-tab2 风险名库记录」与菜单四「风险名库」明细子表共用同一行结构
 * 说明：日期在 SQL 层以 TO_CHAR 归一为字符串，出参保持 String
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class YwryFxmkRowVO {

    /**
     * 风险记录ID（菜单四修改/撤销时回传）
     */
    private String fxmkid;

    /**
     * 证件号码
     */
    private String zjhm;

    /**
     * 业务员姓名
     */
    private String ywyxm;

    /**
     * 风险类型（已翻译，字典 YWY_FXLX）
     */
    private String fxlx;

    @Dict("YWY_FXLX")
    private String fxlxMc;

    /**
     * 风险情况描述
     */
    private String fxms;

    /**
     * 备案企业纳税人识别号（录入时选定的单一企业）
     */
    private String baqybs;

    /**
     * 备案企业名称（名库表 NSRMC 冗余列直读）
     */
    private String qymc;

    /**
     * 企业关联类型（字典 YWY_QYGLLX：1三员关联 2一般关联）
     * 说明：按 BAQYBS 税号等值取自该户备案记录
     */
    @Dict("YWY_QYGLLX")
    private String qygllx;

    /**
     * 录入机关代码（录入人所属主管退税机关）
     */
    private String swjgdm;

    /**
     * 企业税务机关代码
     */
    private String qyswjgdm;

    /**
     * 录入机关名称
     */
    private String swjgmc;

    /**
     * 标注期限起（生效日期）yyyy-MM-dd
     */
    private String fxksrq;

    /**
     * 标注期限止（失效日期）yyyy-MM-dd
     */
    private String fxjsrq;

    /**
     * 标注期限（月）
     */
    private Integer bzqx;

    /**
     * 有效状态（已翻译，字典 YWY_YXZT）
     */
    @Dict("YWY_YXZT")
    private String fxzt;

    @Dict("YWY_ZJLX")
    private String zjlx;

    /**
     * 录入人
     */
    private String lrr;

    /**
     * 录入时间 yyyy-MM-dd HH:mm:ss
     */
    private String lrsj;

    /**
     * 解除/撤销原因
     */
    private String jcyy;

    public String getQyswjgdm() {
        return this.qyswjgdm;

    }

    public void setQyswjgdm(String qyswjgdm) {
        this.qyswjgdm = qyswjgdm;
    }

    public String getFxlxMc() {
        return this.fxlxMc;

    }

    public void setFxlxMc(String fxlxMc) {
        this.fxlxMc = fxlxMc;
    }

    public String getZjlx() {
        return this.zjlx;

    }

    public void setZjlx(String zjlx) {
        this.zjlx = zjlx;
    }

    public String getFxmkid() {
        return fxmkid;
    }

    public void setFxmkid(String fxmkid) {
        this.fxmkid = fxmkid;
    }

    public String getZjhm() {
        return zjhm;
    }

    public void setZjhm(String zjhm) {
        this.zjhm = zjhm;
    }

    public String getYwyxm() {
        return ywyxm;
    }

    public void setYwyxm(String ywyxm) {
        this.ywyxm = ywyxm;
    }

    public String getFxlx() {
        return fxlx;
    }

    public void setFxlx(String fxlx) {
        this.fxlx = fxlx;
    }

    public String getFxms() {
        return fxms;
    }

    public void setFxms(String fxms) {
        this.fxms = fxms;
    }

    public String getBaqybs() {
        return baqybs;
    }

    public void setBaqybs(String baqybs) {
        this.baqybs = baqybs;
    }

    public String getQymc() {
        return qymc;
    }

    public void setQymc(String qymc) {
        this.qymc = qymc;
    }

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public String getFxksrq() {
        return fxksrq;
    }

    public void setFxksrq(String fxksrq) {
        this.fxksrq = fxksrq;
    }

    public String getFxjsrq() {
        return fxjsrq;
    }

    public void setFxjsrq(String fxjsrq) {
        this.fxjsrq = fxjsrq;
    }

    public Integer getBzqx() {
        return bzqx;
    }

    public void setBzqx(Integer bzqx) {
        this.bzqx = bzqx;
    }

    public String getFxzt() {
        return fxzt;
    }

    public void setFxzt(String fxzt) {
        this.fxzt = fxzt;
    }

    public String getLrr() {
        return lrr;
    }

    public void setLrr(String lrr) {
        this.lrr = lrr;
    }

    public String getLrsj() {
        return lrsj;
    }

    public void setLrsj(String lrsj) {
        this.lrsj = lrsj;
    }

    public String getJcyy() {
        return jcyy;
    }

    public void setJcyy(String jcyy) {
        this.jcyy = jcyy;
    }

    public String getQygllx() {
        return qygllx;
    }

    public void setQygllx(String qygllx) {
        this.qygllx = qygllx;
    }
}
