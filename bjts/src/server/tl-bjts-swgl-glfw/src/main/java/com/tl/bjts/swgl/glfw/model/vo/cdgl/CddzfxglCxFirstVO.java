package com.tl.bjts.swgl.glfw.model.vo.cdgl;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;

import java.util.Date;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-16
 * 描述：
 */
public class CddzfxglCxFirstVO {

    private String qyhgdm;
    private String nsrsbh;
    private String nsrmc;
    private String pzlx;
    @Dict("pzlx")
    private String pzlxMc;
    private String pzhm;
    private String cpcode;
    @Dict("fx_flag")
    private String fx_flag;
    private String op_user;
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date op_date;
    private String bz;

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getPzlx() {
        return pzlx;
    }

    public void setPzlx(String pzlx) {
        this.pzlx = pzlx;
    }

    public String getPzhm() {
        return pzhm;
    }

    public void setPzhm(String pzhm) {
        this.pzhm = pzhm;
    }

    public String getCpcode() {
        return cpcode;
    }

    public void setCpcode(String cpcode) {
        this.cpcode = cpcode;
    }

    public String getFx_flag() {
        return fx_flag;
    }

    public void setFx_flag(String fx_flag) {
        this.fx_flag = fx_flag;
    }

    public String getOp_user() {
        return op_user;
    }

    public void setOp_user(String op_user) {
        this.op_user = op_user;
    }

    public Date getOp_date() {
        return op_date;
    }

    public void setOp_date(Date op_date) {
        this.op_date = op_date;
    }

    public String getBz() {
        return bz;
    }

    public void setBz(String bz) {
        this.bz = bz;
    }

    public String getPzlxMc() {
        return pzlxMc;
    }

    public void setPzlxMc(String pzlxMc) {
        this.pzlxMc = pzlxMc;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }
}
