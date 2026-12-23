package com.tl.bjts.swgl.glfw.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "TL_ADMIN.FG_CKTSFN_DZ_JGB")
public class FgCktsfnDzJgb implements Serializable {
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "PZXH")
    private String pzxh;

    @Column(name = "ZSXM_DM")
    private String zsxmDm;

    @Column(name = "ZG_UUID")
    private String zgUuid;

    @Column(name = "SJLY")
    private String sjly;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "NSRMC")
    private String nsrmc;

    @Column(name = "YT_AMT")
    private BigDecimal ytAmt;

    @Column(name = "SB_YM")
    private String sbYm;

    @Column(name = "SB_PC")
    private String sbPc;

    @Column(name = "XH_FLAG")
    private String xhFlag;

    @Column(name = "XH_DATE")
    private Date xhDate;

    @Column(name = "OP_DATE")
    private Date opDate;

    @Column(name = "ZG_SE")
    private BigDecimal zgSe;

    @Column(name = "ZG_SJYJSE")
    private BigDecimal zgSjyjse;

    @Column(name = "ZG_RKSE")
    private BigDecimal zgRkse;

    @Column(name = "ZG_OP_DATE")
    private Date zgOpDate;

    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Column(name = "DZJG")
    private String dzjg;

    @Column(name = "DZ_DATE")
    private Date dzDate;

    @Column(name = "CLBZ")
    private String clbz;

    @Column(name = "CL_USER")
    private String clUser;

    @Column(name = "CL_DATE")
    private Date clDate;

    @Column(name = "CLYJ")
    private String clyj;

    private static final long serialVersionUID = 1L;

    /**
     * @return ID
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return PZXH
     */
    public String getPzxh() {
        return pzxh;
    }

    /**
     * @param pzxh
     */
    public void setPzxh(String pzxh) {
        this.pzxh = pzxh == null ? null : pzxh.trim();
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
     * @return ZG_UUID
     */
    public String getZgUuid() {
        return zgUuid;
    }

    /**
     * @param zgUuid
     */
    public void setZgUuid(String zgUuid) {
        this.zgUuid = zgUuid == null ? null : zgUuid.trim();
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
     * @return ZG_SE
     */
    public BigDecimal getZgSe() {
        return zgSe;
    }

    /**
     * @param zgSe
     */
    public void setZgSe(BigDecimal zgSe) {
        this.zgSe = zgSe;
    }

    /**
     * @return ZG_SJYJSE
     */
    public BigDecimal getZgSjyjse() {
        return zgSjyjse;
    }

    /**
     * @param zgSjyjse
     */
    public void setZgSjyjse(BigDecimal zgSjyjse) {
        this.zgSjyjse = zgSjyjse;
    }

    /**
     * @return ZG_RKSE
     */
    public BigDecimal getZgRkse() {
        return zgRkse;
    }

    /**
     * @param zgRkse
     */
    public void setZgRkse(BigDecimal zgRkse) {
        this.zgRkse = zgRkse;
    }

    /**
     * @return ZG_OP_DATE
     */
    public Date getZgOpDate() {
        return zgOpDate;
    }

    /**
     * @param zgOpDate
     */
    public void setZgOpDate(Date zgOpDate) {
        this.zgOpDate = zgOpDate;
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

    /**
     * @return DZ_DATE
     */
    public Date getDzDate() {
        return dzDate;
    }

    /**
     * @param dzDate
     */
    public void setDzDate(Date dzDate) {
        this.dzDate = dzDate;
    }

    /**
     * @return CLBZ
     */
    public String getClbz() {
        return clbz;
    }

    /**
     * @param clbz
     */
    public void setClbz(String clbz) {
        this.clbz = clbz == null ? null : clbz.trim();
    }

    /**
     * @return CL_USER
     */
    public String getClUser() {
        return clUser;
    }

    /**
     * @param clUser
     */
    public void setClUser(String clUser) {
        this.clUser = clUser == null ? null : clUser.trim();
    }

    /**
     * @return CL_DATE
     */
    public Date getClDate() {
        return clDate;
    }

    /**
     * @param clDate
     */
    public void setClDate(Date clDate) {
        this.clDate = clDate;
    }

    /**
     * @return CLYJ
     */
    public String getClyj() {
        return clyj;
    }

    /**
     * @param clyj
     */
    public void setClyj(String clyj) {
        this.clyj = clyj == null ? null : clyj.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", pzxh=").append(pzxh);
        sb.append(", zsxmDm=").append(zsxmDm);
        sb.append(", zgUuid=").append(zgUuid);
        sb.append(", sjly=").append(sjly);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", nsrmc=").append(nsrmc);
        sb.append(", ytAmt=").append(ytAmt);
        sb.append(", sbYm=").append(sbYm);
        sb.append(", sbPc=").append(sbPc);
        sb.append(", xhFlag=").append(xhFlag);
        sb.append(", xhDate=").append(xhDate);
        sb.append(", opDate=").append(opDate);
        sb.append(", zgSe=").append(zgSe);
        sb.append(", zgSjyjse=").append(zgSjyjse);
        sb.append(", zgRkse=").append(zgRkse);
        sb.append(", zgOpDate=").append(zgOpDate);
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", dzjg=").append(dzjg);
        sb.append(", dzDate=").append(dzDate);
        sb.append(", clbz=").append(clbz);
        sb.append(", clUser=").append(clUser);
        sb.append(", clDate=").append(clDate);
        sb.append(", clyj=").append(clyj);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}