package com.tl.bjts.swgl.glfw.model.vo.extra;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.BigDecimalFormat;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * 描述:退税指标测算上报状态vo
 * 作者 likun
 * 时间 2020-06-04 14:16
 */
public class TszbcsSbztVO {
    @Dict("tszbcx_sbbz")
    @ExcelSetting(colTitleName = "上报状态",isFirst=true)
    private String sbbz;
    @ExcelSetting(colTitleName = "社会信用代码")
    private String shxydm;
    @ExcelSetting(colTitleName = "企业名称")
    private String  nsrmc;
    @Dict("zdbz_qy")
    @ExcelSetting(colTitleName = "企业重点标志")
    private String zdbz;
//    @Dict("qylx_dm")
//    @ExcelSetting(colTitleName = "企业类型")
    private String  qylx;
    @Dict("js_mode")
    @ExcelSetting(colTitleName = "退税计算方法")
    private String  tsjsfs_dm;
    @Dict("djzclx")
    @ExcelSetting(colTitleName = "经济类型")
    private String  jjlx;
    @ExcelSetting(colTitleName = "去年出口规模")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal sndckgm;

    @ExcelSetting(colTitleName = "去年申报出口额")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal sndsbcke;

    @ExcelSetting(colTitleName = "主要出口国别")
    private String zymyg;
    @ExcelSetting(colTitleName = "主要商品代码")
    private String zyspmc;
    @ExcelSetting(colTitleName = "办税人名称")
    private String bsrmc;
    @ExcelSetting(colTitleName = "办税人电话")
    private String bsrdh;
    @ExcelSetting(colTitleName = "企业联系电话",isLast = true)
    private String nsrdh;



    public String getSbbz() {
        return sbbz;
    }

    public void setSbbz(String sbbz) {
        this.sbbz = sbbz;
    }

    public String getShxydm() {
        return shxydm;
    }

    public void setShxydm(String shxydm) {
        this.shxydm = shxydm;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getQylx() {
        return qylx;
    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public String getJjlx() {
        return jjlx;
    }

    public void setJjlx(String jjlx) {
        this.jjlx = jjlx;
    }

    public BigDecimal getSndckgm() {
        return sndckgm;
    }

    public void setSndckgm(BigDecimal sndckgm) {
        this.sndckgm = sndckgm;
    }

    public BigDecimal getSndsbcke() {
        return sndsbcke;
    }

    public void setSndsbcke(BigDecimal sndsbcke) {
        this.sndsbcke = sndsbcke;
    }

    public String getZymyg() {
        return zymyg;
    }

    public void setZymyg(String zymyg) {
        this.zymyg = zymyg;
    }

    public String getZyspmc() {
        return zyspmc;
    }

    public void setZyspmc(String zyspmc) {
        this.zyspmc = zyspmc;
    }

    public String getBsrmc() {
        return bsrmc;
    }

    public void setBsrmc(String bsrmc) {
        this.bsrmc = bsrmc;
    }

    public String getBsrdh() {
        return bsrdh;
    }

    public void setBsrdh(String bsrdh) {
        this.bsrdh = bsrdh;
    }

    public String getNsrdh() {
        return nsrdh;
    }

    public void setNsrdh(String nsrdh) {
        this.nsrdh = nsrdh;
    }

    public String getZdbz() {
        return zdbz;
    }

    public void setZdbz(String zdbz) {
        this.zdbz = zdbz;
    }

    public String getTsjsfs_dm() {
        return tsjsfs_dm;
    }

    public void setTsjsfs_dm(String tsjsfs_dm) {
        this.tsjsfs_dm = tsjsfs_dm;
    }
}
