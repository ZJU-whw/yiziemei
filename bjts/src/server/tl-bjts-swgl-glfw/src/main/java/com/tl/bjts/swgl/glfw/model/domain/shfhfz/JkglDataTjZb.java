package com.tl.bjts.swgl.glfw.model.domain.shfhfz;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "JKGL_DATA_TJ_ZB")
public class JkglDataTjZb implements Serializable {
    @Id
    @Column(name = "BGQID")
    private BigDecimal bgqid;

    @Id
    @Column(name = "ZB_ID")
    private String zbId;

    @Column(name = "ZB_VAL")
    private BigDecimal zbVal;

    @Column(name = "BADPOINT")
    private String badpoint;

    private static final long serialVersionUID = 1L;

    /**
     * @return BGQID
     */
    public BigDecimal getBgqid() {
        return bgqid;
    }

    /**
     * @param bgqid
     */
    public void setBgqid(BigDecimal bgqid) {
        this.bgqid = bgqid;
    }

    /**
     * @return ZB_ID
     */
    public String getZbId() {
        return zbId;
    }

    /**
     * @param zbId
     */
    public void setZbId(String zbId) {
        this.zbId = zbId == null ? null : zbId.trim();
    }

    /**
     * @return ZB_VAL
     */
    public BigDecimal getZbVal() {
        return zbVal;
    }

    /**
     * @param zbVal
     */
    public void setZbVal(BigDecimal zbVal) {
        this.zbVal = zbVal;
    }

    /**
     * @return BADPOINT
     */
    public String getBadpoint() {
        return badpoint;
    }

    /**
     * @param badpoint
     */
    public void setBadpoint(String badpoint) {
        this.badpoint = badpoint == null ? null : badpoint.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", bgqid=").append(bgqid);
        sb.append(", zbId=").append(zbId);
        sb.append(", zbVal=").append(zbVal);
        sb.append(", badpoint=").append(badpoint);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}