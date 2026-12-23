package com.tl.bjts.swgl.glfw.model.vo.zbdata;

import java.io.Serializable;

public class ZbDataDzxfVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String xfsbh;      //	销货方税号
    private String  xfmc;      //	销货方名称
    private String  fs;      //	发票份数
    private String  je;      //	发票不含税金额
    private String  se;      //	发票税额

    public String getXfsbh() {
        return this.xfsbh;

    }

    public void setXfsbh(String xfsbh) {
        this.xfsbh = xfsbh;
    }

    public String getXfmc() {
        return this.xfmc;

    }

    public void setXfmc(String xfmc) {
        this.xfmc = xfmc;
    }

    public String getFs() {
        return this.fs;

    }

    public void setFs(String fs) {
        this.fs = fs;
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
