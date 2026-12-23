package com.tl.bjts.swgl.glfw.model.dto;

import com.tl.common.ext.model.BaseListDTO;

import java.util.List;

/**
 * @author: Mamf
 * @date: 2022/6/7
 * @description
 */
public class YwyBashDTO extends BaseListDTO{

    private String swjg_dm;
    private String qybs;
    private String zjhm;
    private String xm;
    private String status;
    private String phone;
    private String bazt;  // 0未备案 1备案中 2已备案 3备案退回

    private String zfbz;
    private String sjqyhs;
    private String sffxywy;

    /**
     * 批量审核确认查询参数
     */
    private String nsrsbh;
    private String qyhgdm;
    private String nsrmc;


    /**
     * 批量审核确认、退回操作参数
     */
    private List<String> qyhgs;
    private List<String> ywyids;
    private String flag;  //	1、确认 0、退回

    private String thyy;

    public String getThyy() {
        return thyy;
    }

    public void setThyy(String thyy) {
        this.thyy = thyy;
    }

    public String getBazt() {
        return this.bazt;

    }

    public void setBazt(String bazt) {
        this.bazt = bazt;
    }

    public List<String> getQyhgs() {
        return this.qyhgs;

    }

    public void setQyhgs(List<String> qyhgs) {
        this.qyhgs = qyhgs;
    }

    public List<String> getYwyids() {
        return this.ywyids;

    }

    public void setYwyids(List<String> ywyids) {
        this.ywyids = ywyids;
    }

    public String getFlag() {
        return this.flag;

    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public String getNsrsbh() {
        return this.nsrsbh;

    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getQyhgdm() {
        return this.qyhgdm;

    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getNsrmc() {
        return this.nsrmc;

    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getSwjg_dm() {
        return this.swjg_dm;

    }

    public void setSwjg_dm(String swjg_dm) {
        this.swjg_dm = swjg_dm;
    }

    public String getQybs() {
        return this.qybs;

    }

    public void setQybs(String qybs) {
        this.qybs = qybs;
    }

    public String getZjhm() {
        return this.zjhm;

    }

    public void setZjhm(String zjhm) {
        this.zjhm = zjhm;
    }

    public String getXm() {
        return this.xm;

    }

    public void setXm(String xm) {
        this.xm = xm;
    }

    public String getStatus() {
        return this.status;

    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPhone() {
        return this.phone;

    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getZfbz() {
        return this.zfbz;

    }

    public void setZfbz(String zfbz) {
        this.zfbz = zfbz;
    }

    public String getSjqyhs() {
        return this.sjqyhs;

    }

    public void setSjqyhs(String sjqyhs) {
        this.sjqyhs = sjqyhs;
    }

    public String getSffxywy() {
        return this.sffxywy;

    }

    public void setSffxywy(String sffxywy) {
        this.sffxywy = sffxywy;
    }
}
