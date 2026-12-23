package com.tl.bjts.swgl.cxfw.model.domain;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "MSG_PUSH_DATA")
public class MsgPushDataModel implements Serializable {
    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "NSRMC")
    private String nsrmc;

    @Column(name = "BIZTYPE")
    private String biztype;

    @Column(name = "BIZKEY")
    private String bizkey;

    @Column(name = "QDSJ")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    private Date qdsj;

    @Column(name = "JZSJ")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    private Date jzsj;

    @Column(name = "YWBZ")
    private String ywbz;

    @Column(name = "SJTBSJ")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date sjtbsj;

    @Column(name = "TXCS")
    private BigDecimal txcs;

    @Column(name = "TXSJ")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    private Date txsj;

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
     * @return BIZTYPE
     */
    public String getBiztype() {
        return biztype;
    }

    /**
     * @param biztype
     */
    public void setBiztype(String biztype) {
        this.biztype = biztype == null ? null : biztype.trim();
    }

    /**
     * @return BIZKEY
     */
    public String getBizkey() {
        return bizkey;
    }

    /**
     * @param bizkey
     */
    public void setBizkey(String bizkey) {
        this.bizkey = bizkey == null ? null : bizkey.trim();
    }

    /**
     * @return QDSJ
     */
    public Date getQdsj() {
        return qdsj;
    }

    /**
     * @param qdsj
     */
    public void setQdsj(Date qdsj) {
        this.qdsj = qdsj;
    }

    /**
     * @return JZSJ
     */
    public Date getJzsj() {
        return jzsj;
    }

    /**
     * @param jzsj
     */
    public void setJzsj(Date jzsj) {
        this.jzsj = jzsj;
    }

    /**
     * @return YWBZ
     */
    public String getYwbz() {
        return ywbz;
    }

    /**
     * @param ywbz
     */
    public void setYwbz(String ywbz) {
        this.ywbz = ywbz == null ? null : ywbz.trim();
    }

    /**
     * @return SJTBSJ
     */
    public Date getSjtbsj() {
        return sjtbsj;
    }

    /**
     * @param sjtbsj
     */
    public void setSjtbsj(Date sjtbsj) {
        this.sjtbsj = sjtbsj;
    }

    /**
     * @return TXCS
     */
    public BigDecimal getTxcs() {
        return txcs;
    }

    /**
     * @param txcs
     */
    public void setTxcs(BigDecimal txcs) {
        this.txcs = txcs;
    }

    /**
     * @return TXSJ
     */
    public Date getTxsj() {
        return txsj;
    }

    /**
     * @param txsj
     */
    public void setTxsj(Date txsj) {
        this.txsj = txsj;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", nsrmc=").append(nsrmc);
        sb.append(", biztype=").append(biztype);
        sb.append(", bizkey=").append(bizkey);
        sb.append(", qdsj=").append(qdsj);
        sb.append(", jzsj=").append(jzsj);
        sb.append(", ywbz=").append(ywbz);
        sb.append(", sjtbsj=").append(sjtbsj);
        sb.append(", txcs=").append(txcs);
        sb.append(", txsj=").append(txsj);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}