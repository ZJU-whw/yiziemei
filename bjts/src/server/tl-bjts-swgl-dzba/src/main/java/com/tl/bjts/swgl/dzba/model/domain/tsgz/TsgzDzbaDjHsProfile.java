package com.tl.bjts.swgl.dzba.model.domain.tsgz;

import java.io.Serializable;
import javax.persistence.*;

@Table(name = "TSGZ_DZBA_DJ_HS")
public class TsgzDzbaDjHsProfile implements Serializable {
    @Id
    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Column(name = "DJHS_WM")
    private Long djhsWm;

    @Column(name = "DJHS_SC")
    private Long djhsSc;

    @Column(name = "CKQYHS")
    private Long ckqyhs;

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
     * @return DJHS_WM
     */
    public Long getDjhsWm() {
        return djhsWm;
    }

    /**
     * @param djhsWm
     */
    public void setDjhsWm(Long djhsWm) {
        this.djhsWm = djhsWm;
    }

    /**
     * @return DJHS_SC
     */
    public Long getDjhsSc() {
        return djhsSc;
    }

    /**
     * @param djhsSc
     */
    public void setDjhsSc(Long djhsSc) {
        this.djhsSc = djhsSc;
    }

    /**
     * @return CKQYHS
     */
    public Long getCkqyhs() {
        return ckqyhs;
    }

    /**
     * @param ckqyhs
     */
    public void setCkqyhs(Long ckqyhs) {
        this.ckqyhs = ckqyhs;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", djhsWm=").append(djhsWm);
        sb.append(", djhsSc=").append(djhsSc);
        sb.append(", ckqyhs=").append(ckqyhs);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}