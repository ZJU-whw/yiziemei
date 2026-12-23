package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.math.BigDecimal;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-出口统计vo
 * @date : 2025/10/31 11:44
 */
public class AtfxJyqkCktjVO {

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
     * 分组总报关单份数
     */
    private BigDecimal fzZbgdfs;

    /**
     * 分组总货物明细条数
     */
    private BigDecimal fzZhwmxts;

    /**
     * 分组总美元离岸价
     */
    private BigDecimal fzZmylaj;

    /**
     * 分组总人民币离岸价
     */
    private BigDecimal fzZrmblaj;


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

    public BigDecimal getFzZbgdfs() {
        return fzZbgdfs;
    }

    public void setFzZbgdfs(BigDecimal fzZbgdfs) {
        this.fzZbgdfs = fzZbgdfs;
    }

    public BigDecimal getFzZhwmxts() {
        return fzZhwmxts;
    }

    public void setFzZhwmxts(BigDecimal fzZhwmxts) {
        this.fzZhwmxts = fzZhwmxts;
    }

    public BigDecimal getFzZmylaj() {
        return fzZmylaj;
    }

    public void setFzZmylaj(BigDecimal fzZmylaj) {
        this.fzZmylaj = fzZmylaj;
    }

    public BigDecimal getFzZrmblaj() {
        return fzZrmblaj;
    }

    public void setFzZrmblaj(BigDecimal fzZrmblaj) {
        this.fzZrmblaj = fzZrmblaj;
    }


    @Override
    public String toString() {
        return "AtfxJyqkCktjVO{" +
                "nd='" + nd + '\'' +
                ", jd='" + jd + '\'' +
                ", ny='" + ny + '\'' +
                ", fzZbgdfs=" + fzZbgdfs +
                ", fzZhwmxts=" + fzZhwmxts +
                ", fzZmylaj=" + fzZmylaj +
                ", fzZrmblaj=" + fzZrmblaj +
                '}';
    }
}
