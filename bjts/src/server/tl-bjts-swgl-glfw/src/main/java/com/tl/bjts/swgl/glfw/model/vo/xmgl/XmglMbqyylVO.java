package com.tl.bjts.swgl.glfw.model.vo.xmgl;

import java.io.Serializable;

public class XmglMbqyylVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 纳税人识别号
     */
    private String nsrsbh;

    /**
     * 纳税人名称
     */
    private String nsrmc;

    /**
     * 退税计算方式
     */
    private String tsjsfs;

    /**
     * 分类管理
     */
    private String flglcd;

    /**
     * 纳税人状态
     */
    private String status;

    /**
     * 登记类型
     */
    private String djzclx;

    /**
     * 行业
     */
    private String hy;

    /**
     * 出口规模
     */
    private String ckgm;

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

    public String getTsjsfs() {
        return tsjsfs;
    }

    public void setTsjsfs(String tsjsfs) {
        this.tsjsfs = tsjsfs;
    }

    public String getFlglcd() {
        return flglcd;
    }

    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDjzclx() {
        return djzclx;
    }

    public void setDjzclx(String djzclx) {
        this.djzclx = djzclx;
    }

    public String getHy() {
        return hy;
    }

    public void setHy(String hy) {
        this.hy = hy;
    }

    public String getCkgm() {
        return ckgm;
    }

    public void setCkgm(String ckgm) {
        this.ckgm = ckgm;
    }
}
