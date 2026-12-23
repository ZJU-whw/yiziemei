package com.tl.bjts.swgl.glfw.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-14
 * 描述：
 */
public class CktsfndzCxVO {
    private Long id;
    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh;
    @ExcelSetting(colTitleName = "纳税人名称")
    private String nsrmc;
    @ExcelSetting(colTitleName = "凭证序号")
    private String pzxh;
    @ExcelSetting(colTitleName = "征收项目代码")
    private String zsxm_dm;
    @ExcelSetting(colTitleName = "应补缴税额")
    private BigDecimal yt_amt;
    @ExcelSetting(colTitleName = "申报年月")
    private String sb_ym;
    @ExcelSetting(colTitleName = "申报批次")
    private String sb_pc;
    @Dict("xh_flag")
    @ExcelSetting(colTitleName = "销号标志")
    private String xh_flag;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ExcelSetting(colTitleName = "销号日期")
    private Date xh_date;
    @ExcelSetting(colTitleName = "返纳税额")
    private BigDecimal zg_se;
    @ExcelSetting(colTitleName = "实际应缴税额")
    private BigDecimal zg_sjyjse;
    @ExcelSetting(colTitleName = "实际入库税额")
    private BigDecimal zg_rkse;
    @ExcelSetting(colTitleName = "税务机关")
    private String swjgmc;
    @Dict("dzjg")
    @ExcelSetting(colTitleName = "对账结果")
    private String dzjg;
    @Dict("cl_space")
    @ExcelSetting(colTitleName = "处理标志")
    private String clbz;
    @ExcelSetting(colTitleName = "处理人")
    private String cl_user;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ExcelSetting(colTitleName = "处理时间")
    private Date cl_date;
    @ExcelSetting(colTitleName = "处理意见")
    private String clyj;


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

    public String getPzxh() {
        return pzxh;
    }

    public void setPzxh(String pzxh) {
        this.pzxh = pzxh;
    }

    public String getZsxm_dm() {
        return zsxm_dm;
    }

    public void setZsxm_dm(String zsxm_dm) {
        this.zsxm_dm = zsxm_dm;
    }

    public BigDecimal getYt_amt() {
        return yt_amt;
    }

    public void setYt_amt(BigDecimal yt_amt) {
        this.yt_amt = yt_amt;
    }

    public String getSb_ym() {
        return sb_ym;
    }

    public void setSb_ym(String sb_ym) {
        this.sb_ym = sb_ym;
    }

    public String getSb_pc() {
        return sb_pc;
    }

    public void setSb_pc(String sb_pc) {
        this.sb_pc = sb_pc;
    }

    public String getXh_flag() {
        return xh_flag;
    }

    public void setXh_flag(String xh_flag) {
        this.xh_flag = xh_flag;
    }

    public Date getXh_date() {
        return xh_date;
    }

    public void setXh_date(Date xh_date) {
        this.xh_date = xh_date;
    }

    public BigDecimal getZg_se() {
        return zg_se;
    }

    public void setZg_se(BigDecimal zg_se) {
        this.zg_se = zg_se;
    }

    public BigDecimal getZg_sjyjse() {
        return zg_sjyjse;
    }

    public void setZg_sjyjse(BigDecimal zg_sjyjse) {
        this.zg_sjyjse = zg_sjyjse;
    }

    public BigDecimal getZg_rkse() {
        return zg_rkse;
    }

    public void setZg_rkse(BigDecimal zg_rkse) {
        this.zg_rkse = zg_rkse;
    }

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public String getDzjg() {
        return dzjg;
    }

    public void setDzjg(String dzjg) {
        this.dzjg = dzjg;
    }

    public String getClbz() {
        return clbz;
    }

    public void setClbz(String clbz) {
        this.clbz = clbz;
    }

    public String getCl_user() {
        return cl_user;
    }

    public void setCl_user(String cl_user) {
        this.cl_user = cl_user;
    }

    public Date getCl_date() {
        return cl_date;
    }

    public void setCl_date(Date cl_date) {
        this.cl_date = cl_date;
    }

    public String getClyj() {
        return clyj;
    }

    public void setClyj(String clyj) {
        this.clyj = clyj;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
