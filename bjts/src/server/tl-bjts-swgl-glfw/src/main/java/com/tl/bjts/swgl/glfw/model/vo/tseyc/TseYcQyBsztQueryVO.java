package com.tl.bjts.swgl.glfw.model.vo.tseyc;

import com.tl.common.ext.annotation.ExcelSetting;

/**
 * @Author whg
 * @create 2024/5/11 10:47
 * @description：
 */
public class TseYcQyBsztQueryVO {

    /**
     * 税务机关代码
     */
    private String swjgDm;

    /**
     * 税务机关名称
     */
    @ExcelSetting(colTitleName = "税务机关名称",isFirst=true)
    private String swjgMc;

    /**
     * 统计年月
     */
    @ExcelSetting(colTitleName = "统计年月")
    private String tjny;

    /**
     * 上报状态
     */
    @ExcelSetting(colTitleName = "上报状态")
    private String sbbz;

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
     * 办税人名称
     */
    @ExcelSetting(colTitleName = "办税人名称")
    private String bsrMc;

    /**
     * 办税人电话
     */
    @ExcelSetting(colTitleName = "办税人电话")
    private String bsrDh;

    /**
     * 企业联系方式
     */
    @ExcelSetting(colTitleName = "企业联系方式")
    private String nsrdh;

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

    public String getSbbz() {
        return sbbz;
    }

    public void setSbbz(String sbbz) {
        this.sbbz = sbbz;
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

    public String getBsrMc() {
        return bsrMc;
    }

    public void setBsrMc(String bsrMc) {
        this.bsrMc = bsrMc;
    }

    public String getBsrDh() {
        return bsrDh;
    }

    public void setBsrDh(String bsrDh) {
        this.bsrDh = bsrDh;
    }

    public String getNsrdh() {
        return nsrdh;
    }

    public void setNsrdh(String nsrdh) {
        this.nsrdh = nsrdh;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
