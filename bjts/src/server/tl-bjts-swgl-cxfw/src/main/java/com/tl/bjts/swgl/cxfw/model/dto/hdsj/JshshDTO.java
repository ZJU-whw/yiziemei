package com.tl.bjts.swgl.cxfw.model.dto.hdsj;

import com.tl.common.ext.model.BaseListDTO;

import java.util.Date;

/**
 * @描述: 接收核实函查询
 * @作者: likun
 * @时间: 2020/11/9 9:51
 */
public class JshshDTO extends BaseListDTO {
    private String swjgdm; //税务机关代码
    private String shjg; //收函机关
    private String jchbh; //核查函编号
    private String sfyfh; //是否已复函
    private String sfyq; //是否逾期
    private String xsyfh; //向上游发函
    private String xsyfhhh; //向上游发函函号
    private String gfmc; //购方名称
    private String gfsh; //购方税号
    private String xfmc; //销售名称
    private String xfsh; //销方税号
    private String hflx;//回复类型
    private Date shsjq;//收函时间起
    private Date shsjz;//收函时间止
    private Date fhsjq;//复函时间起
    private Date fhsjz;//复函时间止

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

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

    public String getSfyq() {
        return sfyq;
    }

    public void setSfyq(String sfyq) {
        this.sfyq = sfyq;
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

    public String getHflx() {
        return hflx;
    }

    public void setHflx(String hflx) {
        this.hflx = hflx;
    }

    public Date getShsjq() {
        return shsjq;
    }

    public void setShsjq(Date shsjq) {
        this.shsjq = shsjq;
    }

    public Date getShsjz() {
        return shsjz;
    }

    public void setShsjz(Date shsjz) {
        this.shsjz = shsjz;
    }

    public Date getFhsjq() {
        return fhsjq;
    }

    public void setFhsjq(Date fhsjq) {
        this.fhsjq = fhsjq;
    }

    public Date getFhsjz() {
        return fhsjz;
    }

    public void setFhsjz(Date fhsjz) {
        this.fhsjz = fhsjz;
    }
}
