package com.tl.bjts.swgl.glfw.model.dto;

import com.tl.bjts.swgl.glfw.model.domain.JkglPzJkmModel;
import com.tl.common.ext.model.BaseListDTO;

import java.util.List;

/**
 * @author: Mamf
 * @date: 2022/6/9
 * @description
 */
public class JkglZbglDTO extends BaseListDTO{

    private String qxdm;

    private String dsId;
    private String tablename;
    private String fieldname;


    private String zbuCname;
    private String ywflDm;


    private String zbCname;
    private String applyHy;
    private String applyQy;
    private String refreshCycle;
    private String yxbz;

    private String zbId;


    /**
     * 企业健康码查询参数
     */
    private String djxh;
    private String swjg_dm;
    private String qybs;
    private String ckqylx;
    private String glcd;
    private String djzclx;
    private String hy;


    /**
     * 健康码配置保存
     */
    private List<JkglPzJkmModel> sc;
    private List<JkglPzJkmModel> wm;

    public List<JkglPzJkmModel> getSc() {
        return this.sc;

    }

    public void setSc(List<JkglPzJkmModel> sc) {
        this.sc = sc;
    }

    public List<JkglPzJkmModel> getWm() {
        return this.wm;

    }

    public void setWm(List<JkglPzJkmModel> wm) {
        this.wm = wm;
    }

    public String getDjxh() {
        return this.djxh;

    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getQxdm() {
        return this.qxdm;

    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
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

    public String getCkqylx() {
        return this.ckqylx;

    }

    public void setCkqylx(String ckqylx) {
        this.ckqylx = ckqylx;
    }

    public String getGlcd() {
        return this.glcd;

    }

    public void setGlcd(String glcd) {
        this.glcd = glcd;
    }

    public String getDjzclx() {
        return this.djzclx;

    }

    public void setDjzclx(String djzclx) {
        this.djzclx = djzclx;
    }

    public String getHy() {
        return this.hy;

    }

    public void setHy(String hy) {
        this.hy = hy;
    }

    public String getZbId() {
        return this.zbId;

    }

    public void setZbId(String zbId) {
        this.zbId = zbId;
    }

    public String getZbCname() {
        return this.zbCname;

    }

    public void setZbCname(String zbCname) {
        this.zbCname = zbCname;
    }

    public String getApplyHy() {
        return this.applyHy;

    }

    public void setApplyHy(String applyHy) {
        this.applyHy = applyHy;
    }

    public String getApplyQy() {
        return this.applyQy;

    }

    public void setApplyQy(String applyQy) {
        this.applyQy = applyQy;
    }

    public String getRefreshCycle() {
        return this.refreshCycle;

    }

    public void setRefreshCycle(String refreshCycle) {
        this.refreshCycle = refreshCycle;
    }

    public String getYxbz() {
        return this.yxbz;

    }

    public void setYxbz(String yxbz) {
        this.yxbz = yxbz;
    }

    public String getZbuCname() {
        return this.zbuCname;

    }

    public void setZbuCname(String zbuCname) {
        this.zbuCname = zbuCname;
    }

    public String getYwflDm() {
        return this.ywflDm;

    }

    public void setYwflDm(String ywflDm) {
        this.ywflDm = ywflDm;
    }

    public String getDsId() {
        return this.dsId;

    }

    public void setDsId(String dsId) {
        this.dsId = dsId;
    }

    public String getTablename() {
        return this.tablename;

    }

    public void setTablename(String tablename) {
        this.tablename = tablename;
    }

    public String getFieldname() {
        return this.fieldname;

    }

    public void setFieldname(String fieldname) {
        this.fieldname = fieldname;
    }
}
