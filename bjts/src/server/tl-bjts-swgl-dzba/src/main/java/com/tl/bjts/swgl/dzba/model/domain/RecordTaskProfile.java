package com.tl.bjts.swgl.dzba.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "EDOC_RECORD_TASK")
public class RecordTaskProfile implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "BAXH")
    private String baxh;

    @Column(name = "SBYWZL")
    private String sbywzl;

    @Column(name = "SBNYPC")
    private String sbnypc;

    @Column(name = "SBRQ")
    private Date sbrq;

    @Column(name = "DDRQ")
    private Date ddrq;

    @Column(name = "SLRQ")
    private Date slrq;

    @Column(name = "BAQX")
    private Date baqx;

    @Column(name = "BAZT")
    private String bazt;

    @Column(name = "BASJ")
    private Date basj;

    @Column(name = "JE_TOTAL")
    private BigDecimal jeTotal;

    @Column(name = "SE_TOTAL")
    private BigDecimal seTotal;

    @Column(name = "CREAT_TIME")
    private Date creatTime;

    @Column(name = "SBQX")
    private Date sbqx;

    @Column(name = "CKYWBS")
    private Integer ckywbs;

    @Column(name = "DZFS")
    private Integer dzfs;

    private static final long serialVersionUID = 1L;

    /**
     * @return ID
     */
    public BigDecimal getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(BigDecimal id) {
        this.id = id;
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
     * @return BAXH
     */
    public String getBaxh() {
        return baxh;
    }

    /**
     * @param baxh
     */
    public void setBaxh(String baxh) {
        this.baxh = baxh == null ? null : baxh.trim();
    }

    /**
     * @return SBYWZL
     */
    public String getSbywzl() {
        return sbywzl;
    }

    /**
     * @param sbywzl
     */
    public void setSbywzl(String sbywzl) {
        this.sbywzl = sbywzl == null ? null : sbywzl.trim();
    }

    /**
     * @return SBNYPC
     */
    public String getSbnypc() {
        return sbnypc;
    }

    /**
     * @param sbnypc
     */
    public void setSbnypc(String sbnypc) {
        this.sbnypc = sbnypc == null ? null : sbnypc.trim();
    }

    /**
     * @return SBRQ
     */
    public Date getSbrq() {
        return sbrq;
    }

    /**
     * @param sbrq
     */
    public void setSbrq(Date sbrq) {
        this.sbrq = sbrq;
    }

    /**
     * @return DDRQ
     */
    public Date getDdrq() {
        return ddrq;
    }

    /**
     * @param ddrq
     */
    public void setDdrq(Date ddrq) {
        this.ddrq = ddrq;
    }

    /**
     * @return SLRQ
     */
    public Date getSlrq() {
        return slrq;
    }

    /**
     * @param slrq
     */
    public void setSlrq(Date slrq) {
        this.slrq = slrq;
    }

    /**
     * @return BAQX
     */
    public Date getBaqx() {
        return baqx;
    }

    /**
     * @param baqx
     */
    public void setBaqx(Date baqx) {
        this.baqx = baqx;
    }

    /**
     * @return BAZT
     */
    public String getBazt() {
        return bazt;
    }

    /**
     * @param bazt
     */
    public void setBazt(String bazt) {
        this.bazt = bazt == null ? null : bazt.trim();
    }

    /**
     * @return BASJ
     */
    public Date getBasj() {
        return basj;
    }

    /**
     * @param basj
     */
    public void setBasj(Date basj) {
        this.basj = basj;
    }

    /**
     * @return JE_TOTAL
     */
    public BigDecimal getJeTotal() {
        return jeTotal;
    }

    /**
     * @param jeTotal
     */
    public void setJeTotal(BigDecimal jeTotal) {
        this.jeTotal = jeTotal;
    }

    /**
     * @return SE_TOTAL
     */
    public BigDecimal getSeTotal() {
        return seTotal;
    }

    /**
     * @param seTotal
     */
    public void setSeTotal(BigDecimal seTotal) {
        this.seTotal = seTotal;
    }

    /**
     * @return CREAT_TIME
     */
    public Date getCreatTime() {
        return creatTime;
    }

    /**
     * @param creatTime
     */
    public void setCreatTime(Date creatTime) {
        this.creatTime = creatTime;
    }

    /**
     * @return SBQX
     */
    public Date getSbqx() {
        return sbqx;
    }

    /**
     * @param sbqx
     */
    public void setSbqx(Date sbqx) {
        this.sbqx = sbqx;
    }

    /**
     * @return CKYWBS
     */
    public Integer getCkywbs() {
        return ckywbs;
    }

    /**
     * @param ckywbs
     */
    public void setCkywbs(Integer ckywbs) {
        this.ckywbs = ckywbs;
    }

    /**
     * @return DZFS
     */
    public Integer getDzfs() {
        return dzfs;
    }

    /**
     * @param dzfs
     */
    public void setDzfs(Integer dzfs) {
        this.dzfs = dzfs;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", baxh=").append(baxh);
        sb.append(", sbywzl=").append(sbywzl);
        sb.append(", sbnypc=").append(sbnypc);
        sb.append(", sbrq=").append(sbrq);
        sb.append(", ddrq=").append(ddrq);
        sb.append(", slrq=").append(slrq);
        sb.append(", baqx=").append(baqx);
        sb.append(", bazt=").append(bazt);
        sb.append(", basj=").append(basj);
        sb.append(", jeTotal=").append(jeTotal);
        sb.append(", seTotal=").append(seTotal);
        sb.append(", creatTime=").append(creatTime);
        sb.append(", sbqx=").append(sbqx);
        sb.append(", ckywbs=").append(ckywbs);
        sb.append(", dzfs=").append(dzfs);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}