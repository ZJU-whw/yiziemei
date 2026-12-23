package com.tl.bjts.swgl.glfw.model.vo.tseyc;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2024/5/11 15:14
 * @description：
 */
public class TseYcQyBsjgQueryVO {

    /**
     * 税务机关代码
     */
    private String swjgDm;

    /**
     * 统计年月
     */
    @ExcelSetting(colTitleName = "统计年月",isFirst=true)
    private String tjny;

    /**
     * 税务机关名称
     */
    @ExcelSetting(colTitleName = "税务机关名称")
    private String swjgMc;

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
     * 退税计算方式
     */
    @ExcelSetting(colTitleName = "退税计算方式")
    private String tsjsfs;

    /**
     * 重点企业
     */
    @ExcelSetting(colTitleName = "重点企业")
    private String zdbz;

    /**
     * 预测出口额
     */
    //@ExcelSetting(colTitleName = "预测出口额")
    private BigDecimal ycCke;

    /**
     * 预测退税额
     */
    @ExcelSetting(colTitleName = "预测退税额")
    private BigDecimal ycTse;

    /**
     * 实际退税额
     */
    @ExcelSetting(colTitleName = "实际退税额")
    private BigDecimal sjTse;

    /**
     * 退税误差额
     */
    @ExcelSetting(colTitleName = "退税误差额")
    private BigDecimal tsWce;

    /**
     * 退税误差率
     */
    @ExcelSetting(colTitleName = "退税误差率")
    private BigDecimal tsWclv;

    /**
     * 预测免抵额
     */
    @ExcelSetting(colTitleName = "预测免抵额")
    private BigDecimal ycMde;

    /**
     * 实际免抵额
     */
    @ExcelSetting(colTitleName = "实际免抵额")
    private BigDecimal sjMde;

    /**
     * 统计标志
     */
    @ExcelSetting(colTitleName = "统计标志")
    private String tjbz;

    /**
     * 统计时间
     */
    @ExcelSetting(colTitleName = "统计时间")
    private String tjsj;

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getSwjgMc() {
        return swjgMc;
    }

    public void setSwjgMc(String swjgMc) {
        this.swjgMc = swjgMc;
    }

    public String getTjny() {
        return tjny;
    }

    public void setTjny(String tjny) {
        this.tjny = tjny;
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

    public String getTsjsfs() {
        return tsjsfs;
    }

    public void setTsjsfs(String tsjsfs) {
        this.tsjsfs = tsjsfs;
    }

    public String getZdbz() {
        return zdbz;
    }

    public void setZdbz(String zdbz) {
        this.zdbz = zdbz;
    }

    public BigDecimal getYcCke() {
        return ycCke;
    }

    public void setYcCke(BigDecimal ycCke) {
        this.ycCke = ycCke;
    }

    public BigDecimal getYcTse() {
        return ycTse;
    }

    public void setYcTse(BigDecimal ycTse) {
        this.ycTse = ycTse;
    }

    public BigDecimal getYcMde() {
        return ycMde;
    }

    public void setYcMde(BigDecimal ycMde) {
        this.ycMde = ycMde;
    }

    public BigDecimal getSjTse() {
        return sjTse;
    }

    public void setSjTse(BigDecimal sjTse) {
        this.sjTse = sjTse;
    }

    public BigDecimal getSjMde() {
        return sjMde;
    }

    public void setSjMde(BigDecimal sjMde) {
        this.sjMde = sjMde;
    }

    public BigDecimal getTsWce() {
        return tsWce;
    }

    public void setTsWce(BigDecimal tsWce) {
        this.tsWce = tsWce;
    }

    public BigDecimal getTsWclv() {
        return tsWclv;
    }

    public void setTsWclv(BigDecimal tsWclv) {
        this.tsWclv = tsWclv;
    }

    public String getTjbz() {
        return tjbz;
    }

    public void setTjbz(String tjbz) {
        this.tjbz = tjbz;
    }

    public String getTjsj() {
        return tjsj;
    }

    public void setTjsj(String tjsj) {
        this.tjsj = tjsj;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
