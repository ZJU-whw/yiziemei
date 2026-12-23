package com.tl.bjts.swgl.dzba.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "EDOC_CATALOG_SECOND")
public class CatalogSecondProfile implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "DZDL")
    private String dzdl;

    @Column(name = "EDOC_TYPE")
    private String edocType;

    @Column(name = "EDOC_ID")
    private BigDecimal edocId;

    @Column(name = "EDOC_STATE")
    private String edocState;

    @Column(name = "EDOC_FLAG")
    private String edocFlag;

    @Column(name = "UPDATE_TIME")
    private Date updateTime;

    @Column(name = "EDOC_TYPE_SUB")
    private String edocTypeSub;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "ENTRY_ID")
    private String entryId;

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
     * @return EDOC_ID
     */
    public BigDecimal getEdocId() {
        return edocId;
    }

    /**
     * @param edocId
     */
    public void setEdocId(BigDecimal edocId) {
        this.edocId = edocId;
    }

    /**
     * @return EDOC_STATE
     */
    public String getEdocState() {
        return edocState;
    }

    /**
     * @param edocState
     */
    public void setEdocState(String edocState) {
        this.edocState = edocState == null ? null : edocState.trim();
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
     * @return UPDATE_TIME
     */
    public Date getUpdateTime() {
        return updateTime;
    }

    /**
     * @param updateTime
     */
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    /**
     * @return EDOC_TYPE_SUB
     */
    public String getEdocTypeSub() {
        return edocTypeSub;
    }

    /**
     * @param edocTypeSub
     */
    public void setEdocTypeSub(String edocTypeSub) {
        this.edocTypeSub = edocTypeSub == null ? null : edocTypeSub.trim();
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
     * @return ENTRY_ID
     */
    public String getEntryId() {
        return entryId;
    }

    /**
     * @param entryId
     */
    public void setEntryId(String entryId) {
        this.entryId = entryId == null ? null : entryId.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", dzdl=").append(dzdl);
        sb.append(", edocType=").append(edocType);
        sb.append(", edocId=").append(edocId);
        sb.append(", edocState=").append(edocState);
        sb.append(", edocFlag=").append(edocFlag);
        sb.append(", updateTime=").append(updateTime);
        sb.append(", edocTypeSub=").append(edocTypeSub);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", entryId=").append(entryId);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}