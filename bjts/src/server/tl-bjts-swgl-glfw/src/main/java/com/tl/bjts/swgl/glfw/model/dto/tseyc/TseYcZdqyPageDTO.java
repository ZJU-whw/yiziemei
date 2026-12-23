package com.tl.bjts.swgl.glfw.model.dto.tseyc;

import com.tl.common.ext.model.BaseListDTO;

/**
 * @author ：wanglintao
 * @date ：2024/5/16 15:50
 */
public class TseYcZdqyPageDTO extends BaseListDTO {

    /**
     * 税务机关代码
     */
    private String swjgDm;
    /**
     * 纳税人标识
     */
    private String nsrbs;
    /**
     * 退税计算方式：1-生产、2-外贸
     */
    private String tsjsfs;

    /**
     * 启用标志
     */
    private String qybz;

    /**
     * 企业重点标志：Y-是，N-否
     */
    private String zdbz;

    /**
     * 纳税人识别号
     */
    private String nsrsbh;

    /**
     * 纳税人名称
     */
    private String nsrmc;


    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getNsrbs() {
        return nsrbs;
    }

    public void setNsrbs(String nsrbs) {
        this.nsrbs = nsrbs;
    }

    public String getTsjsfs() {
        return tsjsfs;
    }

    public void setTsjsfs(String tsjsfs) {
        this.tsjsfs = tsjsfs;
    }

    public String getQybz() {
        return qybz;
    }

    public void setQybz(String qybz) {
        this.qybz = qybz;
    }

    public String getZdbz() {
        return zdbz;
    }

    public void setZdbz(String zdbz) {
        this.zdbz = zdbz;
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

    @Override
    public String toString() {
        return "TseYcZdqyPageDTO{" +
                "swjgDm='" + swjgDm + '\'' +
                ", nsrbs='" + nsrbs + '\'' +
                ", tsjsfs='" + tsjsfs + '\'' +
                ", qybz='" + qybz + '\'' +
                ", zdbz='" + zdbz + '\'' +
                "} " + super.toString();
    }
}
