package com.tl.bjts.swgl.cxfw.model.dto;

import com.tl.common.ext.model.BaseListDTO;

import java.util.Date;

/**
 * 作者:     zhouxi
 * 创建时间： 2019-12-17
 * 描述：     未申报报关单查询
 */
public class WsbbgdCxDTO extends BaseListDTO {

    private String bgd_no;

    private String qydm;

    private String ym;

    private String cmcode;

    private Date  ckrqq;

    private Date  ckrqz;

    private String swjgdm;

    public String getBgd_no() {
        return bgd_no;
    }

    public void setBgd_no(String bgd_no) {
        this.bgd_no = bgd_no;
    }

    public String getQydm() {
        return qydm;
    }

    public void setQydm(String qydm) {
        this.qydm = qydm;
    }

    public String getYm() {
        return ym;
    }

    public void setYm(String ym) {
        this.ym = ym;
    }

    public String getCmcode() {
        return cmcode;
    }

    public void setCmcode(String cmcode) {
        this.cmcode = cmcode;
    }

    public Date getCkrqq() {
        return ckrqq;
    }

    public void setCkrqq(Date ckrqq) {
        this.ckrqq = ckrqq;
    }

    public Date getCkrqz() {
        return ckrqz;
    }

    public void setCkrqz(Date ckrqz) {
        this.ckrqz = ckrqz;
    }

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }
}
