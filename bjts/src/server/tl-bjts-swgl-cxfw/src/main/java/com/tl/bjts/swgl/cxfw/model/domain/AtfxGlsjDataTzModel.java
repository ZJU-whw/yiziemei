package com.tl.bjts.swgl.cxfw.model.domain;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Table(name = "ATFX_GLSJ_DATA_TZ")
public class AtfxGlsjDataTzModel implements Serializable {

    /**
     * UUID，主键
     */
    @Id
    @Column(name = "UUID")
    private String uuid;

    /**
     * 操作人员所属税务机关代码
     */
    @Column(name = "CZRY_SWJG_DM")
    private String czrySwjgDm;

    /**
     * 企业所属税务机关代码
     */
    @Column(name = "QY_SWJG_DM")
    private String qySwjgDm;

    /**
     * 登记序号
     */
    @Column(name = "DJXH")
    private String djxh;

    /**
     * 纳税人识别号
     */
    @Column(name = "NSRSBH")
    private String nsrsbh;

    /**
     * 纳税人名称
     */
    @Column(name = "NSRMC")
    private String nsrmc;

    /**
     * 出口货物退(免)税计算方法代码
     */
    @Column(name = "CKHWTMSJSFF_DM")
    private String ckhwtmsjsffDm;

    /**
     * 案头分析期起
     */
    @Column(name = "FXQQ")
    private Date fxqq;

    /**
     * 案头分析期止
     */
    @Column(name = "FXQZ")
    private Date fxqz;

    /**
     * 申请人代码
     */
    @Column(name = "SQR_DM")
    private String sqrDm;

    /**
     * 申请人名称
     */
    @Column(name = "SQR_MC")
    private String sqrMc;

    /**
     * 申请日期
     */
    @Column(name = "SQRQ")
    private Date sqrq;

    /**
     * 共同分析人员代码
     */
    @Column(name = "FXR2_DM")
    private String fxr2Dm;

    /**
     * 共同分析人员名称
     */
    @Column(name = "FXR2_MC")
    private String fxr2Mc;

    /**
     * 审批结果（1：同意；0：不同意）
     */
    @Column(name = "SPJG")
    private String spjg;

    /**
     * 审批意见（同意/不同意）
     */
    @Column(name = "SPYJ")
    private String spyj;

    /**
     * 审批人代码
     */
    @Column(name = "SPR_DM")
    private String sprDm;

    /**
     * 审批人名称
     */
    @Column(name = "SPR_MC")
    private String sprMc;

    /**
     * 审批日期
     */
    @Column(name = "SPRQ")
    private Date sprq;

    /**
     * 台账状态(110待审批、120数据准备、130案头分析、140出具报告、150已发放)
     */
    @Column(name = "TZZT")
    private String tzzt;

    /**
     * 完成日期
     */
    @Column(name = "WCRQ")
    private Date wcrq;

    /**
     * 创建人代码
     */
    @Column(name = "CJR_DM")
    private String cjrDm;

    /**
     * 创建人名称
     */
    @Column(name = "CJR_MC")
    private String cjrMc;

    /**
     * 备注
     */
    @Column(name = "NOTE")
    private String note;

    /**
     * 创建时间
     */
    @Column(name = "CRTIME")
    private Date crtime;

    /**
     * 更新时间
     */
    @Column(name = "UPTIME")
    private Date uptime;

    private static final long serialVersionUID = 1L;

    /**
     * @return UUID
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * @param uuid
     */
    public void setUuid(String uuid) {
        this.uuid = uuid == null ? null : uuid.trim();
    }

    /**
     * @return CZRY_SWJG_DM
     */
    public String getCzrySwjgDm() {
        return czrySwjgDm;
    }

    /**
     * @param czrySwjgDm
     */
    public void setCzrySwjgDm(String czrySwjgDm) {
        this.czrySwjgDm = czrySwjgDm == null ? null : czrySwjgDm.trim();
    }

    public String getQySwjgDm() {
        return qySwjgDm;
    }

    public void setQySwjgDm(String qySwjgDm) {
        this.qySwjgDm = qySwjgDm;
    }

    /**
     * @return DJXH
     */
    public String getDjxh() {
        return djxh;
    }

    /**
     * @param djxh
     */
    public void setDjxh(String djxh) {
        this.djxh = djxh == null ? null : djxh.trim();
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

    /**
     * @return CKHWTMSJSFF_DM
     */
    public String getCkhwtmsjsffDm() {
        return ckhwtmsjsffDm;
    }

    /**
     * @param ckhwtmsjsffDm
     */
    public void setCkhwtmsjsffDm(String ckhwtmsjsffDm) {
        this.ckhwtmsjsffDm = ckhwtmsjsffDm == null ? null : ckhwtmsjsffDm.trim();
    }

    /**
     * @return FXQQ
     */
    public Date getFxqq() {
        return fxqq;
    }

    /**
     * @param fxqq
     */
    public void setFxqq(Date fxqq) {
        this.fxqq = fxqq;
    }

    /**
     * @return FXQZ
     */
    public Date getFxqz() {
        return fxqz;
    }

    /**
     * @param fxqz
     */
    public void setFxqz(Date fxqz) {
        this.fxqz = fxqz;
    }

    /**
     * @return SQR_DM
     */
    public String getSqrDm() {
        return sqrDm;
    }

    /**
     * @param sqrDm
     */
    public void setSqrDm(String sqrDm) {
        this.sqrDm = sqrDm == null ? null : sqrDm.trim();
    }

    /**
     * @return SQR_MC
     */
    public String getSqrMc() {
        return sqrMc;
    }

    /**
     * @param sqrMc
     */
    public void setSqrMc(String sqrMc) {
        this.sqrMc = sqrMc == null ? null : sqrMc.trim();
    }

    /**
     * @return SQRQ
     */
    public Date getSqrq() {
        return sqrq;
    }

    /**
     * @param sqrq
     */
    public void setSqrq(Date sqrq) {
        this.sqrq = sqrq;
    }

    /**
     * @return FXR2_DM
     */
    public String getFxr2Dm() {
        return fxr2Dm;
    }

    /**
     * @param fxr2Dm
     */
    public void setFxr2Dm(String fxr2Dm) {
        this.fxr2Dm = fxr2Dm == null ? null : fxr2Dm.trim();
    }

    /**
     * @return FXR2_MC
     */
    public String getFxr2Mc() {
        return fxr2Mc;
    }

    /**
     * @param fxr2Mc
     */
    public void setFxr2Mc(String fxr2Mc) {
        this.fxr2Mc = fxr2Mc == null ? null : fxr2Mc.trim();
    }

    /**
     * @return SPJG
     */
    public String getSpjg() {
        return spjg;
    }

    /**
     * @param spjg
     */
    public void setSpjg(String spjg) {
        this.spjg = spjg == null ? null : spjg.trim();
    }

    /**
     * @return SPYJ
     */
    public String getSpyj() {
        return spyj;
    }

    /**
     * @param spyj
     */
    public void setSpyj(String spyj) {
        this.spyj = spyj == null ? null : spyj.trim();
    }

    /**
     * @return SPR_DM
     */
    public String getSprDm() {
        return sprDm;
    }

    /**
     * @param sprDm
     */
    public void setSprDm(String sprDm) {
        this.sprDm = sprDm == null ? null : sprDm.trim();
    }

    /**
     * @return SPR_MC
     */
    public String getSprMc() {
        return sprMc;
    }

    /**
     * @param sprMc
     */
    public void setSprMc(String sprMc) {
        this.sprMc = sprMc == null ? null : sprMc.trim();
    }

    /**
     * @return SPRQ
     */
    public Date getSprq() {
        return sprq;
    }

    /**
     * @param sprq
     */
    public void setSprq(Date sprq) {
        this.sprq = sprq;
    }

    /**
     * @return TZZT
     */
    public String getTzzt() {
        return tzzt;
    }

    /**
     * @param tzzt
     */
    public void setTzzt(String tzzt) {
        this.tzzt = tzzt == null ? null : tzzt.trim();
    }

    /**
     * @return WCRQ
     */
    public Date getWcrq() {
        return wcrq;
    }

    /**
     * @param wcrq
     */
    public void setWcrq(Date wcrq) {
        this.wcrq = wcrq;
    }

    /**
     * @return CJR_DM
     */
    public String getCjrDm() {
        return cjrDm;
    }

    /**
     * @param cjrDm
     */
    public void setCjrDm(String cjrDm) {
        this.cjrDm = cjrDm == null ? null : cjrDm.trim();
    }

    /**
     * @return CJR_MC
     */
    public String getCjrMc() {
        return cjrMc;
    }

    /**
     * @param cjrMc
     */
    public void setCjrMc(String cjrMc) {
        this.cjrMc = cjrMc == null ? null : cjrMc.trim();
    }

    /**
     * @return NOTE
     */
    public String getNote() {
        return note;
    }

    /**
     * @param note
     */
    public void setNote(String note) {
        this.note = note == null ? null : note.trim();
    }

    /**
     * @return CRTIME
     */
    public Date getCrtime() {
        return crtime;
    }

    /**
     * @param crtime
     */
    public void setCrtime(Date crtime) {
        this.crtime = crtime;
    }

    /**
     * @return UPTIME
     */
    public Date getUptime() {
        return uptime;
    }

    /**
     * @param uptime
     */
    public void setUptime(Date uptime) {
        this.uptime = uptime;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", uuid=").append(uuid);
        sb.append(", czrySwjgDm=").append(czrySwjgDm);
        sb.append(", qySwjgDm=").append(qySwjgDm);
        sb.append(", djxh=").append(djxh);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", nsrmc=").append(nsrmc);
        sb.append(", ckhwtmsjsffDm=").append(ckhwtmsjsffDm);
        sb.append(", fxqq=").append(fxqq);
        sb.append(", fxqz=").append(fxqz);
        sb.append(", sqrDm=").append(sqrDm);
        sb.append(", sqrMc=").append(sqrMc);
        sb.append(", sqrq=").append(sqrq);
        sb.append(", fxr2Dm=").append(fxr2Dm);
        sb.append(", fxr2Mc=").append(fxr2Mc);
        sb.append(", spjg=").append(spjg);
        sb.append(", spyj=").append(spyj);
        sb.append(", sprDm=").append(sprDm);
        sb.append(", sprMc=").append(sprMc);
        sb.append(", sprq=").append(sprq);
        sb.append(", tzzt=").append(tzzt);
        sb.append(", wcrq=").append(wcrq);
        sb.append(", cjrDm=").append(cjrDm);
        sb.append(", cjrMc=").append(cjrMc);
        sb.append(", note=").append(note);
        sb.append(", crtime=").append(crtime);
        sb.append(", uptime=").append(uptime);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}