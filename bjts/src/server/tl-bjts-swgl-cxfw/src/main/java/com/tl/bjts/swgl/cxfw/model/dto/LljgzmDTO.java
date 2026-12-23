package com.tl.bjts.swgl.cxfw.model.dto;

import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.model.BaseListDTO;

import java.util.Date;

public class LljgzmDTO extends BaseListDTO {
    private String swjgdm ; //主管税务机关代码  |
    private String hgdm ; //海关代码  |
    private String shxydm ; // 社会信用代码    |
    private String nsrmc     ; // 企业名称    |
    private String sbrqq ; //申报年月起  |
    private String sbrqz ; // 申报年月止    |
    private String lldjzmno ; //来料登记册号  |
    private String sbzmno ; //申报证明号  |
    @Dict("sf_num")
    private String yhxbz ; //已核销标志  |
    @Dict("qylx_dm")
    private String qylx;
    private String qxdm;

    public String getQxdm() {
        return qxdm;
    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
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

    public String getHgdm() {
        return hgdm;
    }

    public void setHgdm(String hgdm) {
        this.hgdm = hgdm;
    }

    public String getShxydm() {
        return shxydm;
    }

    public void setShxydm(String shxydm) {
        this.shxydm = shxydm;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getSbrqq() {
        return sbrqq;
    }

    public void setSbrqq(String sbrqq) {
        this.sbrqq = sbrqq;
    }

    public String getSbrqz() {
        return sbrqz;
    }

    public void setSbrqz(String sbrqz) {
        this.sbrqz = sbrqz;
    }

    public String getLldjzmno() {
        return lldjzmno;
    }

    public void setLldjzmno(String lldjzmno) {
        this.lldjzmno = lldjzmno;
    }

    public String getSbzmno() {
        return sbzmno;
    }

    public void setSbzmno(String sbzmno) {
        this.sbzmno = sbzmno;
    }

    public String getYhxbz() {
        return yhxbz;
    }

    public void setYhxbz(String yhxbz) {
        this.yhxbz = yhxbz;
    }
}
