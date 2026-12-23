package com.tl.bjts.swgl.dzba.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "EDOC_FILE_INFO")
public class CatalogFileProfile implements Serializable {
    @Id
    @Column(name = "EDOC_ID")
    private BigDecimal edocId;

    @Column(name = "EDOC_NAME")
    private String edocName;

    @Column(name = "EDOC_TYPE")
    private String edocType;

    @Column(name = "MD5")
    private String md5;

    @Column(name = "EDOC_NO")
    private String edocNo;

    @Column(name = "EDOC_SIZE")
    private String edocSize;

    @Column(name = "EDOC_PATH")
    private String edocPath;

    @Column(name = "EDOC_LOCAL_PATH")
    private String edocLocalPath;

    @Column(name = "CRTIME")
    private Date crtime;

    @Column(name = "UPTIME")
    private Date uptime;

    @Column(name = "SIGN_STATUS")
    private String signStatus;

    @Column(name = "USE_NUMBER")
    private BigDecimal useNumber;

    @Column(name = "REMARK")
    private String remark;

    @Column(name = "FILL_DATE")
    private Date fillDate;

    private static final long serialVersionUID = 1L;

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
     * @return MD5
     */
    public String getMd5() {
        return md5;
    }

    /**
     * @param md5
     */
    public void setMd5(String md5) {
        this.md5 = md5 == null ? null : md5.trim();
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
     * @return EDOC_SIZE
     */
    public String getEdocSize() {
        return edocSize;
    }

    /**
     * @param edocSize
     */
    public void setEdocSize(String edocSize) {
        this.edocSize = edocSize == null ? null : edocSize.trim();
    }

    /**
     * @return EDOC_PATH
     */
    public String getEdocPath() {
        return edocPath;
    }

    /**
     * @param edocPath
     */
    public void setEdocPath(String edocPath) {
        this.edocPath = edocPath == null ? null : edocPath.trim();
    }

    /**
     * @return EDOC_LOCAL_PATH
     */
    public String getEdocLocalPath() {
        return edocLocalPath;
    }

    /**
     * @param edocLocalPath
     */
    public void setEdocLocalPath(String edocLocalPath) {
        this.edocLocalPath = edocLocalPath == null ? null : edocLocalPath.trim();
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

    /**
     * @return UPTIME
     */
    public Date getUptime() {
        return uptime;
    }

    /**
     * @param uptime
     */
    public void setUptime(Date uptime) {
        this.uptime = uptime;
    }

    /**
     * @return SIGN_STATUS
     */
    public String getSignStatus() {
        return signStatus;
    }

    /**
     * @param signStatus
     */
    public void setSignStatus(String signStatus) {
        this.signStatus = signStatus == null ? null : signStatus.trim();
    }

    /**
     * @return USE_NUMBER
     */
    public BigDecimal getUseNumber() {
        return useNumber;
    }

    /**
     * @param useNumber
     */
    public void setUseNumber(BigDecimal useNumber) {
        this.useNumber = useNumber;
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
     * @return FILL_DATE
     */
    public Date getFillDate() {
        return fillDate;
    }

    /**
     * @param fillDate
     */
    public void setFillDate(Date fillDate) {
        this.fillDate = fillDate;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", edocId=").append(edocId);
        sb.append(", edocName=").append(edocName);
        sb.append(", edocType=").append(edocType);
        sb.append(", md5=").append(md5);
        sb.append(", edocNo=").append(edocNo);
        sb.append(", edocSize=").append(edocSize);
        sb.append(", edocPath=").append(edocPath);
        sb.append(", edocLocalPath=").append(edocLocalPath);
        sb.append(", crtime=").append(crtime);
        sb.append(", uptime=").append(uptime);
        sb.append(", signStatus=").append(signStatus);
        sb.append(", useNumber=").append(useNumber);
        sb.append(", remark=").append(remark);
        sb.append(", fillDate=").append(fillDate);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}