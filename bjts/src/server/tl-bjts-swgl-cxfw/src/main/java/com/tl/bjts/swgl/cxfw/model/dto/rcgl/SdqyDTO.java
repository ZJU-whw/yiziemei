package com.tl.bjts.swgl.cxfw.model.dto.rcgl;

import com.tl.common.ext.model.BaseListDTO;

import java.util.Date;

/**
 * @description 试点企业参数对象
 * @author: Mamf
 * @date: 2024/10/16 18:44
 */
public class SdqyDTO extends BaseListDTO{

    private String swjgdm;

    private String nsrsbh;

    private String nsrmc;

    private String qxdm;

    private Date sbrqq ; //申报日期起
    private Date sbrqz ; // 申报日期止

    public Date getSbrqz() {
        return this.sbrqz;

    }

    public void setSbrqz(Date sbrqz) {
        this.sbrqz = sbrqz;
    }

    public Date getSbrqq() {
        return this.sbrqq;

    }

    public void setSbrqq(Date sbrqq) {
        this.sbrqq = sbrqq;
    }

    public String getQxdm() {
        return this.qxdm;

    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    public String getSwjgdm() {
        return this.swjgdm;

    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getNsrsbh() {
        return this.nsrsbh;

    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getNsrmc() {
        return this.nsrmc;

    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }
}
