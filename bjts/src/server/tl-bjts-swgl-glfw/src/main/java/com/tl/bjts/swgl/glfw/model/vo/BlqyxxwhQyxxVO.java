package com.tl.bjts.swgl.glfw.model.vo;

import com.tl.bjts.swgl.general.annotation.Dict;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-13
 * 描述：     不良企业信息查询 企业信息
 */
public class BlqyxxwhQyxxVO {


    private String qyhgdm;
    private String nsrsbh;
    private String shxydm;
    private String nsrmc;
    @Dict("qylx_dm")
    private String qylx;
    @Dict("js_mode")
    private String tsjsfs;
    @Dict("flglcd")
    private String gldj;
    @Dict("hy_dm")
    private String hydm;
    private String nsrswjg;
    private String nsr_swjg_dm;

    public String getNsr_swjg_dm() {
        return nsr_swjg_dm;
    }

    public void setNsr_swjg_dm(String nsr_swjg_dm) {
        this.nsr_swjg_dm = nsr_swjg_dm;
    }

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getShxydm() {
        return shxydm;
    }

    public void setShxydm(String shxydm) {
        this.shxydm = shxydm;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getQylx() {
        return qylx;
    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public String getTsjsfs() {
        return tsjsfs;
    }

    public void setTsjsfs(String tsjsfs) {
        this.tsjsfs = tsjsfs;
    }

    public String getGldj() {
        return gldj;
    }

    public void setGldj(String gldj) {
        this.gldj = gldj;
    }

    public String getHydm() {
        return hydm;
    }

    public void setHydm(String hydm) {
        this.hydm = hydm;
    }

    public String getNsrswjg() {
        return nsrswjg;
    }

    public void setNsrswjg(String nsrswjg) {
        this.nsrswjg = nsrswjg;
    }
}
