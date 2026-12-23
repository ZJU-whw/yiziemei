package com.tl.bjts.swgl.cxfw.model.vo.hdsjvo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-08
 * 描述：     发函信息查询
 */
public class FhxxVO {
    @ExcelSetting(colTitleName = "发函机关", isFirst = true, nextColName = "jchbh")
    private String fhjg;
    @ExcelSetting(colTitleName = "核查函编号", nextColName = "jchlx")
    private String jchbh;
    @ExcelSetting(colTitleName = "核查函类型", nextColName = "gfsh")
    private String jchlx;
    @ExcelSetting(colTitleName = "购方税号", nextColName = "gfmc")
    private String gfsh;
    @ExcelSetting(colTitleName = "购方名称", nextColName = "xfsh")
    private String gfmc;
    @ExcelSetting(colTitleName = "销方税号", nextColName = "xfmc")
    private String xfsh;
    @ExcelSetting(colTitleName = "销售名称", nextColName = "gfmc")
    private String xfmc;
    @ExcelSetting(colTitleName = "是否已复函标志", nextColName = "hflx")
    @Dict("sf_num")
    private String yfhbz;
    @ExcelSetting(colTitleName = "回复类型", nextColName = "fahsj")
    @Dict("hflx")
    private String hflx;
    @ExcelSetting(colTitleName = "发函时间", nextColName = "fuhsj")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private String fahsj;
    @ExcelSetting(colTitleName = "复函时间", nextColName = "fpfs")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private String fuhsj;
    @ExcelSetting(colTitleName = "发票份数", nextColName = "jehj")
    private BigDecimal fpfs;
    @ExcelSetting(colTitleName = "金额合计", nextColName = "sehj")
    private BigDecimal jehj;
    @ExcelSetting(colTitleName = "税额合计", nextColName = "ytsehj")
    private BigDecimal sehj;
    @ExcelSetting(colTitleName = "应退税额合计",isLast = true)
    private BigDecimal ytsehj;

    public String getFhjg() {
        return fhjg;
    }

    public void setFhjg(String fhjg) {
        this.fhjg = fhjg;
    }

    public String getJchbh() {
        return jchbh;
    }

    public void setJchbh(String jchbh) {
        this.jchbh = jchbh;
    }

    public String getJchlx() {
        return jchlx;
    }

    public void setJchlx(String jchlx) {
        this.jchlx = jchlx;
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

    public String getYfhbz() {
        return yfhbz;
    }

    public void setYfhbz(String yfhbz) {
        this.yfhbz = yfhbz;
    }

    public String getHflx() {
        return hflx;
    }

    public void setHflx(String hflx) {
        this.hflx = hflx;
    }

    public String getFahsj() {
        return fahsj;
    }

    public void setFahsj(String fahsj) {
        this.fahsj = fahsj;
    }

    public String getFuhsj() {
        return fuhsj;
    }

    public void setFuhsj(String fuhsj) {
        this.fuhsj = fuhsj;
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


}
