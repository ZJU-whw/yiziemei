package com.tl.bjts.swgl.cxfw.model.vo.fxgl;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.common.ext.annotation.ExcelSetting;

import java.util.Date;

/**
 * @description 实地核查数据统计明细数据对象
 * @author: Mamf
 * @date: 2024/7/16 16:19
 */
public class SdhctjMxVo {

    @ExcelSetting(colTitleName = "税务机关代码")
    private String tsswjgDm1;

    @ExcelSetting(colTitleName = "税务机关名称")
    private String swjgjc;

    private String djxh;

    @ExcelSetting(colTitleName = "企业税号")
    private String nsrsbh;

    @ExcelSetting(colTitleName = "名称")
    private String nsrmc;

    @ExcelSetting(colTitleName = "台账核查编号")
    private String hcbhTz;

    @ExcelSetting(colTitleName = "核查人员")
    private String hcryTz;

    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "核查日期")
    private Date hcrqTz;

    @ExcelSetting(colTitleName = "报告核查编号")
    private String hcbhBg;

    @ExcelSetting(colTitleName = "核查人员")
    private String hcryBg;

    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "核查日期")
    private Date hcrqBg;

    @ExcelSetting(colTitleName = "核查原因说明")
    private String hcyysm;

    @ExcelSetting(colTitleName = "核查结果说明")
    private String hcjgsm;

    @ExcelSetting(colTitleName = "核查情况说明")
    private String hcqksm;

    @ExcelSetting(colTitleName = "调查评估人员")
    private String dcpgry;

    @ExcelSetting(colTitleName = "调查评估处理意见")
    private String dcpgclyj;

    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "处理日期")
    private Date dcpgclrq;

    @ExcelSetting(colTitleName = "复核意见")
    private String fhyj1;

    public String getTsswjgDm1() {
        return this.tsswjgDm1;

    }

    public void setTsswjgDm1(String tsswjgDm1) {
        this.tsswjgDm1 = tsswjgDm1;
    }

    public String getSwjgjc() {
        return this.swjgjc;

    }

    public void setSwjgjc(String swjgjc) {
        this.swjgjc = swjgjc;
    }

    public String getDjxh() {
        return this.djxh;

    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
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

    public String getHcbhTz() {
        return this.hcbhTz;

    }

    public void setHcbhTz(String hcbhTz) {
        this.hcbhTz = hcbhTz;
    }

    public String getHcryTz() {
        return this.hcryTz;

    }

    public void setHcryTz(String hcryTz) {
        this.hcryTz = hcryTz;
    }


    public String getHcbhBg() {
        return this.hcbhBg;

    }

    public void setHcbhBg(String hcbhBg) {
        this.hcbhBg = hcbhBg;
    }

    public String getHcryBg() {
        return this.hcryBg;

    }

    public void setHcryBg(String hcryBg) {
        this.hcryBg = hcryBg;
    }

    public Date getHcrqTz() {
        return this.hcrqTz;

    }

    public void setHcrqTz(Date hcrqTz) {
        this.hcrqTz = hcrqTz;
    }

    public Date getHcrqBg() {
        return this.hcrqBg;

    }

    public void setHcrqBg(Date hcrqBg) {
        this.hcrqBg = hcrqBg;
    }

    public void setDcpgclrq(Date dcpgclrq) {
        this.dcpgclrq = dcpgclrq;
    }

    public String getHcyysm() {
        return this.hcyysm;

    }

    public void setHcyysm(String hcyysm) {
        this.hcyysm = hcyysm;
    }

    public String getHcjgsm() {
        return this.hcjgsm;

    }

    public void setHcjgsm(String hcjgsm) {
        this.hcjgsm = hcjgsm;
    }

    public String getHcqksm() {
        return this.hcqksm;

    }

    public void setHcqksm(String hcqksm) {
        this.hcqksm = hcqksm;
    }

    public String getDcpgry() {
        return this.dcpgry;

    }

    public void setDcpgry(String dcpgry) {
        this.dcpgry = dcpgry;
    }

    public String getDcpgclyj() {
        return this.dcpgclyj;

    }

    public void setDcpgclyj(String dcpgclyj) {
        this.dcpgclyj = dcpgclyj;
    }

    public Date getDcpgclrq() {
        return this.dcpgclrq;

    }

    public String getFhyj1() {
        return this.fhyj1;

    }

    public void setFhyj1(String fhyj1) {
        this.fhyj1 = fhyj1;
    }
}
