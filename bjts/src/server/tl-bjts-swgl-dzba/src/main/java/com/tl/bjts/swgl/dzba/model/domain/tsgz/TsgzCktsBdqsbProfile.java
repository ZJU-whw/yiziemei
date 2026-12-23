package com.tl.bjts.swgl.dzba.model.domain.tsgz;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "TSGZ_CKTS_BDQSB")
public class TsgzCktsBdqsbProfile implements Serializable {
    @Id
    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Id
    @Column(name = "XH")
    private Long xh;

    @Column(name = "NY")
    private String ny;

    @Column(name = "TSE_SB")
    private BigDecimal tseSb;

    @Column(name = "MDE_SB")
    private BigDecimal mdeSb;

    @Column(name = "TSE_SQ")
    private BigDecimal tseSq;

    @Column(name = "MDE_SQ")
    private BigDecimal mdeSq;

    @Column(name = "TSE_TBLV")
    private BigDecimal tseTblv;

    @Column(name = "MDE_TBLV")
    private BigDecimal mdeTblv;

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
     * @return MDE_SB
     */
    public BigDecimal getMdeSb() {
        return mdeSb;
    }

    /**
     * @param mdeSb
     */
    public void setMdeSb(BigDecimal mdeSb) {
        this.mdeSb = mdeSb;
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
     * @return MDE_SQ
     */
    public BigDecimal getMdeSq() {
        return mdeSq;
    }

    /**
     * @param mdeSq
     */
    public void setMdeSq(BigDecimal mdeSq) {
        this.mdeSq = mdeSq;
    }

    /**
     * @return TSE_TBLV
     */
    public BigDecimal getTseTblv() {
        return tseTblv;
    }

    /**
     * @param tseTblv
     */
    public void setTseTblv(BigDecimal tseTblv) {
        this.tseTblv = tseTblv;
    }

    /**
     * @return MDE_TBLV
     */
    public BigDecimal getMdeTblv() {
        return mdeTblv;
    }

    /**
     * @param mdeTblv
     */
    public void setMdeTblv(BigDecimal mdeTblv) {
        this.mdeTblv = mdeTblv;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", xh=").append(xh);
        sb.append(", ny=").append(ny);
        sb.append(", tseSb=").append(tseSb);
        sb.append(", mdeSb=").append(mdeSb);
        sb.append(", tseSq=").append(tseSq);
        sb.append(", mdeSq=").append(mdeSq);
        sb.append(", tseTblv=").append(tseTblv);
        sb.append(", mdeTblv=").append(mdeTblv);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}