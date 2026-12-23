package com.tl.bjts.swgl.glfw.model.vo.zbdata;

import java.io.Serializable;

public class ZbDataDzspVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String  spmc;      //	商品名称
    private String  spsm;      //	商品税目
    private String  je;      //	金额
    private String  se;      //	税额

    public String getSpmc() {
        return this.spmc;

    }

    public void setSpmc(String spmc) {
        this.spmc = spmc;
    }

    public String getSpsm() {
        return this.spsm;

    }

    public void setSpsm(String spsm) {
        this.spsm = spsm;
    }

    public String getJe() {
        return this.je;

    }

    public void setJe(String je) {
        this.je = je;
    }

    public String getSe() {
        return this.se;

    }

    public void setSe(String se) {
        this.se = se;
    }
}
