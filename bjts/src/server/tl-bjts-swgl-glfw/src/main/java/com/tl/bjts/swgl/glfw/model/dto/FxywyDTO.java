package com.tl.bjts.swgl.glfw.model.dto;

import com.tl.common.ext.model.BaseListDTO;

/**
 * @author: Mamf
 * @date: 2022/6/8
 * @description 风险业务员传输对象
 */
public class FxywyDTO extends BaseListDTO{

    private String nsrsbh;
    private String qyhgdm;
    private String zjhm;
    private String xm;


    private String qxdm;

    public String getQxdm() {
        return this.qxdm;

    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    public String getNsrsbh() {
        return this.nsrsbh;

    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getQyhgdm() {
        return this.qyhgdm;

    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getZjhm() {
        return this.zjhm;

    }

    public void setZjhm(String zjhm) {
        this.zjhm = zjhm;
    }

    public String getXm() {
        return this.xm;

    }

    public void setXm(String xm) {
        this.xm = xm;
    }
}
