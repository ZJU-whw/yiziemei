package com.tl.bjts.swgl.glfw.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.util.Date;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-13
 * 描述：
 */
public class BlqyxxwhMxVO {



    private int id;
    private String hh;
    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh;
    @ExcelSetting(colTitleName = "企业海关代码")
    private String qyhgdm;
    @ExcelSetting(colTitleName = "纳税人名称")
    private String nsrmc;
    @Dict("sjlx")
    @ExcelSetting(colTitleName = "事件类型")
    private String sjlx;
    @ExcelSetting(colTitleName = "不良信息内容")
    private String blxxnr;
    @Dict("fxjb")
    @ExcelSetting(colTitleName = "风险级别")
    private String fxjb;
    @ExcelSetting(colTitleName = "风险描述")
    private String fxms;
    @ExcelSetting(colTitleName = "日期起")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date rqq;
    @ExcelSetting(colTitleName = "日期止")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date rqz;

    @ExcelSetting(colTitleName = "纳税人税务机关")
    private String nsrswjg;
    @ExcelSetting(colTitleName = "录入人")
    private String lrr;
    @ExcelSetting(colTitleName = "录入日期")
    private String lrrq;
    @ExcelSetting(colTitleName = "录入人税务机关")
    private String lrrswjg;

    private String bz;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getHh() {
        return hh;
    }

    public void setHh(String hh) {
        this.hh = hh;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getSjlx() {
        return sjlx;
    }

    public void setSjlx(String sjlx) {
        this.sjlx = sjlx;
    }

    public String getBlxxnr() {
        return blxxnr;
    }

    public void setBlxxnr(String blxxnr) {
        this.blxxnr = blxxnr;
    }

    public String getFxjb() {
        return fxjb;
    }

    public void setFxjb(String fxjb) {
        this.fxjb = fxjb;
    }

    public String getFxms() {
        return fxms;
    }

    public void setFxms(String fxms) {
        this.fxms = fxms;
    }

    public Date getRqq() {
        return rqq;
    }

    public void setRqq(Date rqq) {
        this.rqq = rqq;
    }

    public Date getRqz() {
        return rqz;
    }

    public void setRqz(Date rqz) {
        this.rqz = rqz;
    }

    public String getNsrswjg() {
        return nsrswjg;
    }

    public void setNsrswjg(String nsrswjg) {
        this.nsrswjg = nsrswjg;
    }

    public String getLrr() {
        return lrr;
    }

    public void setLrr(String lrr) {
        this.lrr = lrr;
    }

    public String getLrrq() {
        return lrrq;
    }

    public void setLrrq(String lrrq) {
        this.lrrq = lrrq;
    }

    public String getLrrswjg() {
        return lrrswjg;
    }

    public void setLrrswjg(String lrrswjg) {
        this.lrrswjg = lrrswjg;
    }

    public String getBz() {
        return bz;
    }

    public void setBz(String bz) {
        this.bz = bz;
    }
}
