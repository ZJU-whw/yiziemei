package com.tl.bjts.swgl.glfw.model.vo.zbdata;

import java.io.Serializable;

public class ZbDataDzgfVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String gfsbh;      //	销货方税号
    private String  gfmc;      //	销货方名称
    private String  fs;      //	发票份数
    private String  je;      //	发票不含税金额
    private String  se;      //	发票税额


    public String getGfsbh() {
        return this.gfsbh;

    }

    public void setGfsbh(String gfsbh) {
        this.gfsbh = gfsbh;
    }

    public String getGfmc() {
        return this.gfmc;

    }

    public void setGfmc(String gfmc) {
        this.gfmc = gfmc;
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
