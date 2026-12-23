package com.tl.bjts.swgl.cxfw.model.vo.fxgl;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.common.ext.annotation.ExcelSetting;

import java.util.Date;

/**
 * @description 稽查立案数据明细查询
 * @author: Mamf
 * @date: 2024/7/22 14:28
 */
public class JclatjMxVo {

    @ExcelSetting(colTitleName = "税务机关代码")
    private String tsswjgdm;

    @ExcelSetting(colTitleName = "税务机关名称")
    private String swjgjc;

    private String djxh;

    @ExcelSetting(colTitleName = "企业税号")
    private String nsrsbh;

    @ExcelSetting(colTitleName = "名称")
    private String nsrmc;

    @ExcelSetting(colTitleName = "立案日期")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date larq;


    @ExcelSetting(colTitleName = "违法类型")
    private String sswflx;

    @ExcelSetting(colTitleName = "案件状态")
    private String ajjcztDm;

    @ExcelSetting(colTitleName = "案件名称")
    private String ajmc;

    @ExcelSetting(colTitleName = "稽查项目")
    private String jcxm;

    @ExcelSetting(colTitleName = "所属期起")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date jcssqjq;

    @ExcelSetting(colTitleName = "所属期止")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date jcssqjz;

    @ExcelSetting(colTitleName = "结案日期")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date jarq;

    @ExcelSetting(colTitleName = "文书制作日期")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date wszzrq;


    @ExcelSetting(colTitleName = "违法事实")
    private String wfss;

    @ExcelSetting(colTitleName = "处罚决定")
    private String cfjd;

    @ExcelSetting(colTitleName = "应交罚款金额")
    private String yjfkje;


    public String getSswflx() {
        return this.sswflx;

    }

    public void setSswflx(String sswflx) {
        this.sswflx = sswflx;
    }

    public String getTsswjgdm() {
        return this.tsswjgdm;

    }

    public void setTsswjgdm(String tsswjgdm) {
        this.tsswjgdm = tsswjgdm;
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

    public String getAjmc() {
        return this.ajmc;

    }

    public void setAjmc(String ajmc) {
        this.ajmc = ajmc;
    }

    public String getJcxm() {
        return this.jcxm;

    }

    public void setJcxm(String jcxm) {
        this.jcxm = jcxm;
    }

    public Date getJcssqjq() {
        return this.jcssqjq;

    }

    public void setJcssqjq(Date jcssqjq) {
        this.jcssqjq = jcssqjq;
    }

    public Date getJcssqjz() {
        return this.jcssqjz;

    }

    public void setJcssqjz(Date jcssqjz) {
        this.jcssqjz = jcssqjz;
    }

    public Date getLarq() {
        return this.larq;

    }

    public void setLarq(Date larq) {
        this.larq = larq;
    }

    public Date getJarq() {
        return this.jarq;

    }

    public void setJarq(Date jarq) {
        this.jarq = jarq;
    }

    public String getAjjcztDm() {
        return this.ajjcztDm;

    }

    public void setAjjcztDm(String ajjcztDm) {
        this.ajjcztDm = ajjcztDm;
    }

    public Date getWszzrq() {
        return this.wszzrq;

    }

    public void setWszzrq(Date wszzrq) {
        this.wszzrq = wszzrq;
    }

    public String getWfss() {
        return this.wfss;

    }

    public void setWfss(String wfss) {
        this.wfss = wfss;
    }

    public String getCfjd() {
        return this.cfjd;

    }

    public void setCfjd(String cfjd) {
        this.cfjd = cfjd;
    }

    public String getYjfkje() {
        return this.yjfkje;

    }

    public void setYjfkje(String yjfkje) {
        this.yjfkje = yjfkje;
    }
}
