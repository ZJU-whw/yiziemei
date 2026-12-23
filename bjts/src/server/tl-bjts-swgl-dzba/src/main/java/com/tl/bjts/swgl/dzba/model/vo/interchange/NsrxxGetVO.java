package com.tl.bjts.swgl.dzba.model.vo.interchange;

/**
 * @描述: 获取纳税人信息
 * @作者: likun
 * @时间: 2021/7/29 18:42
 */
public class NsrxxGetVO {
    private String nsrsbh;
    private String tsjsfs;
    private String tsjsfsName;
    private String gllb;
    private String gllbName;

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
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

    public String getGllbName() {
        return gllbName;
    }

    public void setGllbName(String gllbName) {
        this.gllbName = gllbName;
    }
}
