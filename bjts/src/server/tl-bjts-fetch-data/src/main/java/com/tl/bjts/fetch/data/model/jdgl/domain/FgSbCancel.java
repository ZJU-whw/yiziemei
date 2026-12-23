package com.tl.bjts.fetch.data.model.jdgl.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "FG_SB_CANCEL")
public class FgSbCancel implements Serializable {
    @Id
    @Column(name = "LCSLID")
    private String lcslid;

    @Column(name = "QYHGDM")
    private String qyhgdm;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "NSRMC")
    private String nsrmc;

    @Column(name = "CPCODE")
    private String cpcode;

    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Column(name = "QYLX")
    private String qylx;

    @Column(name = "GLLB")
    private String gllb;

    @Column(name = "LC_ID")
    private String lcId;

    @Column(name = "SBYM")
    private String sbym;

    @Column(name = "SBPC")
    private String sbpc;

    @Column(name = "CKAMT_USD")
    private BigDecimal ckamtUsd;

    @Column(name = "TSJSJE")
    private BigDecimal tsjsje;

    @Column(name = "JLJGDJE")
    private BigDecimal jljgdje;

    @Column(name = "TSE_AMT")
    private BigDecimal tseAmt;

    @Column(name = "TSE_ZZS")
    private BigDecimal tseZzs;

    @Column(name = "TSE_XFS")
    private BigDecimal tseXfs;

    @Column(name = "MDSE")
    private BigDecimal mdse;

    @Column(name = "SL_DATE")
    private Date slDate;

    @Column(name = "SH_USER")
    private String shUser;

    @Column(name = "YJBZ")
    private String yjbz;

    @Column(name = "SJLY")
    private String sjly;

    @Column(name = "SQ_DATE")
    private Date sqDate;

    @Column(name = "SQ_REASON")
    private String sqReason;

    @Column(name = "SC_USER")
    private String scUser;

    @Column(name = "SC_REASON")
    private String scReason;

    @Column(name = "SC_DATE")
    private Date scDate;

    @Column(name = "TSE_ZH")
    private BigDecimal tseZh;

    @Column(name = "TSE_BY")
    private BigDecimal tseBy;

    @Column(name = "SJTB_BZ")
    private String sjtbBz;

    @Column(name = "SJTB_DATE")
    private Date sjtbDate;

    @Column(name = "CLBZ")
    private String clbz;

    @Column(name = "TQBZ")
    private String tqbz;

    @Column(name = "TQSJ")
    private Date tqsj;

    @Column(name = "TQCS")
    private Short tqcs;

    private static final long serialVersionUID = 1L;

    /**
     * @return LCSLID
     */
    public String getLcslid() {
        return lcslid;
    }

    /**
     * @param lcslid
     */
    public void setLcslid(String lcslid) {
        this.lcslid = lcslid == null ? null : lcslid.trim();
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
     * @return CPCODE
     */
    public String getCpcode() {
        return cpcode;
    }

    /**
     * @param cpcode
     */
    public void setCpcode(String cpcode) {
        this.cpcode = cpcode == null ? null : cpcode.trim();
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
     * @return QYLX
     */
    public String getQylx() {
        return qylx;
    }

    /**
     * @param qylx
     */
    public void setQylx(String qylx) {
        this.qylx = qylx == null ? null : qylx.trim();
    }

    /**
     * @return GLLB
     */
    public String getGllb() {
        return gllb;
    }

    /**
     * @param gllb
     */
    public void setGllb(String gllb) {
        this.gllb = gllb == null ? null : gllb.trim();
    }

    /**
     * @return LC_ID
     */
    public String getLcId() {
        return lcId;
    }

    /**
     * @param lcId
     */
    public void setLcId(String lcId) {
        this.lcId = lcId == null ? null : lcId.trim();
    }

    /**
     * @return SBYM
     */
    public String getSbym() {
        return sbym;
    }

    /**
     * @param sbym
     */
    public void setSbym(String sbym) {
        this.sbym = sbym == null ? null : sbym.trim();
    }

    /**
     * @return SBPC
     */
    public String getSbpc() {
        return sbpc;
    }

    /**
     * @param sbpc
     */
    public void setSbpc(String sbpc) {
        this.sbpc = sbpc == null ? null : sbpc.trim();
    }

    /**
     * @return CKAMT_USD
     */
    public BigDecimal getCkamtUsd() {
        return ckamtUsd;
    }

    /**
     * @param ckamtUsd
     */
    public void setCkamtUsd(BigDecimal ckamtUsd) {
        this.ckamtUsd = ckamtUsd;
    }

    /**
     * @return TSJSJE
     */
    public BigDecimal getTsjsje() {
        return tsjsje;
    }

    /**
     * @param tsjsje
     */
    public void setTsjsje(BigDecimal tsjsje) {
        this.tsjsje = tsjsje;
    }

    /**
     * @return JLJGDJE
     */
    public BigDecimal getJljgdje() {
        return jljgdje;
    }

    /**
     * @param jljgdje
     */
    public void setJljgdje(BigDecimal jljgdje) {
        this.jljgdje = jljgdje;
    }

    /**
     * @return TSE_AMT
     */
    public BigDecimal getTseAmt() {
        return tseAmt;
    }

    /**
     * @param tseAmt
     */
    public void setTseAmt(BigDecimal tseAmt) {
        this.tseAmt = tseAmt;
    }

    /**
     * @return TSE_ZZS
     */
    public BigDecimal getTseZzs() {
        return tseZzs;
    }

    /**
     * @param tseZzs
     */
    public void setTseZzs(BigDecimal tseZzs) {
        this.tseZzs = tseZzs;
    }

    /**
     * @return TSE_XFS
     */
    public BigDecimal getTseXfs() {
        return tseXfs;
    }

    /**
     * @param tseXfs
     */
    public void setTseXfs(BigDecimal tseXfs) {
        this.tseXfs = tseXfs;
    }

    /**
     * @return MDSE
     */
    public BigDecimal getMdse() {
        return mdse;
    }

    /**
     * @param mdse
     */
    public void setMdse(BigDecimal mdse) {
        this.mdse = mdse;
    }

    /**
     * @return SL_DATE
     */
    public Date getSlDate() {
        return slDate;
    }

    /**
     * @param slDate
     */
    public void setSlDate(Date slDate) {
        this.slDate = slDate;
    }

    /**
     * @return SH_USER
     */
    public String getShUser() {
        return shUser;
    }

    /**
     * @param shUser
     */
    public void setShUser(String shUser) {
        this.shUser = shUser == null ? null : shUser.trim();
    }

    /**
     * @return YJBZ
     */
    public String getYjbz() {
        return yjbz;
    }

    /**
     * @param yjbz
     */
    public void setYjbz(String yjbz) {
        this.yjbz = yjbz == null ? null : yjbz.trim();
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
     * @return SQ_DATE
     */
    public Date getSqDate() {
        return sqDate;
    }

    /**
     * @param sqDate
     */
    public void setSqDate(Date sqDate) {
        this.sqDate = sqDate;
    }

    /**
     * @return SQ_REASON
     */
    public String getSqReason() {
        return sqReason;
    }

    /**
     * @param sqReason
     */
    public void setSqReason(String sqReason) {
        this.sqReason = sqReason == null ? null : sqReason.trim();
    }

    /**
     * @return SC_USER
     */
    public String getScUser() {
        return scUser;
    }

    /**
     * @param scUser
     */
    public void setScUser(String scUser) {
        this.scUser = scUser == null ? null : scUser.trim();
    }

    /**
     * @return SC_REASON
     */
    public String getScReason() {
        return scReason;
    }

    /**
     * @param scReason
     */
    public void setScReason(String scReason) {
        this.scReason = scReason == null ? null : scReason.trim();
    }

    /**
     * @return SC_DATE
     */
    public Date getScDate() {
        return scDate;
    }

    /**
     * @param scDate
     */
    public void setScDate(Date scDate) {
        this.scDate = scDate;
    }

    /**
     * @return TSE_ZH
     */
    public BigDecimal getTseZh() {
        return tseZh;
    }

    /**
     * @param tseZh
     */
    public void setTseZh(BigDecimal tseZh) {
        this.tseZh = tseZh;
    }

    /**
     * @return TSE_BY
     */
    public BigDecimal getTseBy() {
        return tseBy;
    }

    /**
     * @param tseBy
     */
    public void setTseBy(BigDecimal tseBy) {
        this.tseBy = tseBy;
    }

    /**
     * @return SJTB_BZ
     */
    public String getSjtbBz() {
        return sjtbBz;
    }

    /**
     * @param sjtbBz
     */
    public void setSjtbBz(String sjtbBz) {
        this.sjtbBz = sjtbBz == null ? null : sjtbBz.trim();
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
     * @return TQBZ
     */
    public String getTqbz() {
        return tqbz;
    }

    /**
     * @param tqbz
     */
    public void setTqbz(String tqbz) {
        this.tqbz = tqbz == null ? null : tqbz.trim();
    }

    /**
     * @return TQSJ
     */
    public Date getTqsj() {
        return tqsj;
    }

    /**
     * @param tqsj
     */
    public void setTqsj(Date tqsj) {
        this.tqsj = tqsj;
    }

    /**
     * @return TQCS
     */
    public Short getTqcs() {
        return tqcs;
    }

    /**
     * @param tqcs
     */
    public void setTqcs(Short tqcs) {
        this.tqcs = tqcs;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", lcslid=").append(lcslid);
        sb.append(", qyhgdm=").append(qyhgdm);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", nsrmc=").append(nsrmc);
        sb.append(", cpcode=").append(cpcode);
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", qylx=").append(qylx);
        sb.append(", gllb=").append(gllb);
        sb.append(", lcId=").append(lcId);
        sb.append(", sbym=").append(sbym);
        sb.append(", sbpc=").append(sbpc);
        sb.append(", ckamtUsd=").append(ckamtUsd);
        sb.append(", tsjsje=").append(tsjsje);
        sb.append(", jljgdje=").append(jljgdje);
        sb.append(", tseAmt=").append(tseAmt);
        sb.append(", tseZzs=").append(tseZzs);
        sb.append(", tseXfs=").append(tseXfs);
        sb.append(", mdse=").append(mdse);
        sb.append(", slDate=").append(slDate);
        sb.append(", shUser=").append(shUser);
        sb.append(", yjbz=").append(yjbz);
        sb.append(", sjly=").append(sjly);
        sb.append(", sqDate=").append(sqDate);
        sb.append(", sqReason=").append(sqReason);
        sb.append(", scUser=").append(scUser);
        sb.append(", scReason=").append(scReason);
        sb.append(", scDate=").append(scDate);
        sb.append(", tseZh=").append(tseZh);
        sb.append(", tseBy=").append(tseBy);
        sb.append(", sjtbBz=").append(sjtbBz);
        sb.append(", sjtbDate=").append(sjtbDate);
        sb.append(", clbz=").append(clbz);
        sb.append(", tqbz=").append(tqbz);
        sb.append(", tqsj=").append(tqsj);
        sb.append(", tqcs=").append(tqcs);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}