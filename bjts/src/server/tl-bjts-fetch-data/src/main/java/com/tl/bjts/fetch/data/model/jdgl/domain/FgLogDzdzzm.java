package com.tl.bjts.fetch.data.model.jdgl.domain;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Table(name = "FG_LOG_DZDZZM")
public class FgLogDzdzzm implements Serializable {
    @Id
    @Column(name = "ID")
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "QYHGDM")
    private String qyhgdm;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "NSRMC")
    private String nsrmc;

    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Column(name = "CPCODE")
    private String cpcode;

    @Column(name = "ZMBH")
    private String zmbh;

    @Column(name = "DZLX")
    private String dzlx;

    @Column(name = "SBYM")
    private String sbym;

    @Column(name = "SBPC")
    private String sbpc;

    @Column(name = "ZCDYRQ")
    private Date zcdyrq;

    @Column(name = "BDCS")
    private Short bdcs;

    @Column(name = "BDRQ")
    private Date bdrq;

    @Column(name = "ZFBZ")
    private String zfbz;

    @Column(name = "ZFRQ")
    private Date zfrq;

    @Column(name = "ZFR")
    private String zfr;

    @Column(name = "CJRQ")
    private Date cjrq;

    @Column(name = "CJR")
    private String cjr;

    @Column(name = "QYLX")
    private String qylx;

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
     * @return ZMBH
     */
    public String getZmbh() {
        return zmbh;
    }

    /**
     * @param zmbh
     */
    public void setZmbh(String zmbh) {
        this.zmbh = zmbh == null ? null : zmbh.trim();
    }

    /**
     * @return DZLX
     */
    public String getDzlx() {
        return dzlx;
    }

    /**
     * @param dzlx
     */
    public void setDzlx(String dzlx) {
        this.dzlx = dzlx == null ? null : dzlx.trim();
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
     * @return ZCDYRQ
     */
    public Date getZcdyrq() {
        return zcdyrq;
    }

    /**
     * @param zcdyrq
     */
    public void setZcdyrq(Date zcdyrq) {
        this.zcdyrq = zcdyrq;
    }

    /**
     * @return BDCS
     */
    public Short getBdcs() {
        return bdcs;
    }

    /**
     * @param bdcs
     */
    public void setBdcs(Short bdcs) {
        this.bdcs = bdcs;
    }

    /**
     * @return BDRQ
     */
    public Date getBdrq() {
        return bdrq;
    }

    /**
     * @param bdrq
     */
    public void setBdrq(Date bdrq) {
        this.bdrq = bdrq;
    }

    /**
     * @return ZFBZ
     */
    public String getZfbz() {
        return zfbz;
    }

    /**
     * @param zfbz
     */
    public void setZfbz(String zfbz) {
        this.zfbz = zfbz == null ? null : zfbz.trim();
    }

    /**
     * @return ZFRQ
     */
    public Date getZfrq() {
        return zfrq;
    }

    /**
     * @param zfrq
     */
    public void setZfrq(Date zfrq) {
        this.zfrq = zfrq;
    }

    /**
     * @return ZFR
     */
    public String getZfr() {
        return zfr;
    }

    /**
     * @param zfr
     */
    public void setZfr(String zfr) {
        this.zfr = zfr == null ? null : zfr.trim();
    }

    /**
     * @return CJRQ
     */
    public Date getCjrq() {
        return cjrq;
    }

    /**
     * @param cjrq
     */
    public void setCjrq(Date cjrq) {
        this.cjrq = cjrq;
    }

    /**
     * @return CJR
     */
    public String getCjr() {
        return cjr;
    }

    /**
     * @param cjr
     */
    public void setCjr(String cjr) {
        this.cjr = cjr == null ? null : cjr.trim();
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

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", qyhgdm=").append(qyhgdm);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", nsrmc=").append(nsrmc);
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", cpcode=").append(cpcode);
        sb.append(", zmbh=").append(zmbh);
        sb.append(", dzlx=").append(dzlx);
        sb.append(", sbym=").append(sbym);
        sb.append(", sbpc=").append(sbpc);
        sb.append(", zcdyrq=").append(zcdyrq);
        sb.append(", bdcs=").append(bdcs);
        sb.append(", bdrq=").append(bdrq);
        sb.append(", zfbz=").append(zfbz);
        sb.append(", zfrq=").append(zfrq);
        sb.append(", zfr=").append(zfr);
        sb.append(", cjrq=").append(cjrq);
        sb.append(", cjr=").append(cjr);
        sb.append(", qylx=").append(qylx);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}