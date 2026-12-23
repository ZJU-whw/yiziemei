package com.tl.bjts.fetch.data.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "DM_GT3_XML_TBL_CONFIG")
public class DmGt3TblConfig implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "SBYW_DM")
    private String sbywDm;

    @Column(name = "SBB_DM")
    private String sbbDm;

    @Column(name = "TBL_NAME")
    private String tblName;

    @Column(name = "QUERY_SERVICE")
    private String queryService;

    @Column(name = "QUERY_SQLID")
    private String querySqlid;

    @Column(name = "TAG_NAME")
    private String tagName;

    @Column(name = "TAG_CHILD_SUFFIX")
    private String tagChildSuffix;

    @Column(name = "QYBZ")
    private String qybz;

    @Column(name = "FKSQLID")
    private String fksqlid;

    @Column(name = "SBBFB")
    private String sbbfb;

    @Column(name = "SBB_MC")
    private String sbbMc;

    @Column(name = "GT3TBL_NAME")
    private String gt3tblName;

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
     * @return SBYW_DM
     */
    public String getSbywDm() {
        return sbywDm;
    }

    /**
     * @param sbywDm
     */
    public void setSbywDm(String sbywDm) {
        this.sbywDm = sbywDm == null ? null : sbywDm.trim();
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
     * @return QUERY_SERVICE
     */
    public String getQueryService() {
        return queryService;
    }

    /**
     * @param queryService
     */
    public void setQueryService(String queryService) {
        this.queryService = queryService == null ? null : queryService.trim();
    }

    /**
     * @return QUERY_SQLID
     */
    public String getQuerySqlid() {
        return querySqlid;
    }

    /**
     * @param querySqlid
     */
    public void setQuerySqlid(String querySqlid) {
        this.querySqlid = querySqlid == null ? null : querySqlid.trim();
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
     * @return TAG_CHILD_SUFFIX
     */
    public String getTagChildSuffix() {
        return tagChildSuffix;
    }

    /**
     * @param tagChildSuffix
     */
    public void setTagChildSuffix(String tagChildSuffix) {
        this.tagChildSuffix = tagChildSuffix == null ? null : tagChildSuffix.trim();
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

    /**
     * @return FKSQLID
     */
    public String getFksqlid() {
        return fksqlid;
    }

    /**
     * @param fksqlid
     */
    public void setFksqlid(String fksqlid) {
        this.fksqlid = fksqlid == null ? null : fksqlid.trim();
    }

    /**
     * @return SBBFB
     */
    public String getSbbfb() {
        return sbbfb;
    }

    /**
     * @param sbbfb
     */
    public void setSbbfb(String sbbfb) {
        this.sbbfb = sbbfb == null ? null : sbbfb.trim();
    }

    /**
     * @return SBB_MC
     */
    public String getSbbMc() {
        return sbbMc;
    }

    /**
     * @param sbbMc
     */
    public void setSbbMc(String sbbMc) {
        this.sbbMc = sbbMc == null ? null : sbbMc.trim();
    }

    /**
     * @return GT3TBL_NAME
     */
    public String getGt3tblName() {
        return gt3tblName;
    }

    /**
     * @param gt3tblName
     */
    public void setGt3tblName(String gt3tblName) {
        this.gt3tblName = gt3tblName == null ? null : gt3tblName.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", sbywDm=").append(sbywDm);
        sb.append(", sbbDm=").append(sbbDm);
        sb.append(", tblName=").append(tblName);
        sb.append(", queryService=").append(queryService);
        sb.append(", querySqlid=").append(querySqlid);
        sb.append(", tagName=").append(tagName);
        sb.append(", tagChildSuffix=").append(tagChildSuffix);
        sb.append(", qybz=").append(qybz);
        sb.append(", fksqlid=").append(fksqlid);
        sb.append(", sbbfb=").append(sbbfb);
        sb.append(", sbbMc=").append(sbbMc);
        sb.append(", gt3tblName=").append(gt3tblName);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}