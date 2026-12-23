package com.tl.bjts.swgl.cxfw.model.dto.cqwsb;

import com.tl.common.ext.model.BaseListDTO;

import java.util.List;

/**
 * @author: Mamf
 * @date: 2025-01-23
 * @description: 长期未申报业务参数对象
 */
public class CqWsbDTO extends BaseListDTO{

    private List<DjxhCkpzDTO> ckpzs;

    private String zmtbz;  //1征税/2免税

    private String swjgdm;

    private String qxswjgdm;

    private String jdxzDm;

    private String zgswjgks;

    private String qxdm;

    private String nsrsbh;

    private String qyhgdm;

    private String nsrmc;

    private String ckpzhm;

    private String ckrqQ;

    private String ckrqZ;

    private String cjrqQ;

    private String cjrqZ;

    private String jsrqQ;

    private String jsrqZ;

    private String djxh;

    private String qyqrzt;

    private String qyqrjg;

    private String qrrqQ;

    private String qrrqZ;

    private String swshzt;

    private String swshjg;

    private String shry;

    private String sfysb; //后期是否已申报

    private String czflag;

    private String fqsjQ;

    private String fqsjZ;

    private String qybs;

    private String type;  //统计类型，1、按税务机关、2、按企业汇总 3、按明细查询

    private String sjly; //1、系统 2、人工

    private String tsjsfs; //退税计算方式

    private List jgfsdm;  //监管方式代码

    private String jszt; //机审状态

    private String ckfphm;

    private String jhpzhm;

    private String tqbz;

    private String jsdm; //机审代码

    private String sbssq;

    private String jxzcssq;

    private String fjlx;

    private List<String> fjlxList;

    private String note;

    private String title;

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

    public String getNote() {
        return this.note;

    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getFjlx() {
        return this.fjlx;

    }

    public void setFjlx(String fjlx) {
        this.fjlx = fjlx;
    }

    public String getSbssq() {
        return this.sbssq;

    }

    public void setSbssq(String sbssq) {
        this.sbssq = sbssq;
    }

    public String getJxzcssq() {
        return this.jxzcssq;

    }

    public void setJxzcssq(String jxzcssq) {
        this.jxzcssq = jxzcssq;
    }

    public String getJsdm() {
        return this.jsdm;

    }

    public void setJsdm(String jsdm) {
        this.jsdm = jsdm;
    }

    public String getTqbz() {
        return this.tqbz;

    }

    public void setTqbz(String tqbz) {
        this.tqbz = tqbz;
    }

    public String getCkfphm() {
        return this.ckfphm;

    }

    public void setCkfphm(String ckfphm) {
        this.ckfphm = ckfphm;
    }

    public String getJhpzhm() {
        return this.jhpzhm;

    }

    public void setJhpzhm(String jhpzhm) {
        this.jhpzhm = jhpzhm;
    }

    public String getJszt() {
        return this.jszt;

    }

    public void setJszt(String jszt) {
        this.jszt = jszt;
    }

    public List getJgfsdm() {
        return this.jgfsdm;

    }

    public void setJgfsdm(List jgfsdm) {
        this.jgfsdm = jgfsdm;
    }

    public String getJsrqQ() {
        return this.jsrqQ;

    }

    public void setJsrqQ(String jsrqQ) {
        this.jsrqQ = jsrqQ;
    }

    public String getJsrqZ() {
        return this.jsrqZ;

    }

    public void setJsrqZ(String jsrqZ) {
        this.jsrqZ = jsrqZ;
    }

    public String getCjrqQ() {
        return this.cjrqQ;

    }

    public void setCjrqQ(String cjrqQ) {
        this.cjrqQ = cjrqQ;
    }

    public String getCjrqZ() {
        return this.cjrqZ;

    }

    public void setCjrqZ(String cjrqZ) {
        this.cjrqZ = cjrqZ;
    }

    public String getTsjsfs() {
        return this.tsjsfs;

    }

    public void setTsjsfs(String tsjsfs) {
        this.tsjsfs = tsjsfs;
    }

    public String getJdxzDm() {
        return this.jdxzDm;

    }

    public void setJdxzDm(String jdxzDm) {
        this.jdxzDm = jdxzDm;
    }

    public String getZgswjgks() {
        return this.zgswjgks;

    }

    public void setZgswjgks(String zgswjgks) {
        this.zgswjgks = zgswjgks;
    }

    public String getQxswjgdm() {
        return this.qxswjgdm;

    }

    public void setQxswjgdm(String qxswjgdm) {
        this.qxswjgdm = qxswjgdm;
    }

    public String getSjly() {
        return this.sjly;

    }

    public void setSjly(String sjly) {
        this.sjly = sjly;
    }

    public String getType() {
        return this.type;

    }

    public void setType(String type) {
        this.type = type;
    }

    public String getQybs() {
        return this.qybs;

    }

    public void setQybs(String qybs) {
        this.qybs = qybs;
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

    public String getCzflag() {
        return this.czflag;

    }

    public void setCzflag(String czflag) {
        this.czflag = czflag;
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
