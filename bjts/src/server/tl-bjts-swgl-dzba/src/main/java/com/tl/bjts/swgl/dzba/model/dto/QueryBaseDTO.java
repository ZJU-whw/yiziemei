package com.tl.bjts.swgl.dzba.model.dto;

import com.tl.common.ext.model.BaseListDTO;

/**
 * @描述: 查询基类dto
 * @作者: likun
 * @时间: 2021/3/12 10:22
 */
public class QueryBaseDTO extends BaseListDTO {
    private String swjg_dm;
    private String nsrsbh;
    private String nsrmc;
    private String qyhgdm;
    private String gllb;
    private String tsjsfs;

    private String swjgdm; // 日常审单核查、年度单证核查使用到，swjg_dm为1.0版本使用

    public String getSwjg_dm() {
        return swjg_dm;
    }

    public void setSwjg_dm(String swjg_dm) {
        this.swjg_dm = swjg_dm;
    }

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

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getGllb() {
        return gllb;
    }

    public void setGllb(String gllb) {
        this.gllb = gllb;
    }

    public String getTsjsfs() {
        return tsjsfs;
    }

    public void setTsjsfs(String tsjsfs) {
        this.tsjsfs = tsjsfs;
    }

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }
}
