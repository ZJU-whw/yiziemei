package com.tl.bjts.fetch.data.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "DM_GT3_XML_FIELD_CONFIG")
public class DmGt3FieldConfig implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "SBB_DM")
    private String sbbDm;

    @Column(name = "FIELD_NAME")
    private String fieldName;

    @Column(name = "FIELD_ZH")
    private String fieldZh;

    @Column(name = "TAG_NAME")
    private String tagName;

    @Column(name = "DEFAULT_VALUE")
    private String defaultValue;

    @Column(name = "FMT_STR")
    private String fmtStr;

    @Column(name = "MAX_LEN")
    private BigDecimal maxLen;

    @Column(name = "TBL_NAME")
    private String tblName;

    @Column(name = "NOTE")
    private String note;

    @Column(name = "GT3FIELD_NAME")
    private String gt3fieldName;

    @Column(name = "SBB_DM_SUFFIX")
    private String sbbDmSuffix;

    @Column(name = "QYBZ")
    private String qybz;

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
     * @return SBB_DM
     */
    public String getSbbDm() {
        return sbbDm;
    }

    /**
     * @param sbbDm
     */
    public void setSbbDm(String sbbDm) {
        this.sbbDm = sbbDm == null ? null : sbbDm.trim();
    }

    /**
     * @return FIELD_NAME
     */
    public String getFieldName() {
        return fieldName;
    }

    /**
     * @param fieldName
     */
    public void setFieldName(String fieldName) {
        this.fieldName = fieldName == null ? null : fieldName.trim();
    }

    /**
     * @return FIELD_ZH
     */
    public String getFieldZh() {
        return fieldZh;
    }

    /**
     * @param fieldZh
     */
    public void setFieldZh(String fieldZh) {
        this.fieldZh = fieldZh == null ? null : fieldZh.trim();
    }

    /**
     * @return TAG_NAME
     */
    public String getTagName() {
        return tagName;
    }

    /**
     * @param tagName
     */
    public void setTagName(String tagName) {
        this.tagName = tagName == null ? null : tagName.trim();
    }

    /**
     * @return DEFAULT_VALUE
     */
    public String getDefaultValue() {
        return defaultValue;
    }

    /**
     * @param defaultValue
     */
    public void setDefaultValue(String defaultValue) {
        this.defaultValue = defaultValue == null ? null : defaultValue.trim();
    }

    /**
     * @return FMT_STR
     */
    public String getFmtStr() {
        return fmtStr;
    }

    /**
     * @param fmtStr
     */
    public void setFmtStr(String fmtStr) {
        this.fmtStr = fmtStr == null ? null : fmtStr.trim();
    }

    /**
     * @return MAX_LEN
     */
    public BigDecimal getMaxLen() {
        return maxLen;
    }

    /**
     * @param maxLen
     */
    public void setMaxLen(BigDecimal maxLen) {
        this.maxLen = maxLen;
    }

    /**
     * @return TBL_NAME
     */
    public String getTblName() {
        return tblName;
    }

    /**
     * @param tblName
     */
    public void setTblName(String tblName) {
        this.tblName = tblName == null ? null : tblName.trim();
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
     * @return GT3FIELD_NAME
     */
    public String getGt3fieldName() {
        return gt3fieldName;
    }

    /**
     * @param gt3fieldName
     */
    public void setGt3fieldName(String gt3fieldName) {
        this.gt3fieldName = gt3fieldName == null ? null : gt3fieldName.trim();
    }

    /**
     * @return SBB_DM_SUFFIX
     */
    public String getSbbDmSuffix() {
        return sbbDmSuffix;
    }

    /**
     * @param sbbDmSuffix
     */
    public void setSbbDmSuffix(String sbbDmSuffix) {
        this.sbbDmSuffix = sbbDmSuffix == null ? null : sbbDmSuffix.trim();
    }

    /**
     * @return QYBZ
     */
    public String getQybz() {
        return qybz;
    }

    /**
     * @param qybz
     */
    public void setQybz(String qybz) {
        this.qybz = qybz == null ? null : qybz.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", sbbDm=").append(sbbDm);
        sb.append(", fieldName=").append(fieldName);
        sb.append(", fieldZh=").append(fieldZh);
        sb.append(", tagName=").append(tagName);
        sb.append(", defaultValue=").append(defaultValue);
        sb.append(", fmtStr=").append(fmtStr);
        sb.append(", maxLen=").append(maxLen);
        sb.append(", tblName=").append(tblName);
        sb.append(", note=").append(note);
        sb.append(", gt3fieldName=").append(gt3fieldName);
        sb.append(", sbbDmSuffix=").append(sbbDmSuffix);
        sb.append(", qybz=").append(qybz);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}