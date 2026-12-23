package com.tl.bjts.swgl.glfw.model.vo.ywyba;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;

/**
 * @author: Mamf
 * @date: 2022/6/7
 * @description 备案业务员企业数据视图
 */
public class YwybaQrqyVo {

    private String nsrsbh;
    private String qyhgdm;
    private String nsrmc;
    private String ywysl;

    private String tjsj;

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

    public String getNsrmc() {
        return this.nsrmc;

    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getYwysl() {
        return this.ywysl;

    }

    public void setYwysl(String ywysl) {
        this.ywysl = ywysl;
    }

    public String getTjsj() {
        return tjsj;
    }

    public void setTjsj(String tjsj) {
        this.tjsj = tjsj;
    }
}
