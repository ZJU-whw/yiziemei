package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.math.BigDecimal;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-销售统计vo
 * @date : 2025/10/31 11:44
 */
public class AtfxJyqkXstjVO {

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
     * 分组总金额-内销
     */
    private BigDecimal fzZjeNx;

    /**
     * 分组总税额-内销
     */
    private BigDecimal fzZseNx;

    /**
     * 分组总金额-外销
     */
    private BigDecimal fzZjeWx;

    /**
     * 分组总税额-外销
     */
    private BigDecimal fzZseWx;

    /**
     * 分组总金额-总金额
     */
    private BigDecimal fzZje;

    /**
     * 分组总税额-总税额
     */
    private BigDecimal fzZse;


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

    public BigDecimal getFzZjeNx() {
        return fzZjeNx;
    }

    public void setFzZjeNx(BigDecimal fzZjeNx) {
        this.fzZjeNx = fzZjeNx;
    }

    public BigDecimal getFzZseNx() {
        return fzZseNx;
    }

    public void setFzZseNx(BigDecimal fzZseNx) {
        this.fzZseNx = fzZseNx;
    }

    public BigDecimal getFzZjeWx() {
        return fzZjeWx;
    }

    public void setFzZjeWx(BigDecimal fzZjeWx) {
        this.fzZjeWx = fzZjeWx;
    }

    public BigDecimal getFzZseWx() {
        return fzZseWx;
    }

    public void setFzZseWx(BigDecimal fzZseWx) {
        this.fzZseWx = fzZseWx;
    }

    public BigDecimal getFzZje() {
        return fzZje;
    }

    public void setFzZje(BigDecimal fzZje) {
        this.fzZje = fzZje;
    }

    public BigDecimal getFzZse() {
        return fzZse;
    }

    public void setFzZse(BigDecimal fzZse) {
        this.fzZse = fzZse;
    }


    @Override
    public String toString() {
        return "AtfxJyqkXstjVO{" +
                "nd='" + nd + '\'' +
                ", jd='" + jd + '\'' +
                ", ny='" + ny + '\'' +
                ", fzZjeNx=" + fzZjeNx +
                ", fzZseNx=" + fzZseNx +
                ", fzZjeWx=" + fzZjeWx +
                ", fzZseWx=" + fzZseWx +
                ", fzZje=" + fzZje +
                ", fzZse=" + fzZse +
                '}';
    }
}
