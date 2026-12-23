package com.tl.bjts.swgl.cxfw.model.vo.ywry;

import com.tl.bjts.swgl.general.annotation.Dict;

/**
 * 说明：档案信息库 —— 详情页头部出参（公共信息区 + 统计框，平铺返回）
 * 说明：与档案列表同源（TL_TSSH.YWRY_DA，全省归并口径，不做辖区过滤）
 * 说明：三个标签页数据各自独立取数（备案信息 / 风险名库记录 / 业务员统计），不在本对象内聚合
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class YwryArchiveDetailVO {

    /**
     * 证件号码，全省唯一归并键
     */
    private String zjhm;

    /**
     * 业务员姓名
     */
    private String ywyxm;

    /**
     * 证件类型（已翻译）
     */
    @Dict("YWY_ZJLX")
    private String zjlx;

    /**
     * 是否跨地市备案（已翻译：是／否）
     */
    @Dict("YWY_SF")
    private String sfkcs;

    /**
     * 最早工作日期起 yyyy-MM-dd
     */
    private String zugzksj;

    /**
     * 首笔业务日期 yyyy-MM-dd
     */
    private String sbywsj;

    /**
     * 最近业务日期 yyyy-MM-dd，一期无业务数据源，返回空字符串
     */
    private String zjywsj;

    /**
     * 评定级别，一期为预留字段，返回空字符串
     */
    private String pjjb;

    /**
     * 关联企业计数：该业务员全省备案过的企业户数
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
     * 风险名库计数（仅统计有效记录）
     */
    private Integer fxmksl;

    /**
     * 首次备案时间 yyyy-MM-dd HH:mm:ss
     */
    private String sfbasj;

    /**
     * 最近变更时间 yyyy-MM-dd HH:mm:ss
     */
    private String zjbgSj;

    /**
     * 统计更新时间 yyyy-MM-dd HH:mm:ss
     */
    private String tjgxsj;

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

    public String getSfkcs() {
        return sfkcs;
    }

    public void setSfkcs(String sfkcs) {
        this.sfkcs = sfkcs;
    }

    public String getZugzksj() {
        return zugzksj;
    }

    public void setZugzksj(String zugzksj) {
        this.zugzksj = zugzksj;
    }

    public String getSbywsj() {
        return sbywsj;
    }

    public void setSbywsj(String sbywsj) {
        this.sbywsj = sbywsj;
    }

    public String getZjywsj() {
        return zjywsj;
    }

    public void setZjywsj(String zjywsj) {
        this.zjywsj = zjywsj;
    }

    public String getPjjb() {
        return pjjb;
    }

    public void setPjjb(String pjjb) {
        this.pjjb = pjjb;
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

    public String getSfbasj() {
        return sfbasj;
    }

    public void setSfbasj(String sfbasj) {
        this.sfbasj = sfbasj;
    }

    public String getZjbgSj() {
        return zjbgSj;
    }

    public void setZjbgSj(String zjbgSj) {
        this.zjbgSj = zjbgSj;
    }

    public String getTjgxsj() {
        return tjgxsj;
    }

    public void setTjgxsj(String tjgxsj) {
        this.tjgxsj = tjgxsj;
    }
}
