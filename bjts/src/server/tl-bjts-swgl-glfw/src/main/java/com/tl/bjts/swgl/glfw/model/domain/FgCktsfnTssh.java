package com.tl.bjts.swgl.glfw.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "TL_ADMIN.FG_CKTSFN_TSSH")
public class FgCktsfnTssh implements Serializable {
    @Id
    @Column(name = "PZXH_CKTS")
    private String pzxhCkts;

    @Id
    @Column(name = "ZSXM_DM")
    private String zsxmDm;

    @Id
    @Column(name = "SJLY")
    private String sjly;

    @Column(name = "YT_AMT")
    private BigDecimal ytAmt;

    @Column(name = "SB_YM")
    private String sbYm;

    @Column(name = "SB_PC")
    private String sbPc;

    @Column(name = "QYHGDM")
    private String qyhgdm;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "NSRMC")
    private String nsrmc;

    @Column(name = "YZHYY_CODE")
    private String yzhyyCode;

    @Column(name = "YZH_REASON")
    private String yzhReason;

    @Column(name = "NOTE")
    private String note;

    @Column(name = "XYZ_FLAG")
    private String xyzFlag;

    @Column(name = "XYZ_DATE")
    private Date xyzDate;

    @Column(name = "XH_FLAG")
    private String xhFlag;

    @Column(name = "XH_DATE")
    private Date xhDate;

    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Column(name = "UUID")
    private String uuid;

    @Column(name = "OP_DATE")
    private Date opDate;

    @Column(name = "SJTB_DATE")
    private Date sjtbDate;

    @Column(name = "DZJG")
    private String dzjg;

    private static final long serialVersionUID = 1L;

    /**
     * @return PZXH_CKTS
     */
    public String getPzxhCkts() {
        return pzxhCkts;
    }

    /**
     * @param pzxhCkts
     */
    public void setPzxhCkts(String pzxhCkts) {
        this.pzxhCkts = pzxhCkts == null ? null : pzxhCkts.trim();
    }

    /**
     * @return ZSXM_DM
     */
    public String getZsxmDm() {
        return zsxmDm;
    }

    /**
     * @param zsxmDm
     */
    public void setZsxmDm(String zsxmDm) {
        this.zsxmDm = zsxmDm == null ? null : zsxmDm.trim();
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
     * @return YT_AMT
     */
    public BigDecimal getYtAmt() {
        return ytAmt;
    }

    /**
     * @param ytAmt
     */
    public void setYtAmt(BigDecimal ytAmt) {
        this.ytAmt = ytAmt;
    }

    /**
     * @return SB_YM
     */
    public String getSbYm() {
        return sbYm;
    }

    /**
     * @param sbYm
     */
    public void setSbYm(String sbYm) {
        this.sbYm = sbYm == null ? null : sbYm.trim();
    }

    /**
     * @return SB_PC
     */
    public String getSbPc() {
        return sbPc;
    }

    /**
     * @param sbPc
     */
    public void setSbPc(String sbPc) {
        this.sbPc = sbPc == null ? null : sbPc.trim();
    }

    /**
     * @return QYHGDM
     */
    public String getQyhgdm() {
        return qyhgdm;
    }

    /**
     * @param qyhgdm
     */
    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm == null ? null : qyhgdm.trim();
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
     * @return YZHYY_CODE
     */
    public String getYzhyyCode() {
        return yzhyyCode;
    }

    /**
     * @param yzhyyCode
     */
    public void setYzhyyCode(String yzhyyCode) {
        this.yzhyyCode = yzhyyCode == null ? null : yzhyyCode.trim();
    }

    /**
     * @return YZH_REASON
     */
    public String getYzhReason() {
        return yzhReason;
    }

    /**
     * @param yzhReason
     */
    public void setYzhReason(String yzhReason) {
        this.yzhReason = yzhReason == null ? null : yzhReason.trim();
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
     * @return XYZ_FLAG
     */
    public String getXyzFlag() {
        return xyzFlag;
    }

    /**
     * @param xyzFlag
     */
    public void setXyzFlag(String xyzFlag) {
        this.xyzFlag = xyzFlag == null ? null : xyzFlag.trim();
    }

    /**
     * @return XYZ_DATE
     */
    public Date getXyzDate() {
        return xyzDate;
    }

    /**
     * @param xyzDate
     */
    public void setXyzDate(Date xyzDate) {
        this.xyzDate = xyzDate;
    }

    /**
     * @return XH_FLAG
     */
    public String getXhFlag() {
        return xhFlag;
    }

    /**
     * @param xhFlag
     */
    public void setXhFlag(String xhFlag) {
        this.xhFlag = xhFlag == null ? null : xhFlag.trim();
    }

    /**
     * @return XH_DATE
     */
    public Date getXhDate() {
        return xhDate;
    }

    /**
     * @param xhDate
     */
    public void setXhDate(Date xhDate) {
        this.xhDate = xhDate;
    }

    /**
     * @return SWJG_DM
     */
    public String getSwjgDm() {
        return swjgDm;
    }

    /**
     * @param swjgDm
     */
    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm == null ? null : swjgDm.trim();
    }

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
     * @return OP_DATE
     */
    public Date getOpDate() {
        return opDate;
    }

    /**
     * @param opDate
     */
    public void setOpDate(Date opDate) {
        this.opDate = opDate;
    }

    /**
     * @return SJTB_DATE
     */
    public Date getSjtbDate() {
        return sjtbDate;
    }

    /**
     * @param sjtbDate
     */
    public void setSjtbDate(Date sjtbDate) {
        this.sjtbDate = sjtbDate;
    }

    /**
     * @return DZJG
     */
    public String getDzjg() {
        return dzjg;
    }

    /**
     * @param dzjg
     */
    public void setDzjg(String dzjg) {
        this.dzjg = dzjg == null ? null : dzjg.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", pzxhCkts=").append(pzxhCkts);
        sb.append(", zsxmDm=").append(zsxmDm);
        sb.append(", sjly=").append(sjly);
        sb.append(", ytAmt=").append(ytAmt);
        sb.append(", sbYm=").append(sbYm);
        sb.append(", sbPc=").append(sbPc);
        sb.append(", qyhgdm=").append(qyhgdm);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", nsrmc=").append(nsrmc);
        sb.append(", yzhyyCode=").append(yzhyyCode);
        sb.append(", yzhReason=").append(yzhReason);
        sb.append(", note=").append(note);
        sb.append(", xyzFlag=").append(xyzFlag);
        sb.append(", xyzDate=").append(xyzDate);
        sb.append(", xhFlag=").append(xhFlag);
        sb.append(", xhDate=").append(xhDate);
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", uuid=").append(uuid);
        sb.append(", opDate=").append(opDate);
        sb.append(", sjtbDate=").append(sjtbDate);
        sb.append(", dzjg=").append(dzjg);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}