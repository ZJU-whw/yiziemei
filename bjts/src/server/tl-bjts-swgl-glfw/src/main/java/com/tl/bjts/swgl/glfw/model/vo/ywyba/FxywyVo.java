package com.tl.bjts.swgl.glfw.model.vo.ywyba;

import java.math.BigDecimal;

/**
 * @author: Mamf
 * @date: 2022/6/8
 * @description
 */
public class FxywyVo {

    private BigDecimal id;

    private String xm;
    private String zjhm;
    private String fxlx;
    private String fxqkms;
    private String swjgDm;
    private String sjqyhs;

    /**
     * 企业海关代码
     */
    private String qyhgdm;

    /**
     * 纳税人识别号
     */
    private String nsrsbh;

    public BigDecimal getId() {
        return this.id;

    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getXm() {
        return this.xm;

    }

    public void setXm(String xm) {
        this.xm = xm;
    }

    public String getZjhm() {
        return this.zjhm;

    }

    public void setZjhm(String zjhm) {
        this.zjhm = zjhm;
    }

    public String getFxlx() {
        return this.fxlx;

    }

    public void setFxlx(String fxlx) {
        this.fxlx = fxlx;
    }

    public String getFxqkms() {
        return this.fxqkms;

    }

    public void setFxqkms(String fxqkms) {
        this.fxqkms = fxqkms;
    }

    public String getSwjgDm() {
        return this.swjgDm;

    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getSjqyhs() {
        return this.sjqyhs;

    }

    public void setSjqyhs(String sjqyhs) {
        this.sjqyhs = sjqyhs;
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
}
