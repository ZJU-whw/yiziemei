package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.math.BigDecimal;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-进货统计vo
 * @date : 2025/10/31 11:44
 */
public class AtfxJyqkJhtjVO {

    /**
     * 年度
     */
    private String nd;

    /**
     * 季度
     */
    private String jd;

    /**
     * 年月
     */
    private String ny;

    /**
     * 分组总货物金额
     */
    private BigDecimal fzZjeHw;

    /**
     * 分组总货物税额
     */
    private BigDecimal fzZseHw;

    /**
     * 分组总服务金额
     */
    private BigDecimal fzZjeFw;

    /**
     * 分组总服务税额
     */
    private BigDecimal fzZseFw;


    public String getNd() {
        return nd;
    }

    public void setNd(String nd) {
        this.nd = nd;
    }

    public String getJd() {
        return jd;
    }

    public void setJd(String jd) {
        this.jd = jd;
    }

    public String getNy() {
        return ny;
    }

    public void setNy(String ny) {
        this.ny = ny;
    }

    public BigDecimal getFzZjeHw() {
        return fzZjeHw;
    }

    public void setFzZjeHw(BigDecimal fzZjeHw) {
        this.fzZjeHw = fzZjeHw;
    }

    public BigDecimal getFzZseHw() {
        return fzZseHw;
    }

    public void setFzZseHw(BigDecimal fzZseHw) {
        this.fzZseHw = fzZseHw;
    }

    public BigDecimal getFzZjeFw() {
        return fzZjeFw;
    }

    public void setFzZjeFw(BigDecimal fzZjeFw) {
        this.fzZjeFw = fzZjeFw;
    }

    public BigDecimal getFzZseFw() {
        return fzZseFw;
    }

    public void setFzZseFw(BigDecimal fzZseFw) {
        this.fzZseFw = fzZseFw;
    }


    @Override
    public String toString() {
        return "AtfxJyqkJhtjVO{" +
                "nd='" + nd + '\'' +
                ", jd='" + jd + '\'' +
                ", ny='" + ny + '\'' +
                ", fzZjeHw=" + fzZjeHw +
                ", fzZseHw=" + fzZseHw +
                ", fzZjeFw=" + fzZjeFw +
                ", fzZseFw=" + fzZseFw +
                '}';
    }
}
