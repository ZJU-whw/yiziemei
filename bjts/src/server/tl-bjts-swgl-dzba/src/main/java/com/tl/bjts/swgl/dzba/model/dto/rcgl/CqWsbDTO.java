package com.tl.bjts.swgl.dzba.model.dto.rcgl;

import com.tl.common.ext.model.BaseListDTO;

import java.util.List;

/**
 * @description 长期未申报业务参数对象
 * @author: Mamf
 * @date: 2024/12/30 13:36
 */
public class CqWsbDTO extends com.tl.bjts.swgl.dzba.model.dto.BaseListDTO {

    private List<DjxhCkpzDTO> ckpzs;

    private String zmtbz;  //1征税/2免税

    private String swjgdm;

    private String qxdm;

    private String nsrsbh;

    private String qyhgdm;

    private String nsrmc;

    private String ckpzhm;

    private String ckrqQ;

    private String ckrqZ;

    private String djxh;

    private String qyqrzt;
    private List<String> qyqrztList;

    private String qyqrjg;

    private String qrrqQ;

    private String qrrqZ;

    private String swshzt;
    //企业确认状态列表
    private List<String> swshztList;

    private String swshjg;

    private String shry;

    private String sfysb;

    private String czflag;

    private String fqsjQ;

    private String fqsjZ;

    private String qyqrFlag;

    private String filename;

    private String note;

    private String busitype;  //申报附件类型

    private String lcslid;  //附件申报流程

    private String title; //标题
    private String fjlx;
    private String bsytmsFlag; //不适用退免税正常 是：1 否:0
    private List<String> jgfsdm;

    public List<String> getJgfsdm() {
        return this.jgfsdm;

    }

    public void setJgfsdm(List<String> jgfsdm) {
        this.jgfsdm = jgfsdm;
    }

    public String getBsytmsFlag() {
        return this.bsytmsFlag;

    }

    public void setBsytmsFlag(String bsytmsFlag) {
        this.bsytmsFlag = bsytmsFlag;
    }

    //附件类型列表
    private List<String> fjlxList;

    public List<String> getQyqrztList() {
        return this.qyqrztList;

    }

    public void setQyqrztList(List<String> qyqrztList) {
        this.qyqrztList = qyqrztList;
    }

    public List<String> getSwshztList() {
        return this.swshztList;

    }

    public void setSwshztList(List<String> swshztList) {
        this.swshztList = swshztList;
    }

    public String getFjlx() {
        return this.fjlx;

    }

    public void setFjlx(String fjlx) {
        this.fjlx = fjlx;
    }

    public List<String> getFjlxList() {
        return this.fjlxList;

    }

    public void setFjlxList(List<String> fjlxList) {
        this.fjlxList = fjlxList;
    }

    public String getTitle() {
        return this.title;

    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLcslid() {
        return this.lcslid;

    }

    public void setLcslid(String lcslid) {
        this.lcslid = lcslid;
    }

    public String getBusitype() {
        return this.busitype;

    }

    public void setBusitype(String busitype) {
        this.busitype = busitype;
    }

    public String getFilename() {
        return this.filename;

    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public String getNote() {
        return this.note;

    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getCzflag() {
        return this.czflag;

    }

    public void setCzflag(String czflag) {
        this.czflag = czflag;
    }

    public String getQyqrFlag() {
        return this.qyqrFlag;

    }

    public void setQyqrFlag(String qyqrFlag) {
        this.qyqrFlag = qyqrFlag;
    }

    public String getFqsjQ() {
        return this.fqsjQ;

    }

    public void setFqsjQ(String fqsjQ) {
        this.fqsjQ = fqsjQ;
    }

    public String getFqsjZ() {
        return this.fqsjZ;

    }

    public void setFqsjZ(String fqsjZ) {
        this.fqsjZ = fqsjZ;
    }


    public String getQyqrzt() {
        return this.qyqrzt;

    }

    public void setQyqrzt(String qyqrzt) {
        this.qyqrzt = qyqrzt;
    }

    public String getQyqrjg() {
        return this.qyqrjg;

    }

    public void setQyqrjg(String qyqrjg) {
        this.qyqrjg = qyqrjg;
    }

    public String getQrrqQ() {
        return this.qrrqQ;

    }

    public void setQrrqQ(String qrrqQ) {
        this.qrrqQ = qrrqQ;
    }

    public String getQrrqZ() {
        return this.qrrqZ;

    }

    public void setQrrqZ(String qrrqZ) {
        this.qrrqZ = qrrqZ;
    }

    public String getSwshzt() {
        return this.swshzt;

    }

    public void setSwshzt(String swshzt) {
        this.swshzt = swshzt;
    }

    public String getSwshjg() {
        return this.swshjg;

    }

    public void setSwshjg(String swshjg) {
        this.swshjg = swshjg;
    }

    public String getShry() {
        return this.shry;

    }

    public void setShry(String shry) {
        this.shry = shry;
    }

    public String getSfysb() {
        return this.sfysb;

    }

    public void setSfysb(String sfysb) {
        this.sfysb = sfysb;
    }

    public List<DjxhCkpzDTO> getCkpzs() {
        return this.ckpzs;

    }

    public void setCkpzs(List<DjxhCkpzDTO> ckpzs) {
        this.ckpzs = ckpzs;
    }

    public String getDjxh() {
        return this.djxh;

    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getZmtbz() {
        return this.zmtbz;

    }

    public void setZmtbz(String zmtbz) {
        this.zmtbz = zmtbz;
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

    public String getCkpzhm() {
        return this.ckpzhm;

    }

    public void setCkpzhm(String ckpzhm) {
        this.ckpzhm = ckpzhm;
    }

    public String getCkrqQ() {
        return this.ckrqQ;

    }

    public void setCkrqQ(String ckrqQ) {
        this.ckrqQ = ckrqQ;
    }

    public String getCkrqZ() {
        return this.ckrqZ;

    }

    public void setCkrqZ(String ckrqZ) {
        this.ckrqZ = ckrqZ;
    }

    public static class DjxhCkpzDTO {

        private String djxh;

        private String ckbgdh;

        public String getDjxh() {
            return this.djxh;

        }

        public void setDjxh(String djxh) {
            this.djxh = djxh;
        }

        public String getCkbgdh() {
            return this.ckbgdh;

        }

        public void setCkbgdh(String ckbgdh) {
            this.ckbgdh = ckbgdh;
        }
    }
}
