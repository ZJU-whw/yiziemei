package com.tl.bjts.swgl.cxfw.model.dto;

import com.tl.common.ext.model.BaseListDTO;

import java.util.Date;

public class ZktsDTO extends BaseListDTO {
    private  String swjgdm ; //主管税务机关代码  |
    private  String shxydm ; // 社会信用代码    |
    private  String nsrmc     ; // 纳税人名称    |
    private  String qylx ; //企业类型  |
    private Date sbrqq ; //申报日期起  |
    private Date sbrqz ; // 申报日期止    |
    private String flglcd;
    private String zkblqx;
    private String ntsje;
    private String qxdm;
    private String hgdm;

    public String getQxdm() {
        return qxdm;
    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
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

    public Date getSbrqq() {
        return sbrqq;
    }

    public void setSbrqq(Date sbrqq) {
        this.sbrqq = sbrqq;
    }

    public Date getSbrqz() {
        return sbrqz;
    }

    public void setSbrqz(Date sbrqz) {
        this.sbrqz = sbrqz;
    }

    public String getFlglcd() {
        return flglcd;
    }

    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd;
    }

    public String getZkblqx() {
        return zkblqx;
    }

    public void setZkblqx(String zkblqx) {
        this.zkblqx = zkblqx;
    }

    public String getNtsje() {
        return ntsje;
    }

    public void setNtsje(String ntsje) {
        this.ntsje = ntsje;
    }
}
