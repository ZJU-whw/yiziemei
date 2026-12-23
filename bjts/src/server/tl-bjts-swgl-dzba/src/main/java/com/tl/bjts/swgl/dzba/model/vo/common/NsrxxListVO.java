package com.tl.bjts.swgl.dzba.model.vo.common;

/**
 * @描述: 纳税人信息
 * @作者: likun
 * @时间: 2021/7/26 14:14
 */
public class NsrxxListVO {
    private String nsrsbh; //税号
    private String nsrmc; //企业名称
    private String nsrxx; //税号信息 税号加名称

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

    public String getNsrxx() {
        return nsrxx;
    }

    public void setNsrxx(String nsrxx) {
        this.nsrxx = nsrxx;
    }
}
