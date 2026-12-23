package com.tl.bjts.swgl.dzba.model.domain.tsgz;

import java.io.Serializable;
import javax.persistence.*;

@Table(name = "TSGZ_DZBA_DJ_BDQSB")
public class TsgzDzbaDjBdqsbProfile implements Serializable {
    @Id
    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Id
    @Column(name = "XH")
    private Long xh;

    @Column(name = "DJHS")
    private Long djhs;

    @Column(name = "DJHS_LJ")
    private Long djhsLj;

    @Column(name = "NY")
    private String ny;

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
     * @return XH
     */
    public Long getXh() {
        return xh;
    }

    /**
     * @param xh
     */
    public void setXh(Long xh) {
        this.xh = xh;
    }

    /**
     * @return DJHS
     */
    public Long getDjhs() {
        return djhs;
    }

    /**
     * @param djhs
     */
    public void setDjhs(Long djhs) {
        this.djhs = djhs;
    }

    /**
     * @return DJHS_LJ
     */
    public Long getDjhsLj() {
        return djhsLj;
    }

    /**
     * @param djhsLj
     */
    public void setDjhsLj(Long djhsLj) {
        this.djhsLj = djhsLj;
    }

    /**
     * @return NY
     */
    public String getNy() {
        return ny;
    }

    /**
     * @param ny
     */
    public void setNy(String ny) {
        this.ny = ny == null ? null : ny.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", xh=").append(xh);
        sb.append(", djhs=").append(djhs);
        sb.append(", djhsLj=").append(djhsLj);
        sb.append(", ny=").append(ny);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}