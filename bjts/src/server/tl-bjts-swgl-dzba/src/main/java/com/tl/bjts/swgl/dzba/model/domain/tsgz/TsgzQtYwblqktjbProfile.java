package com.tl.bjts.swgl.dzba.model.domain.tsgz;

import java.io.Serializable;
import javax.persistence.*;

@Table(name = "TSGZ_QT_YWBLQKTJB")
public class TsgzQtYwblqktjbProfile implements Serializable {
    @Id
    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Id
    @Column(name = "SBZL_DM")
    private String sbzlDm;

    @Column(name = "CNT_SB_DY")
    private Long cntSbDy;

    @Column(name = "CNT_BL_DY")
    private Long cntBlDy;

    @Column(name = "CNT_SB_LJ")
    private Long cntSbLj;

    @Column(name = "CNT_BL_LJ")
    private Long cntBlLj;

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
     * @return SBZL_DM
     */
    public String getSbzlDm() {
        return sbzlDm;
    }

    /**
     * @param sbzlDm
     */
    public void setSbzlDm(String sbzlDm) {
        this.sbzlDm = sbzlDm == null ? null : sbzlDm.trim();
    }

    /**
     * @return CNT_SB_DY
     */
    public Long getCntSbDy() {
        return cntSbDy;
    }

    /**
     * @param cntSbDy
     */
    public void setCntSbDy(Long cntSbDy) {
        this.cntSbDy = cntSbDy;
    }

    /**
     * @return CNT_BL_DY
     */
    public Long getCntBlDy() {
        return cntBlDy;
    }

    /**
     * @param cntBlDy
     */
    public void setCntBlDy(Long cntBlDy) {
        this.cntBlDy = cntBlDy;
    }

    /**
     * @return CNT_SB_LJ
     */
    public Long getCntSbLj() {
        return cntSbLj;
    }

    /**
     * @param cntSbLj
     */
    public void setCntSbLj(Long cntSbLj) {
        this.cntSbLj = cntSbLj;
    }

    /**
     * @return CNT_BL_LJ
     */
    public Long getCntBlLj() {
        return cntBlLj;
    }

    /**
     * @param cntBlLj
     */
    public void setCntBlLj(Long cntBlLj) {
        this.cntBlLj = cntBlLj;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", sbzlDm=").append(sbzlDm);
        sb.append(", cntSbDy=").append(cntSbDy);
        sb.append(", cntBlDy=").append(cntBlDy);
        sb.append(", cntSbLj=").append(cntSbLj);
        sb.append(", cntBlLj=").append(cntBlLj);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}