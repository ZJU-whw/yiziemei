package com.tl.bjts.swgl.dzba.model.domain.tsgz;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "TSGZ_DZBA_HC_QKTJB")
public class TsgzDzbaHcQktjbProfile implements Serializable {
    @Id
    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Column(name = "CNT_ALL")
    private Long cntAll;

    @Column(name = "CNT_END")
    private Long cntEnd;

    @Column(name = "CNT_WARN")
    private Long cntWarn;

    @Column(name = "TSE_WARN")
    private BigDecimal tseWarn;

    @Column(name = "HCBLV")
    private BigDecimal hcblv;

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
     * @return CNT_ALL
     */
    public Long getCntAll() {
        return cntAll;
    }

    /**
     * @param cntAll
     */
    public void setCntAll(Long cntAll) {
        this.cntAll = cntAll;
    }

    /**
     * @return CNT_END
     */
    public Long getCntEnd() {
        return cntEnd;
    }

    /**
     * @param cntEnd
     */
    public void setCntEnd(Long cntEnd) {
        this.cntEnd = cntEnd;
    }

    /**
     * @return CNT_WARN
     */
    public Long getCntWarn() {
        return cntWarn;
    }

    /**
     * @param cntWarn
     */
    public void setCntWarn(Long cntWarn) {
        this.cntWarn = cntWarn;
    }

    /**
     * @return TSE_WARN
     */
    public BigDecimal getTseWarn() {
        return tseWarn;
    }

    /**
     * @param tseWarn
     */
    public void setTseWarn(BigDecimal tseWarn) {
        this.tseWarn = tseWarn;
    }

    /**
     * @return HCBLV
     */
    public BigDecimal getHcblv() {
        return hcblv;
    }

    /**
     * @param hcblv
     */
    public void setHcblv(BigDecimal hcblv) {
        this.hcblv = hcblv;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", cntAll=").append(cntAll);
        sb.append(", cntEnd=").append(cntEnd);
        sb.append(", cntWarn=").append(cntWarn);
        sb.append(", tseWarn=").append(tseWarn);
        sb.append(", hcblv=").append(hcblv);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}