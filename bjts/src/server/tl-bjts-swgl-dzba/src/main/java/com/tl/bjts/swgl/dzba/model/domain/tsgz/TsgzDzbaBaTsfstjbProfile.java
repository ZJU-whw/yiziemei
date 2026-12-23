package com.tl.bjts.swgl.dzba.model.domain.tsgz;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "TSGZ_DZBA_BA_TSFSTJB")
public class TsgzDzbaBaTsfstjbProfile implements Serializable {
    @Id
    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Id
    @Column(name = "TSJSFS_DM")
    private String tsjsfsDm;

    @Column(name = "CNT")
    private Long cnt;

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
     * @return TSJSFS_DM
     */
    public String getTsjsfsDm() {
        return tsjsfsDm;
    }

    /**
     * @param tsjsfsDm
     */
    public void setTsjsfsDm(String tsjsfsDm) {
        this.tsjsfsDm = tsjsfsDm == null ? null : tsjsfsDm.trim();
    }

    /**
     * @return CNT
     */
    public Long getCnt() {
        return cnt;
    }

    /**
     * @param cnt
     */
    public void setCnt(Long cnt) {
        this.cnt = cnt;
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
        sb.append(", tsjsfsDm=").append(tsjsfsDm);
        sb.append(", cnt=").append(cnt);
        sb.append(", tse=").append(tse);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}