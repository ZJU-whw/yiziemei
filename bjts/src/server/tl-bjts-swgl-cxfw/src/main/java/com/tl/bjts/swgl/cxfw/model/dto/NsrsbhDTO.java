package com.tl.bjts.swgl.cxfw.model.dto;

import com.tl.common.ext.model.BaseListDTO;

import java.util.Date;

public class NsrsbhDTO extends BaseListDTO{

    private String nsrsbh;

    private String swjgDm;

    private String biztype;

    private String qybs;

    private Date startTbDate;

    private Date endTbDate;

    public Date getStartTbDate() {
        return this.startTbDate;

    }

    public void setStartTbDate(Date startTbDate) {
        this.startTbDate = startTbDate;
    }

    public Date getEndTbDate() {
        return this.endTbDate;

    }

    public void setEndTbDate(Date endTbDate) {
        this.endTbDate = endTbDate;
    }

    public String getSwjgDm() {
        return this.swjgDm;

    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getBiztype() {
        return this.biztype;

    }

    public void setBiztype(String biztype) {
        this.biztype = biztype;
    }

    public String getQybs() {
        return this.qybs;

    }

    public void setQybs(String qybs) {
        this.qybs = qybs;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }
}
