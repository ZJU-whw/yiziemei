package com.tl.bjts.swgl.glfw.model.domain.shfhfz;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Table(name = "CS_SH_SJTSGWRY")
public class CsShSjtsgwry implements Serializable {
    @Id
    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Id
    @Column(name = "SHGWDM")
    private String shgwdm;

    @Id
    @Column(name = "USER_ID")
    private String userId;

    @Column(name = "LRRQ")
    private Date lrrq;

    private static final long serialVersionUID = 1L;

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
     * @return SHGWDM
     */
    public String getShgwdm() {
        return shgwdm;
    }

    /**
     * @param shgwdm
     */
    public void setShgwdm(String shgwdm) {
        this.shgwdm = shgwdm == null ? null : shgwdm.trim();
    }

    /**
     * @return USER_ID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * @param userId
     */
    public void setUserId(String userId) {
        this.userId = userId == null ? null : userId.trim();
    }

    /**
     * @return LRRQ
     */
    public Date getLrrq() {
        return lrrq;
    }

    /**
     * @param lrrq
     */
    public void setLrrq(Date lrrq) {
        this.lrrq = lrrq;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", shgwdm=").append(shgwdm);
        sb.append(", userId=").append(userId);
        sb.append(", lrrq=").append(lrrq);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}