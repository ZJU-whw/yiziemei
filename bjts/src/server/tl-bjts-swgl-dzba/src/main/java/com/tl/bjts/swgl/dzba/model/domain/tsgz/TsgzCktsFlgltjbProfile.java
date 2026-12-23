package com.tl.bjts.swgl.dzba.model.domain.tsgz;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "TSGZ_CKTS_FLGLTJB")
public class TsgzCktsFlgltjbProfile implements Serializable {
    @Id
    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Id
    @Column(name = "CKQYGLLB_DM")
    private String ckqygllbDm;

    @Column(name = "TSE")
    private BigDecimal tse;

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
     * @return CKQYGLLB_DM
     */
    public String getCkqygllbDm() {
        return ckqygllbDm;
    }

    /**
     * @param ckqygllbDm
     */
    public void setCkqygllbDm(String ckqygllbDm) {
        this.ckqygllbDm = ckqygllbDm == null ? null : ckqygllbDm.trim();
    }

    /**
     * @return TSE
     */
    public BigDecimal getTse() {
        return tse;
    }

    /**
     * @param tse
     */
    public void setTse(BigDecimal tse) {
        this.tse = tse;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", ckqygllbDm=").append(ckqygllbDm);
        sb.append(", tse=").append(tse);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}