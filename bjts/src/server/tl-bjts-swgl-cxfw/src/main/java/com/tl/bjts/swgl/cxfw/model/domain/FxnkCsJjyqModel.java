package com.tl.bjts.swgl.cxfw.model.domain;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "FXNK_CS_JJYQ")
public class FxnkCsJjyqModel implements Serializable {
    @Id
    @Column(name = "TSSWJG_DM_1")
    private String tsswjgDm1;

    @Column(name = "JJYQ_A")
    private BigDecimal jjyqA;

    @Column(name = "JJYQ_B")
    private BigDecimal jjyqB;

    @Column(name = "JJYQ_C")
    private BigDecimal jjyqC;

    @Column(name = "JJYQ_D")
    private BigDecimal jjyqD;

    @Column(name = "WHRY")
    private String whry;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Column(name = "WHSJ")
    private Date whsj;

    @Column(name = "TSSWJG_MC")
    private String tsswjgMc;

    private static final long serialVersionUID = 1L;

    /**
     * @return TSSWJG_DM_1
     */
    public String getTsswjgDm1() {
        return tsswjgDm1;
    }

    /**
     * @param tsswjgDm1
     */
    public void setTsswjgDm1(String tsswjgDm1) {
        this.tsswjgDm1 = tsswjgDm1 == null ? null : tsswjgDm1.trim();
    }

    /**
     * @return JJYQ_A
     */
    public BigDecimal getJjyqA() {
        return jjyqA;
    }

    /**
     * @param jjyqA
     */
    public void setJjyqA(BigDecimal jjyqA) {
        this.jjyqA = jjyqA;
    }

    /**
     * @return JJYQ_B
     */
    public BigDecimal getJjyqB() {
        return jjyqB;
    }

    /**
     * @param jjyqB
     */
    public void setJjyqB(BigDecimal jjyqB) {
        this.jjyqB = jjyqB;
    }

    /**
     * @return JJYQ_C
     */
    public BigDecimal getJjyqC() {
        return jjyqC;
    }

    /**
     * @param jjyqC
     */
    public void setJjyqC(BigDecimal jjyqC) {
        this.jjyqC = jjyqC;
    }

    /**
     * @return JJYQ_D
     */
    public BigDecimal getJjyqD() {
        return jjyqD;
    }

    /**
     * @param jjyqD
     */
    public void setJjyqD(BigDecimal jjyqD) {
        this.jjyqD = jjyqD;
    }

    /**
     * @return WHRY
     */
    public String getWhry() {
        return whry;
    }

    /**
     * @param whry
     */
    public void setWhry(String whry) {
        this.whry = whry == null ? null : whry.trim();
    }

    /**
     * @return WHSJ
     */
    public Date getWhsj() {
        return whsj;
    }

    /**
     * @param whsj
     */
    public void setWhsj(Date whsj) {
        this.whsj = whsj;
    }

    /**
     * @return TSSWJG_MC
     */
    public String getTsswjgMc() {
        return tsswjgMc;
    }

    /**
     * @param tsswjgMc
     */
    public void setTsswjgMc(String tsswjgMc) {
        this.tsswjgMc = tsswjgMc == null ? null : tsswjgMc.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", tsswjgDm1=").append(tsswjgDm1);
        sb.append(", jjyqA=").append(jjyqA);
        sb.append(", jjyqB=").append(jjyqB);
        sb.append(", jjyqC=").append(jjyqC);
        sb.append(", jjyqD=").append(jjyqD);
        sb.append(", whry=").append(whry);
        sb.append(", whsj=").append(whsj);
        sb.append(", tsswjgMc=").append(tsswjgMc);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}