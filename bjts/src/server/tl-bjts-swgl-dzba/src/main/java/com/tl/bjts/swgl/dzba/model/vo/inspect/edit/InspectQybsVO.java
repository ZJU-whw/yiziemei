package com.tl.bjts.swgl.dzba.model.vo.inspect.edit;

import com.tl.bjts.swgl.general.annotation.Dict;

/**
 * @描述: 企业标识显示对象
 * @作者: likun
 * @时间: 2021/4/4 12:36
 */
public class InspectQybsVO {
    private String nsrsbh;
    private String nsrmc;
    private String qyhgdm;
    private String tsjsfs;
    @Dict("js_mode")
    private String tsjsfsName;
    private String gllb;
    private String jydz;
    private String lxr;
    private String lxrDh;
    private String sbywzl;

    private String lxrDhCzr; //操作人联系人电话(税局操作人电话)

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

    public String getTsjsfs() {
        return tsjsfs;
    }

    public void setTsjsfs(String tsjsfs) {
        this.tsjsfs = tsjsfs;
    }

    public String getGllb() {
        return gllb;
    }

    public void setGllb(String gllb) {
        this.gllb = gllb;
    }

    public String getTsjsfsName() {
        return tsjsfsName;
    }

    public void setTsjsfsName(String tsjsfsName) {
        this.tsjsfsName = tsjsfsName;
    }

    public String getJydz() {
        return jydz;
    }

    public void setJydz(String jydz) {
        this.jydz = jydz;
    }

    public String getLxr() {
        return lxr;
    }

    public void setLxr(String lxr) {
        this.lxr = lxr;
    }

    public String getLxrDh() {
        return lxrDh;
    }

    public void setLxrDh(String lxrDh) {
        this.lxrDh = lxrDh;
    }

    public String getSbywzl() {
        return sbywzl;
    }

    public void setSbywzl(String sbywzl) {
        this.sbywzl = sbywzl;
    }

    public String getLxrDhCzr() {
        return lxrDhCzr;
    }

    public void setLxrDhCzr(String lxrDhCzr) {
        this.lxrDhCzr = lxrDhCzr;
    }
}
