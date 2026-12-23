package com.tl.bjts.swgl.dzba.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "EDOC_INDEX_RANGE")
public class IndexRangeProfile implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "BAXH")
    private String baxh;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "DZDL")
    private String dzdl;

    @Column(name = "EDOC_TYPE")
    private String edocType;

    @Column(name = "EDOC_FLAG")
    private String edocFlag;

    @Column(name = "CRTIME")
    private Date crtime;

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
     * @return DZDL
     */
    public String getDzdl() {
        return dzdl;
    }

    /**
     * @param dzdl
     */
    public void setDzdl(String dzdl) {
        this.dzdl = dzdl == null ? null : dzdl.trim();
    }

    /**
     * @return EDOC_TYPE
     */
    public String getEdocType() {
        return edocType;
    }

    /**
     * @param edocType
     */
    public void setEdocType(String edocType) {
        this.edocType = edocType == null ? null : edocType.trim();
    }

    /**
     * @return EDOC_FLAG
     */
    public String getEdocFlag() {
        return edocFlag;
    }

    /**
     * @param edocFlag
     */
    public void setEdocFlag(String edocFlag) {
        this.edocFlag = edocFlag == null ? null : edocFlag.trim();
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

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", baxh=").append(baxh);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", dzdl=").append(dzdl);
        sb.append(", edocType=").append(edocType);
        sb.append(", edocFlag=").append(edocFlag);
        sb.append(", crtime=").append(crtime);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}