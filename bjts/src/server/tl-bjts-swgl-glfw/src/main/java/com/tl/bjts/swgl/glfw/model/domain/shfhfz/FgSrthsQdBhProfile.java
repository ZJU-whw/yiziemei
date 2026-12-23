package com.tl.bjts.swgl.glfw.model.domain.shfhfz;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Table(name = "FG_SRTHS_QDBH")
public class FgSrthsQdBhProfile implements Serializable {
    @Id
    @Column(name = "QDNO")
    private String qdno;

    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Column(name = "QD_USER")
    private String qdUser;

    @Column(name = "QD_DATE")
    private Date qdDate;

    @Column(name = "YXBZ")
    private String yxbz;

    private static final long serialVersionUID = 1L;

    /**
     * @return QDNO
     */
    public String getQdno() {
        return qdno;
    }

    /**
     * @param qdno
     */
    public void setQdno(String qdno) {
        this.qdno = qdno == null ? null : qdno.trim();
    }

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
     * @return QD_USER
     */
    public String getQdUser() {
        return qdUser;
    }

    /**
     * @param qdUser
     */
    public void setQdUser(String qdUser) {
        this.qdUser = qdUser == null ? null : qdUser.trim();
    }

    /**
     * @return QD_DATE
     */
    public Date getQdDate() {
        return qdDate;
    }

    /**
     * @param qdDate
     */
    public void setQdDate(Date qdDate) {
        this.qdDate = qdDate;
    }

    /**
     * @return YXBZ
     */
    public String getYxbz() {
        return yxbz;
    }

    /**
     * @param yxbz
     */
    public void setYxbz(String yxbz) {
        this.yxbz = yxbz == null ? null : yxbz.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", qdno=").append(qdno);
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", qdUser=").append(qdUser);
        sb.append(", qdDate=").append(qdDate);
        sb.append(", yxbz=").append(yxbz);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}