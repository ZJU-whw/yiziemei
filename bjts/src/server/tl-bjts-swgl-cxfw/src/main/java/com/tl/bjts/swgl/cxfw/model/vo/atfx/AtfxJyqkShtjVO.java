package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.math.BigDecimal;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-收汇统计vo
 * @date : 2025/10/31 11:44
 */
public class AtfxJyqkShtjVO {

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
     * 分组总出口收汇金额（美元）
     */
    private BigDecimal fzZckshjemy;

    /**
     * 分组总出口收汇金额（人民币）
     */
    private BigDecimal fzZckshjermb;

    /**
     * 分组总其中跨境人民币金额
     */
    private BigDecimal fzZqzkjrmbje;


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

    public BigDecimal getFzZckshjemy() {
        return fzZckshjemy;
    }

    public void setFzZckshjemy(BigDecimal fzZckshjemy) {
        this.fzZckshjemy = fzZckshjemy;
    }

    public BigDecimal getFzZckshjermb() {
        return fzZckshjermb;
    }

    public void setFzZckshjermb(BigDecimal fzZckshjermb) {
        this.fzZckshjermb = fzZckshjermb;
    }

    public BigDecimal getFzZqzkjrmbje() {
        return fzZqzkjrmbje;
    }

    public void setFzZqzkjrmbje(BigDecimal fzZqzkjrmbje) {
        this.fzZqzkjrmbje = fzZqzkjrmbje;
    }


    @Override
    public String toString() {
        return "AtfxJyqkShtjVO{" +
                "nd='" + nd + '\'' +
                ", jd='" + jd + '\'' +
                ", ny='" + ny + '\'' +
                ", fzZckshjemy=" + fzZckshjemy +
                ", fzZckshjermb=" + fzZckshjermb +
                ", fzZqzkjrmbje=" + fzZqzkjrmbje +
                '}';
    }
}
