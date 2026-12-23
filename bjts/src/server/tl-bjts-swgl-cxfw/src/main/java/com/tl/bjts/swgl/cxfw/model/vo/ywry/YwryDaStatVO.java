package com.tl.bjts.swgl.cxfw.model.vo.ywry;

import java.util.Date;

/**
 * 说明：业务员档案统计出参
 * 说明：三员关联口径为单向：以企业为主体，在关联企业信息表中存在同业务员其他备案企业
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class YwryDaStatVO {

    /**
     * 证件号码
     */
    private String zjhm;

    /**
     * 业务员姓名
     */
    private String ywyxm;

    /**
     * 证件类型
     */
    private String zjlx;

    /**
     * 关联企业总数
     */
    private Integer glqysl;

    /**
     * 三员关联户数
     */
    private Integer sygsl;

    /**
     * 一般关联户数
     */
    private Integer ybgsl;

    /**
     * 风险名库计数
     */
    private Integer fxmksl;

    /**
     * 最早工作日期起（该证件号码全部备案记录 GZRQKS 最小值）
     */
    private Date zugzksj;

    /**
     * 首次备案时间（该证件号码全部备案记录 BASJ 最小值）
     */
    private Date sfbasj;

    /**
     * 最近变更时间（该证件号码全部备案记录 BASJ 最大值）
     */
    private Date zjbgsj;

    /**
     * 首笔业务日期（该证件号码关联备案企业的出口报关单 CKRQ_1 最小值）
     */
    private Date sbywsj;

    /**
     * 最近业务日期（该证件号码关联备案企业的出口报关单 CKRQ_1 最大值）
     */
    private Date zjywsj;

    /**
     * 是否跨地市备案（1是 0否）：备案企业 SWJGDM 前5位出现多个即为 1
     */
    private String sfcds;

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

    public String getZjlx() {
        return zjlx;
    }

    public void setZjlx(String zjlx) {
        this.zjlx = zjlx;
    }

    public Integer getGlqysl() {
        return glqysl;
    }

    public void setGlqysl(Integer glqysl) {
        this.glqysl = glqysl;
    }

    public Integer getSygsl() {
        return sygsl;
    }

    public void setSygsl(Integer sygsl) {
        this.sygsl = sygsl;
    }

    public Integer getYbgsl() {
        return ybgsl;
    }

    public void setYbgsl(Integer ybgsl) {
        this.ybgsl = ybgsl;
    }

    public Integer getFxmksl() {
        return fxmksl;
    }

    public void setFxmksl(Integer fxmksl) {
        this.fxmksl = fxmksl;
    }

    public Date getZugzksj() {
        return zugzksj;
    }

    public void setZugzksj(Date zugzksj) {
        this.zugzksj = zugzksj;
    }

    public Date getSfbasj() {
        return sfbasj;
    }

    public void setSfbasj(Date sfbasj) {
        this.sfbasj = sfbasj;
    }

    public Date getZjbgsj() {
        return zjbgsj;
    }

    public void setZjbgsj(Date zjbgsj) {
        this.zjbgsj = zjbgsj;
    }

    public Date getSbywsj() {
        return sbywsj;
    }

    public void setSbywsj(Date sbywsj) {
        this.sbywsj = sbywsj;
    }

    public Date getZjywsj() {
        return zjywsj;
    }

    public void setZjywsj(Date zjywsj) {
        this.zjywsj = zjywsj;
    }

    public String getSfcds() {
        return sfcds;
    }

    public void setSfcds(String sfcds) {
        this.sfcds = sfcds;
    }
}
