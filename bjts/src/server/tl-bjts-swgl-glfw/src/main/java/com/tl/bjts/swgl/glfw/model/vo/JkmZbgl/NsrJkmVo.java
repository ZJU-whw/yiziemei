package com.tl.bjts.swgl.glfw.model.vo.JkmZbgl;

import com.tl.common.ext.annotation.ExcelSetting;

import java.util.Date;

/**
 * @author: Mamf
 * @date: 2022/6/10
 * @description
 */
public class NsrJkmVo {

    private String djxh;

    @ExcelSetting(colTitleName = "企业海关代码",isFirst=true)
    private String qyhgdm;

    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh;

    @ExcelSetting(colTitleName = "企业名称")
    private String nsrmc;

    @ExcelSetting(colTitleName = "健康码")
    private String jkmMc;

    @ExcelSetting(colTitleName = "综合分数")
    private String scoreZh;

    @ExcelSetting(colTitleName = "信用")
    private String score10;

    @ExcelSetting(colTitleName = "申报")
    private String score20;

    @ExcelSetting(colTitleName = "出口")
    private String score30;

    @ExcelSetting(colTitleName = "发票")
    private String score40;

    @ExcelSetting(colTitleName = "财务")
    private String score50;

    @ExcelSetting(colTitleName = "其他")
    private String score60;

    @ExcelSetting(colTitleName = "企业类型")
    private String ckqylx;

    @ExcelSetting(colTitleName = "管理等级")
    private String glcd;

    @ExcelSetting(colTitleName = "登记注册类型")
    private String djzclx;

    @ExcelSetting(colTitleName = "行业类型")
    private String hy;

    @ExcelSetting(colTitleName = "税务机关")
    private String swjgMc;

    @ExcelSetting(colTitleName = "更新时间")
    private String uptime;

    private String color10;

    private String color20;

    private String color30;

    private String color40;

    private String color50;

    private String color60;

    private String colorZh;

    public String getSwjgMc() {
        return this.swjgMc;

    }

    public void setSwjgMc(String swjgMc) {
        this.swjgMc = swjgMc;
    }

    public String getDjxh() {
        return this.djxh;

    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getScore10() {
        return this.score10;

    }

    public void setScore10(String score10) {
        this.score10 = score10;
    }

    public String getScore20() {
        return this.score20;

    }

    public void setScore20(String score20) {
        this.score20 = score20;
    }

    public String getScore30() {
        return this.score30;

    }

    public void setScore30(String score30) {
        this.score30 = score30;
    }

    public String getScore40() {
        return this.score40;

    }

    public void setScore40(String score40) {
        this.score40 = score40;
    }

    public String getScore50() {
        return this.score50;

    }

    public void setScore50(String score50) {
        this.score50 = score50;
    }

    public String getScore60() {
        return this.score60;

    }

    public void setScore60(String score60) {
        this.score60 = score60;
    }

    public String getScoreZh() {
        return this.scoreZh;

    }

    public void setScoreZh(String scoreZh) {
        this.scoreZh = scoreZh;
    }

    public String getUptime() {
        return uptime;
    }

    public void setUptime(String uptime) {
        this.uptime = uptime;
    }

    public String getQyhgdm() {
        return this.qyhgdm;

    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getNsrsbh() {
        return this.nsrsbh;

    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getNsrmc() {
        return this.nsrmc;

    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getJkmMc() {
        return this.jkmMc;

    }

    public void setJkmMc(String jkmMc) {
        this.jkmMc = jkmMc;
    }

    public String getCkqylx() {
        return this.ckqylx;

    }

    public void setCkqylx(String ckqylx) {
        this.ckqylx = ckqylx;
    }

    public String getDjzclx() {
        return this.djzclx;

    }

    public void setDjzclx(String djzclx) {
        this.djzclx = djzclx;
    }

    public String getHy() {
        return this.hy;

    }

    public void setHy(String hy) {
        this.hy = hy;
    }

    public String getGlcd() {
        return this.glcd;

    }

    public void setGlcd(String glcd) {
        this.glcd = glcd;
    }

    public String getColor10() {
        return color10;
    }

    public void setColor10(String color10) {
        this.color10 = color10;
    }

    public String getColor20() {
        return color20;
    }

    public void setColor20(String color20) {
        this.color20 = color20;
    }

    public String getColor30() {
        return color30;
    }

    public void setColor30(String color30) {
        this.color30 = color30;
    }

    public String getColor40() {
        return color40;
    }

    public void setColor40(String color40) {
        this.color40 = color40;
    }

    public String getColor50() {
        return color50;
    }

    public void setColor50(String color50) {
        this.color50 = color50;
    }

    public String getColor60() {
        return color60;
    }

    public void setColor60(String color60) {
        this.color60 = color60;
    }

    public String getColorZh() {
        return colorZh;
    }

    public void setColorZh(String colorZh) {
        this.colorZh = colorZh;
    }
}
