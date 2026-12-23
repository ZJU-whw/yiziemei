package com.tl.bjts.swgl.dzba.model.domain.tsgz;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "TSGZ_DZBA_BA_BDQSB")
public class TsgzDzbaBaBdqsbProfile implements Serializable {
    @Id
    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Id
    @Column(name = "XH")
    private Long xh;

    @Column(name = "CNT_DY")
    private Long cntDy;

    @Column(name = "TSE_DY")
    private BigDecimal tseDy;

    @Column(name = "CNT_LJ")
    private Long cntLj;

    @Column(name = "TSE_LJ")
    private BigDecimal tseLj;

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
     * @return CNT_DY
     */
    public Long getCntDy() {
        return cntDy;
    }

    /**
     * @param cntDy
     */
    public void setCntDy(Long cntDy) {
        this.cntDy = cntDy;
    }

    /**
     * @return TSE_DY
     */
    public BigDecimal getTseDy() {
        return tseDy;
    }

    /**
     * @param tseDy
     */
    public void setTseDy(BigDecimal tseDy) {
        this.tseDy = tseDy;
    }

    /**
     * @return CNT_LJ
     */
    public Long getCntLj() {
        return cntLj;
    }

    /**
     * @param cntLj
     */
    public void setCntLj(Long cntLj) {
        this.cntLj = cntLj;
    }

    /**
     * @return TSE_LJ
     */
    public BigDecimal getTseLj() {
        return tseLj;
    }

    /**
     * @param tseLj
     */
    public void setTseLj(BigDecimal tseLj) {
        this.tseLj = tseLj;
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
        sb.append(", cntDy=").append(cntDy);
        sb.append(", tseDy=").append(tseDy);
        sb.append(", cntLj=").append(cntLj);
        sb.append(", tseLj=").append(tseLj);
        sb.append(", ny=").append(ny);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}