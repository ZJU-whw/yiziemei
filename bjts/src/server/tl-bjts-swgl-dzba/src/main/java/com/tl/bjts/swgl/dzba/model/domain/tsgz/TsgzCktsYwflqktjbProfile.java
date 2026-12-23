package com.tl.bjts.swgl.dzba.model.domain.tsgz;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "TSGZ_CKTS_YWFLQKTJB")
public class TsgzCktsYwflqktjbProfile implements Serializable {
    @Id
    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Id
    @Column(name = "SBYWB_DM")
    private String sbywbDm;

    @Column(name = "PC_SB")
    private Long pcSb;

    @Column(name = "TSE_SB")
    private BigDecimal tseSb;

    @Column(name = "PC_SQ")
    private Long pcSq;

    @Column(name = "TSE_SQ")
    private BigDecimal tseSq;

    @Column(name = "TBLV_PC")
    private BigDecimal tblvPc;

    @Column(name = "TBLV_TSE")
    private BigDecimal tblvTse;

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
     * @return SBYWB_DM
     */
    public String getSbywbDm() {
        return sbywbDm;
    }

    /**
     * @param sbywbDm
     */
    public void setSbywbDm(String sbywbDm) {
        this.sbywbDm = sbywbDm == null ? null : sbywbDm.trim();
    }

    /**
     * @return PC_SB
     */
    public Long getPcSb() {
        return pcSb;
    }

    /**
     * @param pcSb
     */
    public void setPcSb(Long pcSb) {
        this.pcSb = pcSb;
    }

    /**
     * @return TSE_SB
     */
    public BigDecimal getTseSb() {
        return tseSb;
    }

    /**
     * @param tseSb
     */
    public void setTseSb(BigDecimal tseSb) {
        this.tseSb = tseSb;
    }

    /**
     * @return PC_SQ
     */
    public Long getPcSq() {
        return pcSq;
    }

    /**
     * @param pcSq
     */
    public void setPcSq(Long pcSq) {
        this.pcSq = pcSq;
    }

    /**
     * @return TSE_SQ
     */
    public BigDecimal getTseSq() {
        return tseSq;
    }

    /**
     * @param tseSq
     */
    public void setTseSq(BigDecimal tseSq) {
        this.tseSq = tseSq;
    }

    /**
     * @return TBLV_PC
     */
    public BigDecimal getTblvPc() {
        return tblvPc;
    }

    /**
     * @param tblvPc
     */
    public void setTblvPc(BigDecimal tblvPc) {
        this.tblvPc = tblvPc;
    }

    /**
     * @return TBLV_TSE
     */
    public BigDecimal getTblvTse() {
        return tblvTse;
    }

    /**
     * @param tblvTse
     */
    public void setTblvTse(BigDecimal tblvTse) {
        this.tblvTse = tblvTse;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", sbywbDm=").append(sbywbDm);
        sb.append(", pcSb=").append(pcSb);
        sb.append(", tseSb=").append(tseSb);
        sb.append(", pcSq=").append(pcSq);
        sb.append(", tseSq=").append(tseSq);
        sb.append(", tblvPc=").append(tblvPc);
        sb.append(", tblvTse=").append(tblvTse);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}