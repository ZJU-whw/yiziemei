package com.tl.bjts.swgl.glfw.model.vo.plan;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.glfw.model.domain.ZbTsjhxdWhModel;

import java.util.Date;

/**
 * @Author：Mamf
 * @Date: 2020/11/27.
 * @Description:
 */
public class ZbTsjhxdVo extends ZbTsjhxdWhModel {

    private String zbjgMc;

    private String whqx;

    private String lx;

    private String qxflag;
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date lrsj;
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date xgsj;

    public String getZbjgMc() {
        return this.zbjgMc;

    }

    public void setZbjgMc(String zbjgMc) {
        this.zbjgMc = zbjgMc;
    }

    public String getQxflag() {
        return this.qxflag;

    }

    public void setQxflag(String qxflag) {
        this.qxflag = qxflag;
    }

    public String getWhqx() {
        return this.whqx;

    }

    public void setWhqx(String whqx) {
        this.whqx = whqx;
    }

    public String getLx() {
        return this.lx;

    }

    public void setLx(String lx) {
        this.lx = lx;
    }

    @Override
    public Date getLrsj() {
        return lrsj;
    }

    @Override
    public void setLrsj(Date lrsj) {
        this.lrsj = lrsj;
    }

    @Override
    public Date getXgsj() {
        return xgsj;
    }

    @Override
    public void setXgsj(Date xgsj) {
        this.xgsj = xgsj;
    }
}
