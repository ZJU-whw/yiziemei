package com.tl.bjts.swgl.dzba.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "EDOC_INSPECT_BACK_INDEX")
public class InspectBackIndexProfile implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "BACK_ID")
    private BigDecimal backId;

    @Column(name = "EDOC_TYPE")
    private String edocType;

    @Column(name = "DZDL")
    private String dzdl;

    @Column(name = "EDOC_TYPE_SUB")
    private String edocTypeSub;

    @Column(name = "EDOC_ID")
    private BigDecimal edocId;

    @Column(name = "EDOC_STATE")
    private String edocState;

    @Column(name = "EDOC_FLAG")
    private String edocFlag;

    @Column(name = "EDOC_NAME")
    private String edocName;

    @Column(name = "EDOC_NO")
    private String edocNo;

    @Column(name = "FILE_URL")
    private String fileUrl;

    @Column(name = "REMARK")
    private String remark;

    @Column(name = "CJSJ")
    private Date cjsj;

    @Column(name = "XGSJ")
    private Date xgsj;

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
     * @return BACK_ID
     */
    public BigDecimal getBackId() {
        return backId;
    }

    /**
     * @param backId
     */
    public void setBackId(BigDecimal backId) {
        this.backId = backId;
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
     * @return EDOC_NAME
     */
    public String getEdocName() {
        return edocName;
    }

    /**
     * @param edocName
     */
    public void setEdocName(String edocName) {
        this.edocName = edocName == null ? null : edocName.trim();
    }

    /**
     * @return EDOC_NO
     */
    public String getEdocNo() {
        return edocNo;
    }

    /**
     * @param edocNo
     */
    public void setEdocNo(String edocNo) {
        this.edocNo = edocNo == null ? null : edocNo.trim();
    }

    /**
     * @return FILE_URL
     */
    public String getFileUrl() {
        return fileUrl;
    }

    /**
     * @param fileUrl
     */
    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl == null ? null : fileUrl.trim();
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
     * @return CJSJ
     */
    public Date getCjsj() {
        return cjsj;
    }

    /**
     * @param cjsj
     */
    public void setCjsj(Date cjsj) {
        this.cjsj = cjsj;
    }

    /**
     * @return XGSJ
     */
    public Date getXgsj() {
        return xgsj;
    }

    /**
     * @param xgsj
     */
    public void setXgsj(Date xgsj) {
        this.xgsj = xgsj;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", backId=").append(backId);
        sb.append(", edocType=").append(edocType);
        sb.append(", dzdl=").append(dzdl);
        sb.append(", edocTypeSub=").append(edocTypeSub);
        sb.append(", edocId=").append(edocId);
        sb.append(", edocState=").append(edocState);
        sb.append(", edocFlag=").append(edocFlag);
        sb.append(", edocName=").append(edocName);
        sb.append(", edocNo=").append(edocNo);
        sb.append(", fileUrl=").append(fileUrl);
        sb.append(", remark=").append(remark);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", xgsj=").append(xgsj);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}