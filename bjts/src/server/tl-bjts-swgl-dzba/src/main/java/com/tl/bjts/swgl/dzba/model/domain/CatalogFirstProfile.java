package com.tl.bjts.swgl.dzba.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "EDOC_CATALOG_FIRST")
public class CatalogFirstProfile implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "BAXH")
    private String baxh;

    @Column(name = "SBNYPC")
    private String sbnypc;

    @Column(name = "SBRQ")
    private Date sbrq;

    @Column(name = "ENTRY_ID")
    private String entryId;

    @Column(name = "CKFP_NO")
    private String ckfpNo;

    @Column(name = "JHFP_NO")
    private String jhfpNo;

    @Column(name = "ZRBM")
    private String zrbm;

    @Column(name = "ZRR")
    private String zrr;

    @Column(name = "SHBZ")
    private String shbz;

    @Column(name = "SHRQ")
    private Date shrq;

    @Column(name = "INSPECTOR")
    private String inspector;

    @Column(name = "REMARK")
    private String remark;

    @Column(name = "JE")
    private BigDecimal je;

    @Column(name = "SE")
    private BigDecimal se;

    @Column(name = "SFQQBZ")
    private String sfqqbz;

    @Column(name = "GDZT")
    private String gdzt;

    @Column(name = "SBXH")
    private String sbxh;

    @Column(name = "DLZMH")
    private String dlzmh;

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

    /**
     * @return CKFP_NO
     */
    public String getCkfpNo() {
        return ckfpNo;
    }

    /**
     * @param ckfpNo
     */
    public void setCkfpNo(String ckfpNo) {
        this.ckfpNo = ckfpNo == null ? null : ckfpNo.trim();
    }

    /**
     * @return JHFP_NO
     */
    public String getJhfpNo() {
        return jhfpNo;
    }

    /**
     * @param jhfpNo
     */
    public void setJhfpNo(String jhfpNo) {
        this.jhfpNo = jhfpNo == null ? null : jhfpNo.trim();
    }

    /**
     * @return ZRBM
     */
    public String getZrbm() {
        return zrbm;
    }

    /**
     * @param zrbm
     */
    public void setZrbm(String zrbm) {
        this.zrbm = zrbm == null ? null : zrbm.trim();
    }

    /**
     * @return ZRR
     */
    public String getZrr() {
        return zrr;
    }

    /**
     * @param zrr
     */
    public void setZrr(String zrr) {
        this.zrr = zrr == null ? null : zrr.trim();
    }

    /**
     * @return SHBZ
     */
    public String getShbz() {
        return shbz;
    }

    /**
     * @param shbz
     */
    public void setShbz(String shbz) {
        this.shbz = shbz == null ? null : shbz.trim();
    }

    /**
     * @return SHRQ
     */
    public Date getShrq() {
        return shrq;
    }

    /**
     * @param shrq
     */
    public void setShrq(Date shrq) {
        this.shrq = shrq;
    }

    /**
     * @return INSPECTOR
     */
    public String getInspector() {
        return inspector;
    }

    /**
     * @param inspector
     */
    public void setInspector(String inspector) {
        this.inspector = inspector == null ? null : inspector.trim();
    }

    /**
     * @return REMARK
     */
    public String getRemark() {
        return remark;
    }

    /**
     * @param remark
     */
    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }

    /**
     * @return JE
     */
    public BigDecimal getJe() {
        return je;
    }

    /**
     * @param je
     */
    public void setJe(BigDecimal je) {
        this.je = je;
    }

    /**
     * @return SE
     */
    public BigDecimal getSe() {
        return se;
    }

    /**
     * @param se
     */
    public void setSe(BigDecimal se) {
        this.se = se;
    }

    /**
     * @return SFQQBZ
     */
    public String getSfqqbz() {
        return sfqqbz;
    }

    /**
     * @param sfqqbz
     */
    public void setSfqqbz(String sfqqbz) {
        this.sfqqbz = sfqqbz == null ? null : sfqqbz.trim();
    }

    /**
     * @return GDZT
     */
    public String getGdzt() {
        return gdzt;
    }

    /**
     * @param gdzt
     */
    public void setGdzt(String gdzt) {
        this.gdzt = gdzt == null ? null : gdzt.trim();
    }

    /**
     * @return SBXH
     */
    public String getSbxh() {
        return sbxh;
    }

    /**
     * @param sbxh
     */
    public void setSbxh(String sbxh) {
        this.sbxh = sbxh == null ? null : sbxh.trim();
    }

    /**
     * @return DLZMH
     */
    public String getDlzmh() {
        return dlzmh;
    }

    /**
     * @param dlzmh
     */
    public void setDlzmh(String dlzmh) {
        this.dlzmh = dlzmh == null ? null : dlzmh.trim();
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
        sb.append(", sbnypc=").append(sbnypc);
        sb.append(", sbrq=").append(sbrq);
        sb.append(", entryId=").append(entryId);
        sb.append(", ckfpNo=").append(ckfpNo);
        sb.append(", jhfpNo=").append(jhfpNo);
        sb.append(", zrbm=").append(zrbm);
        sb.append(", zrr=").append(zrr);
        sb.append(", shbz=").append(shbz);
        sb.append(", shrq=").append(shrq);
        sb.append(", inspector=").append(inspector);
        sb.append(", remark=").append(remark);
        sb.append(", je=").append(je);
        sb.append(", se=").append(se);
        sb.append(", sfqqbz=").append(sfqqbz);
        sb.append(", gdzt=").append(gdzt);
        sb.append(", sbxh=").append(sbxh);
        sb.append(", dlzmh=").append(dlzmh);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}