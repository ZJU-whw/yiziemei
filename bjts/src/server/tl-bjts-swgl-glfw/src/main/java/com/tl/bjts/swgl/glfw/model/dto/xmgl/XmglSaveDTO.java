package com.tl.bjts.swgl.glfw.model.dto.xmgl;

import com.tl.common.ext.annotation.NotEmpty;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * @author: whg
 * @date: 2022/8/1
 * @description 项目保存入参
 */
public class XmglSaveDTO implements Serializable {

    /**
     * 操作类型：0-不启动，1-启动
     */
    @NotEmpty(msg = "操作类型不能为空")
    private String action;

    /**
     * 主键（修改必填）
     */
    private BigDecimal id;

    /**
     * 项目名称
     */
    @NotEmpty(msg = "项目名称不能为空")
    private String xmmc;

    /**
     * 备注说明
     */
    private String note;

    /**
     * 退税计算方式：1-生产，2-外贸
     */
    @NotEmpty(msg = "退税计算方式不能为空")
    private String tsjsfsDm;

    /**
     * 	(约束)税务机关代码，以逗号分隔
     */
    private String swjg;

    /**
     * (约束)税务机关名称，以逗号分隔
     */
    private String swjgMc;

    /**
     * 样本企业
     */
    private List<String> ybqy;

    /**
     * 分类管理等级
     */
    private String flglcd;

    /**
     * 分类管理等级名称
     */
    private String flglcdStr;

    /**
     * 登记注册类型
     */
    private String djzclx;

    /**
     * 登记注册类型名称
     */
    private String djzclxStr;

    /**
     * 行业代码
     */
    private String hy;

    /**
     * 行业名称
     */
    private String hyStr;

    /**
     * 纳税人状态
     */
    private String nsrzt;

    /**
     * 纳税人状态名称
     */
    private String nsrztStr;

    /**
     * 出口规模
     */
    private String ckgm;

    /**
     * 出口规模名称
     */
    private String ckgmStr;


    private static final long serialVersionUID = 1L;

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getXmmc() {
        return xmmc;
    }

    public void setXmmc(String xmmc) {
        this.xmmc = xmmc;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getTsjsfsDm() {
        return tsjsfsDm;
    }

    public void setTsjsfsDm(String tsjsfsDm) {
        this.tsjsfsDm = tsjsfsDm;
    }

    public String getSwjg() {
        return swjg;
    }

    public void setSwjg(String swjg) {
        this.swjg = swjg;
    }

    public String getSwjgMc() {
        return swjgMc;
    }

    public void setSwjgMc(String swjgMc) {
        this.swjgMc = swjgMc;
    }

    public List<String> getYbqy() {
        return ybqy;
    }

    public void setYbqy(List<String> ybqy) {
        this.ybqy = ybqy;
    }

    public String getFlglcd() {
        return flglcd;
    }

    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd;
    }

    public String getFlglcdStr() {
        return flglcdStr;
    }

    public void setFlglcdStr(String flglcdStr) {
        this.flglcdStr = flglcdStr;
    }

    public String getDjzclx() {
        return djzclx;
    }

    public void setDjzclx(String djzclx) {
        this.djzclx = djzclx;
    }

    public String getDjzclxStr() {
        return djzclxStr;
    }

    public void setDjzclxStr(String djzclxStr) {
        this.djzclxStr = djzclxStr;
    }

    public String getHy() {
        return hy;
    }

    public void setHy(String hy) {
        this.hy = hy;
    }

    public String getHyStr() {
        return hyStr;
    }

    public void setHyStr(String hyStr) {
        this.hyStr = hyStr;
    }

    public String getNsrzt() {
        return nsrzt;
    }

    public void setNsrzt(String nsrzt) {
        this.nsrzt = nsrzt;
    }

    public String getNsrztStr() {
        return nsrztStr;
    }

    public void setNsrztStr(String nsrztStr) {
        this.nsrztStr = nsrztStr;
    }

    public String getCkgm() {
        return ckgm;
    }

    public void setCkgm(String ckgm) {
        this.ckgm = ckgm;
    }

    public String getCkgmStr() {
        return ckgmStr;
    }

    public void setCkgmStr(String ckgmStr) {
        this.ckgmStr = ckgmStr;
    }
}
