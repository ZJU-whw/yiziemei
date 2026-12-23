package com.tl.bjts.swgl.glfw.model.vo.zbdata;

import java.io.Serializable;

public class ZbDataResultListVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 税务机关代码
     */
    private String swjgDm;

    /**
     * 税务机关名称
     */
    private String swjgMc;

    /**
     * 企业海关代码
     */
    private String qyhgdm;

    /**
     * 纳税人识别号
     */
    private String nsrsbh;

    /**
     * 纳税人名称
     */
    private String nsrmc;

    /**
     * 报告期起
     */
    private String bgqQ;

    /**
     * 报告期止
     */
    private String bgqZ;

    /**
     * 基期起
     */
    private String jqQ;

    /**
     * 基期止
     */
    private String jqZ;

    /**
     * 状态
     */
    private String sxzt;

    /**
     * 登记序号
     */
    private String djxh;

    /**
     * 报告期Id
     */
    private String bgqId;

    /**
     * 报告期基期Id
     */
    private String bgqIdJq;

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getSwjgMc() {
        return swjgMc;
    }

    public void setSwjgMc(String swjgMc) {
        this.swjgMc = swjgMc;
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

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getBgqQ() {
        return bgqQ;
    }

    public void setBgqQ(String bgqQ) {
        this.bgqQ = bgqQ;
    }

    public String getBgqZ() {
        return bgqZ;
    }

    public void setBgqZ(String bgqZ) {
        this.bgqZ = bgqZ;
    }

    public String getJqQ() {
        return jqQ;
    }

    public void setJqQ(String jqQ) {
        this.jqQ = jqQ;
    }

    public String getJqZ() {
        return jqZ;
    }

    public void setJqZ(String jqZ) {
        this.jqZ = jqZ;
    }

    public String getSxzt() {
        return sxzt;
    }

    public void setSxzt(String sxzt) {
        this.sxzt = sxzt;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getBgqId() {
        return bgqId;
    }

    public void setBgqId(String bgqId) {
        this.bgqId = bgqId;
    }

    public String getBgqIdJq() {
        return bgqIdJq;
    }

    public void setBgqIdJq(String bgqIdJq) {
        this.bgqIdJq = bgqIdJq;
    }
}
