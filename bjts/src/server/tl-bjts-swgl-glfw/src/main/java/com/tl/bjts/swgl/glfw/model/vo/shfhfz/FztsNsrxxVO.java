package com.tl.bjts.swgl.glfw.model.vo.shfhfz;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.tl.bjts.swgl.general.annotation.Dict;

/**
 * 说明：
 * 作者：李坤
 * 时间：3/12/20
 */
public class FztsNsrxxVO {
    private String nsrmc;
    @Dict("flglcd")
    private String gllb;
    @Dict("sf_num")
    private String wzhqy;
    @Dict("bazt")
    private String bazt;
    @Dict("nsrzt")
    private String qyzt;
    @Dict("qylx_dm")
    private String qylx;

    private String swjgdm;

    private String cpcode;
    @JsonIgnore
    private String djxh;

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getGllb() {
        return gllb;
    }

    public void setGllb(String gllb) {
        this.gllb = gllb;
    }

    public String getWzhqy() {
        return wzhqy;
    }

    public void setWzhqy(String wzhqy) {
        this.wzhqy = wzhqy;
    }

    public String getBazt() {
        return bazt;
    }

    public void setBazt(String bazt) {
        this.bazt = bazt;
    }

    public String getQyzt() {
        return qyzt;
    }

    public void setQyzt(String qyzt) {
        this.qyzt = qyzt;
    }

    public String getQylx() {
        return qylx;
    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getCpcode() {
        return cpcode;
    }

    public void setCpcode(String cpcode) {
        this.cpcode = cpcode;
    }
}
