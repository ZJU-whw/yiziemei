package com.tl.bjts.swgl.glfw.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "JKGL_PZ_JKM")
public class JkglPzJkmModel implements Serializable {
    @Id
    @Column(name = "YWFL_DM")
    private String ywflDm;

    @Id
    @Column(name = "TSJSFS")
    private String tsjsfs;

    @Column(name = "YWFL_MC")
    private String ywflMc;

    @Column(name = "ZB_TOTAL")
    private BigDecimal zbTotal;

    @Column(name = "JKM_TOTAL")
    private BigDecimal jkmTotal;

    @Column(name = "LINE_RED")
    private BigDecimal lineRed;

    @Column(name = "LINE_YELLOW")
    private BigDecimal lineYellow;

    @Column(name = "YWFL_JC")
    private String ywflJc;

    private static final long serialVersionUID = 1L;

    /**
     * @return YWFL_DM
     */
    public String getYwflDm() {
        return ywflDm;
    }

    /**
     * @param ywflDm
     */
    public void setYwflDm(String ywflDm) {
        this.ywflDm = ywflDm == null ? null : ywflDm.trim();
    }

    /**
     * @return TSJSFS
     */
    public String getTsjsfs() {
        return tsjsfs;
    }

    /**
     * @param tsjsfs
     */
    public void setTsjsfs(String tsjsfs) {
        this.tsjsfs = tsjsfs == null ? null : tsjsfs.trim();
    }

    /**
     * @return YWFL_MC
     */
    public String getYwflMc() {
        return ywflMc;
    }

    /**
     * @param ywflMc
     */
    public void setYwflMc(String ywflMc) {
        this.ywflMc = ywflMc == null ? null : ywflMc.trim();
    }

    /**
     * @return ZB_TOTAL
     */
    public BigDecimal getZbTotal() {
        return zbTotal;
    }

    /**
     * @param zbTotal
     */
    public void setZbTotal(BigDecimal zbTotal) {
        this.zbTotal = zbTotal;
    }

    /**
     * @return JKM_TOTAL
     */
    public BigDecimal getJkmTotal() {
        return jkmTotal;
    }

    /**
     * @param jkmTotal
     */
    public void setJkmTotal(BigDecimal jkmTotal) {
        this.jkmTotal = jkmTotal;
    }

    /**
     * @return LINE_RED
     */
    public BigDecimal getLineRed() {
        return lineRed;
    }

    /**
     * @param lineRed
     */
    public void setLineRed(BigDecimal lineRed) {
        this.lineRed = lineRed;
    }

    /**
     * @return LINE_YELLOW
     */
    public BigDecimal getLineYellow() {
        return lineYellow;
    }

    /**
     * @param lineYellow
     */
    public void setLineYellow(BigDecimal lineYellow) {
        this.lineYellow = lineYellow;
    }

    /**
     * @return YWFL_JC
     */
    public String getYwflJc() {
        return ywflJc;
    }

    /**
     * @param ywflJc
     */
    public void setYwflJc(String ywflJc) {
        this.ywflJc = ywflJc == null ? null : ywflJc.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", ywflDm=").append(ywflDm);
        sb.append(", tsjsfs=").append(tsjsfs);
        sb.append(", ywflMc=").append(ywflMc);
        sb.append(", zbTotal=").append(zbTotal);
        sb.append(", jkmTotal=").append(jkmTotal);
        sb.append(", lineRed=").append(lineRed);
        sb.append(", lineYellow=").append(lineYellow);
        sb.append(", ywflJc=").append(ywflJc);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}