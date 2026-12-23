package com.tl.bjts.swgl.cxfw.model.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.common.ext.annotation.ExcelSetting;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "ZJ_BJTS.CKTS_WBSJ_CKYZS")
public class CktsWbsjCkyzsModel implements Serializable {
    @Id
    @Column(name = "DJXH")
    private BigDecimal djxh;

    @ExcelSetting(colTitleName = "税务机关代码",isFirst = true)
    @Column(name = "TSSWJG_DM_1")
    private String tsswjgDm1;

    @ExcelSetting(colTitleName = "税务机关名称")
    @Column(name = "TSSWJG_MC")
    private String tsswjgMc;

    @ExcelSetting(colTitleName = "企业税号")
    @Column(name = "NSRSBH")
    private String nsrsbh;

    @ExcelSetting(colTitleName = "企业名称")
    @Column(name = "NSRMC")
    private String nsrmc;

    @Id
    @ExcelSetting(colTitleName = "出口报关单号")
    @Column(name = "CKBGDH")
    private String ckbgdh;

    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @Column(name = "RKRQ")
    private Date rkrq;

    @ExcelSetting(colTitleName = "出口日期")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @Column(name = "CKRQ_1")
    private Date ckrq1;

    @Column(name = "JGFS_DM")
    private String jgfsDm;

    @ExcelSetting(colTitleName = "出口商品编码")
    @Column(name = "CKSP_DM")
    private String ckspDm;

    @Column(name = "HGSPMC")
    private String hgspmc;

    @ExcelSetting(colTitleName = "美元离岸价")
    @Column(name = "MYLAJ")
    private BigDecimal mylaj;

    @ExcelSetting(colTitleName = "人民币离岸价")
    @Column(name = "RMBLAJ")
    private BigDecimal rmblaj;


    @Column(name = "SJLY")
    private String sjly;

    @Column(name = "XGR")
    private String xgr;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Column(name = "XGSJ")
    private Date xgsj;

    @Column(name = "REMARK")
    private String remark;


    private static final long serialVersionUID = 1L;

    /**
     * @return DJXH
     */
    public BigDecimal getDjxh() {
        return djxh;
    }

    /**
     * @param djxh
     */
    public void setDjxh(BigDecimal djxh) {
        this.djxh = djxh;
    }

    /**
     * @return CKBGDH
     */
    public String getCkbgdh() {
        return ckbgdh;
    }

    /**
     * @param ckbgdh
     */
    public void setCkbgdh(String ckbgdh) {
        this.ckbgdh = ckbgdh == null ? null : ckbgdh.trim();
    }

    /**
     * @return TSSWJG_DM_1
     */
    public String getTsswjgDm1() {
        return tsswjgDm1;
    }

    /**
     * @param tsswjgDm1
     */
    public void setTsswjgDm1(String tsswjgDm1) {
        this.tsswjgDm1 = tsswjgDm1 == null ? null : tsswjgDm1.trim();
    }

    /**
     * @return RKRQ
     */
    public Date getRkrq() {
        return rkrq;
    }

    /**
     * @param rkrq
     */
    public void setRkrq(Date rkrq) {
        this.rkrq = rkrq;
    }

    /**
     * @return CKRQ_1
     */
    public Date getCkrq1() {
        return ckrq1;
    }

    /**
     * @param ckrq1
     */
    public void setCkrq1(Date ckrq1) {
        this.ckrq1 = ckrq1;
    }

    /**
     * @return JGFS_DM
     */
    public String getJgfsDm() {
        return jgfsDm;
    }

    /**
     * @param jgfsDm
     */
    public void setJgfsDm(String jgfsDm) {
        this.jgfsDm = jgfsDm == null ? null : jgfsDm.trim();
    }

    /**
     * @return CKSP_DM
     */
    public String getCkspDm() {
        return ckspDm;
    }

    /**
     * @param ckspDm
     */
    public void setCkspDm(String ckspDm) {
        this.ckspDm = ckspDm == null ? null : ckspDm.trim();
    }

    /**
     * @return HGSPMC
     */
    public String getHgspmc() {
        return hgspmc;
    }

    /**
     * @param hgspmc
     */
    public void setHgspmc(String hgspmc) {
        this.hgspmc = hgspmc == null ? null : hgspmc.trim();
    }

    /**
     * @return RMBLAJ
     */
    public BigDecimal getRmblaj() {
        return rmblaj;
    }

    /**
     * @param rmblaj
     */
    public void setRmblaj(BigDecimal rmblaj) {
        this.rmblaj = rmblaj;
    }

    /**
     * @return MYLAJ
     */
    public BigDecimal getMylaj() {
        return mylaj;
    }

    /**
     * @param mylaj
     */
    public void setMylaj(BigDecimal mylaj) {
        this.mylaj = mylaj;
    }

    /**
     * @return SJLY
     */
    public String getSjly() {
        return sjly;
    }

    /**
     * @param sjly
     */
    public void setSjly(String sjly) {
        this.sjly = sjly == null ? null : sjly.trim();
    }

    /**
     * @return TSSWJG_MC
     */
    public String getTsswjgMc() {
        return tsswjgMc;
    }

    /**
     * @param tsswjgMc
     */
    public void setTsswjgMc(String tsswjgMc) {
        this.tsswjgMc = tsswjgMc == null ? null : tsswjgMc.trim();
    }

    /**
     * @return XGR
     */
    public String getXgr() {
        return xgr;
    }

    /**
     * @param xgr
     */
    public void setXgr(String xgr) {
        this.xgr = xgr == null ? null : xgr.trim();
    }

    /**
     * @return XGSJ
     */
    public Date getXgsj() {
        return xgsj;
    }

    /**
     * @param xgsj
     */
    public void setXgsj(Date xgsj) {
        this.xgsj = xgsj;
    }

    /**
     * @return REMARK
     */
    public String getRemark() {
        return remark;
    }

    /**
     * @param remark
     */
    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }

    /**
     * @return NSRSBH
     */
    public String getNsrsbh() {
        return nsrsbh;
    }

    /**
     * @param nsrsbh
     */
    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh == null ? null : nsrsbh.trim();
    }

    /**
     * @return NSRMC
     */
    public String getNsrmc() {
        return nsrmc;
    }

    /**
     * @param nsrmc
     */
    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc == null ? null : nsrmc.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", djxh=").append(djxh);
        sb.append(", ckbgdh=").append(ckbgdh);
        sb.append(", tsswjgDm1=").append(tsswjgDm1);
        sb.append(", rkrq=").append(rkrq);
        sb.append(", ckrq1=").append(ckrq1);
        sb.append(", jgfsDm=").append(jgfsDm);
        sb.append(", ckspDm=").append(ckspDm);
        sb.append(", hgspmc=").append(hgspmc);
        sb.append(", rmblaj=").append(rmblaj);
        sb.append(", mylaj=").append(mylaj);
        sb.append(", sjly=").append(sjly);
        sb.append(", tsswjgMc=").append(tsswjgMc);
        sb.append(", xgr=").append(xgr);
        sb.append(", xgsj=").append(xgsj);
        sb.append(", remark=").append(remark);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", nsrmc=").append(nsrmc);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}