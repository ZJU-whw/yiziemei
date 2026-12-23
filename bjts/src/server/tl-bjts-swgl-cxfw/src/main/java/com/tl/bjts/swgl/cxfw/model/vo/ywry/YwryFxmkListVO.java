package com.tl.bjts.swgl.cxfw.model.vo.ywry;

import java.util.List;

import com.tl.bjts.swgl.general.annotation.Dict;

/**
 * 说明：风险名库（税务端第四个菜单）列表行 VO
 * 说明：按证件号码归并，一人一行；details 为该业务员名下全部名库记录（含异地录入），供前端展开
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class YwryFxmkListVO {

    /**
     * 证件号码，归并主键
     */
    private String zjhm;

    /**
     * 业务员姓名
     */
    private String ywyxm;

    /**
     * 证件类型（字典 YWY_ZJLX）
     */
    @Dict("YWY_ZJLX")
    private String zjlx;


    /**
     * 名库计数：当前有效风险记录条数（FXZT='1' 且未过期）
     */
    private Integer fxmksl;

    /**
     * 最近录入机关代码
     */
    private String latestSwjgdm;

    /**
     * 最近录入机关名称
     */
    private String latestSwjgmc;

    /**
     * 最近录入时间 yyyy-MM-dd HH:mm:ss
     */
    private String latestLrsj;

    /**
     * 展开明细：该证件号码名下全部名库记录（含全部有效状态、含异地录入）
     */
    private List<YwryFxmkRowVO> details;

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

    public Integer getFxmksl() {
        return fxmksl;
    }

    public void setFxmksl(Integer fxmksl) {
        this.fxmksl = fxmksl;
    }

    public String getLatestSwjgdm() {
        return latestSwjgdm;
    }

    public void setLatestSwjgdm(String latestSwjgdm) {
        this.latestSwjgdm = latestSwjgdm;
    }

    public String getLatestSwjgmc() {
        return latestSwjgmc;
    }

    public void setLatestSwjgmc(String latestSwjgmc) {
        this.latestSwjgmc = latestSwjgmc;
    }

    public String getLatestLrsj() {
        return latestLrsj;
    }

    public void setLatestLrsj(String latestLrsj) {
        this.latestLrsj = latestLrsj;
    }

    public List<YwryFxmkRowVO> getDetails() {
        return details;
    }

    public void setDetails(List<YwryFxmkRowVO> details) {
        this.details = details;
    }
}
