package com.tl.bjts.swgl.dzba.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "EDOC_YJXX_DATA")
public class InspectYjxxProfile implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "HX_ID")
    private BigDecimal hxId;

    @Column(name = "HCLX")
    private String hclx;

    @Column(name = "YJ_SBID")
    private BigDecimal yjSbid;

    @Column(name = "YJ_ID")
    private BigDecimal yjId;

    @Column(name = "ZBCODE")
    private String zbcode;

    @Column(name = "YJ_RECORD")
    private String yjRecord;

    @Column(name = "YJ_OBJECT")
    private String yjObject;

    @Column(name = "YJ_MSG")
    private String yjMsg;

    @Column(name = "YJ_TIME")
    private Date yjTime;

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
     * @return HX_ID
     */
    public BigDecimal getHxId() {
        return hxId;
    }

    /**
     * @param hxId
     */
    public void setHxId(BigDecimal hxId) {
        this.hxId = hxId;
    }

    /**
     * @return HCLX
     */
    public String getHclx() {
        return hclx;
    }

    /**
     * @param hclx
     */
    public void setHclx(String hclx) {
        this.hclx = hclx == null ? null : hclx.trim();
    }

    /**
     * @return YJ_SBID
     */
    public BigDecimal getYjSbid() {
        return yjSbid;
    }

    /**
     * @param yjSbid
     */
    public void setYjSbid(BigDecimal yjSbid) {
        this.yjSbid = yjSbid;
    }

    /**
     * @return YJ_ID
     */
    public BigDecimal getYjId() {
        return yjId;
    }

    /**
     * @param yjId
     */
    public void setYjId(BigDecimal yjId) {
        this.yjId = yjId;
    }

    /**
     * @return ZBCODE
     */
    public String getZbcode() {
        return zbcode;
    }

    /**
     * @param zbcode
     */
    public void setZbcode(String zbcode) {
        this.zbcode = zbcode == null ? null : zbcode.trim();
    }

    /**
     * @return YJ_RECORD
     */
    public String getYjRecord() {
        return yjRecord;
    }

    /**
     * @param yjRecord
     */
    public void setYjRecord(String yjRecord) {
        this.yjRecord = yjRecord == null ? null : yjRecord.trim();
    }

    /**
     * @return YJ_OBJECT
     */
    public String getYjObject() {
        return yjObject;
    }

    /**
     * @param yjObject
     */
    public void setYjObject(String yjObject) {
        this.yjObject = yjObject == null ? null : yjObject.trim();
    }

    /**
     * @return YJ_MSG
     */
    public String getYjMsg() {
        return yjMsg;
    }

    /**
     * @param yjMsg
     */
    public void setYjMsg(String yjMsg) {
        this.yjMsg = yjMsg == null ? null : yjMsg.trim();
    }

    /**
     * @return YJ_TIME
     */
    public Date getYjTime() {
        return yjTime;
    }

    /**
     * @param yjTime
     */
    public void setYjTime(Date yjTime) {
        this.yjTime = yjTime;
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
        sb.append(", hxId=").append(hxId);
        sb.append(", hclx=").append(hclx);
        sb.append(", yjSbid=").append(yjSbid);
        sb.append(", yjId=").append(yjId);
        sb.append(", zbcode=").append(zbcode);
        sb.append(", yjRecord=").append(yjRecord);
        sb.append(", yjObject=").append(yjObject);
        sb.append(", yjMsg=").append(yjMsg);
        sb.append(", yjTime=").append(yjTime);
        sb.append(", entryId=").append(entryId);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}