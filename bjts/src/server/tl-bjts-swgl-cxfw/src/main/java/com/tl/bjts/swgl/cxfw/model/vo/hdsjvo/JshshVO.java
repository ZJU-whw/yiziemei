package com.tl.bjts.swgl.cxfw.model.vo.hdsjvo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-08
 * 描述：     接受核实函查询
 */
public class JshshVO {
    @ExcelSetting(colTitleName = "收函机关", isFirst = true, nextColName = "jchbh")
    private String shjg;
    @ExcelSetting(colTitleName = "核查函编号", nextColName = "sfyfh")
    private String jchbh;
    @Dict("sf_str")
    @ExcelSetting(colTitleName = "是否已复函", nextColName = "sfyq")
    private String sfyfh;
    @Dict("sf_str")
    @ExcelSetting(colTitleName = "是否逾期", nextColName = "xsyfh")
    private String sfyq;
    @ExcelSetting(colTitleName = "向上游发函", nextColName = "xsyfh")
    private String xsyfh;
    @ExcelSetting(colTitleName = "向上游发函函号", nextColName = "gfmc")
    private String xsyfhhh;
    @ExcelSetting(colTitleName = "购方税号", nextColName = "gfsh")
    private String gfsh;
    @ExcelSetting(colTitleName = "购方名称", nextColName = "xfsh")
    private String gfmc;
    @ExcelSetting(colTitleName = "销方税号", nextColName = "xfmc")
    private String xfsh;
    @ExcelSetting(colTitleName = "销方名称", nextColName = "hflx")
    private String xfmc;
    @Dict("hflx")
    @ExcelSetting(colTitleName = "回复类型", nextColName = "shsj")
    private String hflx;
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "收函时间", nextColName = "fhsj")
    private Date shsj;
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "复函时间", nextColName = "fpfs")
    private Date fhsj;
    @ExcelSetting(colTitleName = "发票份数", nextColName = "jehj")
    private BigDecimal fpfs;
    @ExcelSetting(colTitleName = "金额合计", nextColName = "sehj")
    private BigDecimal jehj;
    @ExcelSetting(colTitleName = "税额合计", nextColName = "ytsehj")
    private BigDecimal sehj;
    @ExcelSetting(colTitleName = "应退税额合计", isLast = true)
    private BigDecimal ytsehj;

    public String getShjg() {
        return shjg;
    }

    public void setShjg(String shjg) {
        this.shjg = shjg;
    }

    public String getJchbh() {
        return jchbh;
    }

    public void setJchbh(String jchbh) {
        this.jchbh = jchbh;
    }

    public String getSfyfh() {
        return sfyfh;
    }

    public void setSfyfh(String sfyfh) {
        this.sfyfh = sfyfh;
    }

    public String getXsyfh() {
        return xsyfh;
    }

    public void setXsyfh(String xsyfh) {
        this.xsyfh = xsyfh;
    }

    public String getXsyfhhh() {
        return xsyfhhh;
    }

    public void setXsyfhhh(String xsyfhhh) {
        this.xsyfhhh = xsyfhhh;
    }

    public String getGfmc() {
        return gfmc;
    }

    public void setGfmc(String gfmc) {
        this.gfmc = gfmc;
    }

    public String getGfsh() {
        return gfsh;
    }

    public void setGfsh(String gfsh) {
        this.gfsh = gfsh;
    }

    public String getXfmc() {
        return xfmc;
    }

    public void setXfmc(String xfmc) {
        this.xfmc = xfmc;
    }

    public String getXfsh() {
        return xfsh;
    }

    public void setXfsh(String xfsh) {
        this.xfsh = xfsh;
    }

    public Date getShsj() {
        return shsj;
    }

    public void setShsj(Date shsj) {
        this.shsj = shsj;
    }

    public Date getFhsj() {
        return fhsj;
    }

    public void setFhsj(Date fhsj) {
        this.fhsj = fhsj;
    }

    public BigDecimal getFpfs() {
        return fpfs;
    }

    public void setFpfs(BigDecimal fpfs) {
        this.fpfs = fpfs;
    }

    public BigDecimal getJehj() {
        return jehj;
    }

    public void setJehj(BigDecimal jehj) {
        this.jehj = jehj;
    }

    public BigDecimal getSehj() {
        return sehj;
    }

    public void setSehj(BigDecimal sehj) {
        this.sehj = sehj;
    }

    public BigDecimal getYtsehj() {
        return ytsehj;
    }

    public void setYtsehj(BigDecimal ytsehj) {
        this.ytsehj = ytsehj;
    }

    public String getSfyq() {
        return sfyq;
    }

    public void setSfyq(String sfyq) {
        this.sfyq = sfyq;
    }

    public String getHflx() {
        return hflx;
    }

    public void setHflx(String hflx) {
        this.hflx = hflx;
    }
}
