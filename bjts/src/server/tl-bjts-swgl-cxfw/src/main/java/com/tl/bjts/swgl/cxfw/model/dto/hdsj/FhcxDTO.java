package com.tl.bjts.swgl.cxfw.model.dto.hdsj;

import com.tl.common.ext.model.BaseListDTO;

import java.util.Date;

/**
 * @描述: 发函查询dto
 * @作者: likun
 * @时间: 2020/11/8 17:32
 */
public class FhcxDTO extends BaseListDTO {
    private String swjgdm; //税务机关代码
    private String fhjg; //发函机关
    private String jchbh; //核查函编号
    private String jchlx; //核查函类型
    private String gfmc; //购方名称
    private String gfsh; //购方税号
    private String xfmc; //销售名称
    private String xfsh; //销方税号
    private String yfhbz; //是否已复函标志
    private String hflx;//回复类型

    private Date fahsjq;//发函时间起
    private Date fahsjz;//发函时间止
    private Date fuhsjq;//复函时间起
    private Date fuhsjz;//复函时间止

    private String fuhStatus; //空-全部、1-已结束、2-尚未结束、3-即将逾期、4-已逾期
    private String ghqydesc; //供货企业标识（供货方识别号、供货方名称）
    private String gfqydesc; //购方企业标识（购货方识别号、购货方名称）
    private String hjlx;     //函件类型 （空-全部、0核实(复)函、1向下游企业复函）

    private String wsbh;     //核实函编号

    private String qxdm;

    public String getWsbh() {
        return this.wsbh;

    }

    public void setWsbh(String wsbh) {
        this.wsbh = wsbh;
    }

    public String getQxdm() {
        return this.qxdm;

    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    public String getGhqydesc() {
        return this.ghqydesc;

    }

    public void setGhqydesc(String ghqydesc) {
        this.ghqydesc = ghqydesc;
    }

    public String getGfqydesc() {
        return this.gfqydesc;

    }

    public void setGfqydesc(String gfqydesc) {
        this.gfqydesc = gfqydesc;
    }

    public String getHjlx() {
        return this.hjlx;

    }

    public void setHjlx(String hjlx) {
        this.hjlx = hjlx;
    }

    public String getFuhStatus() {
        return this.fuhStatus;

    }

    public void setFuhStatus(String fuhStatus) {
        this.fuhStatus = fuhStatus;
    }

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

    public Date getFahsjq() {
        return fahsjq;
    }

    public void setFahsjq(Date fahsjq) {
        this.fahsjq = fahsjq;
    }

    public Date getFahsjz() {
        return fahsjz;
    }

    public void setFahsjz(Date fahsjz) {
        this.fahsjz = fahsjz;
    }

    public Date getFuhsjq() {
        return fuhsjq;
    }

    public void setFuhsjq(Date fuhsjq) {
        this.fuhsjq = fuhsjq;
    }

    public Date getFuhsjz() {
        return fuhsjz;
    }

    public void setFuhsjz(Date fuhsjz) {
        this.fuhsjz = fuhsjz;
    }

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }
}
