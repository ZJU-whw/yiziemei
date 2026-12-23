package com.tl.bjts.swgl.glfw.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-13
 * 描述：
 */
public class YwybaVO {

    private Long id;
    @ExcelSetting(colTitleName = "企业海关代码", isFirst = true,nextColName = "nsrsbh")
    private String qyhgdm;
    @ExcelSetting(colTitleName = "企业海关代码", nextColName = "nsrmc")
    private String nsrsbh;
    @ExcelSetting(colTitleName = "企业名称", nextColName = "swjg_dm")
    private String nsrmc;
    @ExcelSetting(colTitleName = "备案年度", nextColName = "qylx")
    private String year;
    @ExcelSetting(colTitleName = "企业类型", nextColName = "gllb")
    @Dict("qylx_dm")
    private String qylx;
    @ExcelSetting(colTitleName = "管理类别", nextColName = "swjgmc")
    @Dict("flglcd")
    private String gllb;
    @ExcelSetting(colTitleName = "税务机关名称", nextColName = "ywyxm")
    private String swjgmc;
    @ExcelSetting(colTitleName = "业务员姓名", nextColName = "sex")
    private String ywyxm;
    @ExcelSetting(colTitleName = "性别", nextColName = "sfzh")
    @Dict("sex")
    private String sex;
    @ExcelSetting(colTitleName = "身份证号码", nextColName = "gzrqq")
    private String sfzh;
    @ExcelSetting(colTitleName = "工作日期起", nextColName = "gzrqz")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date gzrqq;
    @ExcelSetting(colTitleName = "工作日期止", nextColName = "sfqdldht")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date gzrqz;
    @ExcelSetting(colTitleName = "是否签订劳动合同", nextColName = "sfdjbx")
    @Dict("sf_str")
    private String sfqdldht;
    @ExcelSetting(colTitleName = "是否代缴保险", nextColName = "sncke")
    @Dict("sf_str")
    private String sfdjbx;
    @ExcelSetting(colTitleName = "上年出口额", nextColName = "bncke")
    private BigDecimal sncke;
    @ExcelSetting(colTitleName = "本年出口额", nextColName = "tbzf")
    private BigDecimal bncke;
    @ExcelSetting(colTitleName = "同比增幅", nextColName = "snzycksp")
    private BigDecimal tbzf;
    @ExcelSetting(colTitleName = "上年主出口商品", nextColName = "snzyckg")
    private String snzycksp;
    @ExcelSetting(colTitleName = "上年主要出口国", nextColName = "snzyghd")
    private String snzyckg;
    @ExcelSetting(colTitleName = "上年主要购货地", nextColName = "qyhs")
    private String snzyghd;
    @ExcelSetting(colTitleName = "涉及企业户数", nextColName = "sfsxgk")
    private String qyhs;
    @Dict("sf_str")
    @ExcelSetting(colTitleName = "是否涉嫌挂靠",isLast = true)
    private String sfsxgk;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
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

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public String getYwyxm() {
        return ywyxm;
    }

    public void setYwyxm(String ywyxm) {
        this.ywyxm = ywyxm;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getSfzh() {
        return sfzh;
    }

    public void setSfzh(String sfzh) {
        this.sfzh = sfzh;
    }

    public Date getGzrqq() {
        return gzrqq;
    }

    public void setGzrqq(Date gzrqq) {
        this.gzrqq = gzrqq;
    }

    public Date getGzrqz() {
        return gzrqz;
    }

    public void setGzrqz(Date gzrqz) {
        this.gzrqz = gzrqz;
    }

    public String getSfqdldht() {
        return sfqdldht;
    }

    public void setSfqdldht(String sfqdldht) {
        this.sfqdldht = sfqdldht;
    }

    public String getSfdjbx() {
        return sfdjbx;
    }

    public void setSfdjbx(String sfdjbx) {
        this.sfdjbx = sfdjbx;
    }

    public BigDecimal getSncke() {
        return sncke;
    }

    public void setSncke(BigDecimal sncke) {
        this.sncke = sncke;
    }

    public BigDecimal getBncke() {
        return bncke;
    }

    public void setBncke(BigDecimal bncke) {
        this.bncke = bncke;
    }

    public BigDecimal getTbzf() {
        return tbzf;
    }

    public void setTbzf(BigDecimal tbzf) {
        this.tbzf = tbzf;
    }

    public String getSnzycksp() {
        return snzycksp;
    }

    public void setSnzycksp(String snzycksp) {
        this.snzycksp = snzycksp;
    }

    public String getSnzyckg() {
        return snzyckg;
    }

    public void setSnzyckg(String snzyckg) {
        this.snzyckg = snzyckg;
    }

    public String getSnzyghd() {
        return snzyghd;
    }

    public void setSnzyghd(String snzyghd) {
        this.snzyghd = snzyghd;
    }

    public String getQyhs() {
        return qyhs;
    }

    public void setQyhs(String qyhs) {
        this.qyhs = qyhs;
    }

    public String getSfsxgk() {
        return sfsxgk;
    }

    public void setSfsxgk(String sfsxgk) {
        this.sfsxgk = sfsxgk;
    }

    public String getQylx() {
        return qylx;
    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public String getGllb() {
        return gllb;
    }

    public void setGllb(String gllb) {
        this.gllb = gllb;
    }
}
