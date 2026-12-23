package com.tl.bjts.swgl.cxfw.model.vo.fxgl;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.common.ext.annotation.ExcelSetting;

import java.util.Date;


/**
 * @description 函调统计明细
 * @author: Mamf
 * @date: 2024/7/19 17:57
 */
public class HdtjMxVo {

    private String fhxxbuuid;

    @ExcelSetting(colTitleName = "发函税务机关代码")
    private String fahdswjgDm; //发函税务机关代码

    @ExcelSetting(colTitleName = "税务机关名称")
    private String fahdswjgmc; //税务机关名称

    private String ghfdjxh;

    @ExcelSetting(colTitleName = "税号")
    private String ghqynsrsbh;  //税号

    @ExcelSetting(colTitleName = "名称")
    private String ghfqymc;     //名称

    @ExcelSetting(colTitleName = "供货方税务机关代码")
    private String ghfzgswjgDm; //供货方税务机关代码

    @ExcelSetting(colTitleName = "税务机关名称")
    private String ghfzgswjgmc; //税务机关名称

    private String ghfdjxh1;

    @ExcelSetting(colTitleName = "税号")
    private String ghqynsrsbh1; //税号

    @ExcelSetting(colTitleName = "名称")
    private String ghfqymc1;   //名称

    @ExcelSetting(colTitleName = "核实函编号")
    private String wsbh;  //核实函编号

    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "签发日期")
    private Date qfrq; //签发日期

    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "回函截止日期")
    private Date fuhjzrq; //回函截止日期

    @ExcelSetting(colTitleName = "发票份数")
    private String fpfs;  //发票份数

    @ExcelSetting(colTitleName = "金额合计")
    private String jehj;    //金额合计

    @ExcelSetting(colTitleName = "税额合计")
    private String sehj;  //税额合计

    @ExcelSetting(colTitleName = "发函原因")
    private String fahyy; //发函原因

    @ExcelSetting(colTitleName = "出口退税款")
    private String sjcktse;

    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "延期回函日期")
    private Date yqrq1;

    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "回函日期")
    private Date fuhrq;

    private String fhlxDm;

    @ExcelSetting(colTitleName = "回函类型")
    private String fhlxmc;

    @ExcelSetting(colTitleName = "回函处理信息")
    private String fhclrq;

    private String fhclyjDm;

    @ExcelSetting(colTitleName = "回函处理意见说明")
    private String fhclyjsm;


    public String getFhxxbuuid() {
        return this.fhxxbuuid;

    }

    public void setFhxxbuuid(String fhxxbuuid) {
        this.fhxxbuuid = fhxxbuuid;
    }

    public String getFahdswjgDm() {
        return this.fahdswjgDm;

    }

    public void setFahdswjgDm(String fahdswjgDm) {
        this.fahdswjgDm = fahdswjgDm;
    }

    public String getFahdswjgmc() {
        return this.fahdswjgmc;

    }

    public void setFahdswjgmc(String fahdswjgmc) {
        this.fahdswjgmc = fahdswjgmc;
    }

    public String getGhfdjxh() {
        return this.ghfdjxh;

    }

    public void setGhfdjxh(String ghfdjxh) {
        this.ghfdjxh = ghfdjxh;
    }

    public String getGhqynsrsbh() {
        return this.ghqynsrsbh;

    }

    public void setGhqynsrsbh(String ghqynsrsbh) {
        this.ghqynsrsbh = ghqynsrsbh;
    }

    public String getGhfqymc() {
        return this.ghfqymc;

    }

    public void setGhfqymc(String ghfqymc) {
        this.ghfqymc = ghfqymc;
    }

    public String getGhfzgswjgDm() {
        return this.ghfzgswjgDm;

    }

    public void setGhfzgswjgDm(String ghfzgswjgDm) {
        this.ghfzgswjgDm = ghfzgswjgDm;
    }

    public String getGhfzgswjgmc() {
        return this.ghfzgswjgmc;

    }

    public void setGhfzgswjgmc(String ghfzgswjgmc) {
        this.ghfzgswjgmc = ghfzgswjgmc;
    }

    public String getGhfdjxh1() {
        return this.ghfdjxh1;

    }

    public void setGhfdjxh1(String ghfdjxh1) {
        this.ghfdjxh1 = ghfdjxh1;
    }

    public String getGhqynsrsbh1() {
        return this.ghqynsrsbh1;

    }

    public void setGhqynsrsbh1(String ghqynsrsbh1) {
        this.ghqynsrsbh1 = ghqynsrsbh1;
    }

    public String getGhfqymc1() {
        return this.ghfqymc1;

    }

    public void setGhfqymc1(String ghfqymc1) {
        this.ghfqymc1 = ghfqymc1;
    }

    public String getWsbh() {
        return this.wsbh;

    }

    public void setWsbh(String wsbh) {
        this.wsbh = wsbh;
    }



    public String getFpfs() {
        return this.fpfs;

    }

    public void setFpfs(String fpfs) {
        this.fpfs = fpfs;
    }

    public String getJehj() {
        return this.jehj;

    }

    public void setJehj(String jehj) {
        this.jehj = jehj;
    }

    public String getSehj() {
        return this.sehj;

    }

    public void setSehj(String sehj) {
        this.sehj = sehj;
    }

    public String getFahyy() {
        return this.fahyy;

    }

    public void setFahyy(String fahyy) {
        this.fahyy = fahyy;
    }

    public String getSjcktse() {
        return this.sjcktse;

    }

    public void setSjcktse(String sjcktse) {
        this.sjcktse = sjcktse;
    }

    public Date getQfrq() {
        return this.qfrq;

    }

    public void setQfrq(Date qfrq) {
        this.qfrq = qfrq;
    }

    public Date getFuhjzrq() {
        return this.fuhjzrq;

    }

    public void setFuhjzrq(Date fuhjzrq) {
        this.fuhjzrq = fuhjzrq;
    }

    public Date getYqrq1() {
        return this.yqrq1;

    }

    public void setYqrq1(Date yqrq1) {
        this.yqrq1 = yqrq1;
    }

    public Date getFuhrq() {
        return this.fuhrq;

    }

    public void setFuhrq(Date fuhrq) {
        this.fuhrq = fuhrq;
    }

    public String getFhlxDm() {
        return this.fhlxDm;

    }

    public void setFhlxDm(String fhlxDm) {
        this.fhlxDm = fhlxDm;
    }

    public String getFhlxmc() {
        return this.fhlxmc;

    }

    public void setFhlxmc(String fhlxmc) {
        this.fhlxmc = fhlxmc;
    }

    public String getFhclrq() {
        return this.fhclrq;

    }

    public void setFhclrq(String fhclrq) {
        this.fhclrq = fhclrq;
    }

    public String getFhclyjDm() {
        return this.fhclyjDm;

    }

    public void setFhclyjDm(String fhclyjDm) {
        this.fhclyjDm = fhclyjDm;
    }

    public String getFhclyjsm() {
        return this.fhclyjsm;

    }

    public void setFhclyjsm(String fhclyjsm) {
        this.fhclyjsm = fhclyjsm;
    }
}
