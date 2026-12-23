package com.tl.bjts.swgl.dzba.model.domain.tsgz;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "TSGZ_DZBA_BA_DQQKB")
public class TsgzDzbaBaDqqkbProfile implements Serializable {
    @Id
    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Column(name = "CNT_ZB")
    private Long cntZb;

    @Column(name = "CNT_YB")
    private Long cntYb;

    @Column(name = "TSE_ZB")
    private BigDecimal tseZb;

    @Column(name = "TSE_YB")
    private BigDecimal tseYb;

    @Column(name = "TSE_BNLJ")
    private BigDecimal tseBnlj;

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
     * @return CNT_ZB
     */
    public Long getCntZb() {
        return cntZb;
    }

    /**
     * @param cntZb
     */
    public void setCntZb(Long cntZb) {
        this.cntZb = cntZb;
    }

    /**
     * @return CNT_YB
     */
    public Long getCntYb() {
        return cntYb;
    }

    /**
     * @param cntYb
     */
    public void setCntYb(Long cntYb) {
        this.cntYb = cntYb;
    }

    /**
     * @return TSE_ZB
     */
    public BigDecimal getTseZb() {
        return tseZb;
    }

    /**
     * @param tseZb
     */
    public void setTseZb(BigDecimal tseZb) {
        this.tseZb = tseZb;
    }

    /**
     * @return TSE_YB
     */
    public BigDecimal getTseYb() {
        return tseYb;
    }

    /**
     * @param tseYb
     */
    public void setTseYb(BigDecimal tseYb) {
        this.tseYb = tseYb;
    }

    /**
     * @return TSE_BNLJ
     */
    public BigDecimal getTseBnlj() {
        return tseBnlj;
    }

    /**
     * @param tseBnlj
     */
    public void setTseBnlj(BigDecimal tseBnlj) {
        this.tseBnlj = tseBnlj;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", cntZb=").append(cntZb);
        sb.append(", cntYb=").append(cntYb);
        sb.append(", tseZb=").append(tseZb);
        sb.append(", tseYb=").append(tseYb);
        sb.append(", tseBnlj=").append(tseBnlj);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}