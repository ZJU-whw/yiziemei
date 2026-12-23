package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.math.BigDecimal;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-退税统计vo
 * @date : 2025/10/31 11:44
 */
public class AtfxJyqkTstjVO {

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

    /**
     * 分组总退税额+免抵额
     */
    private BigDecimal fzZtseMde;

    /**
     * 分组总退税额
     */
    private BigDecimal fzZtse;

    /**
     * 分组总免抵额
     */
    private BigDecimal fzZmde;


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

    public BigDecimal getFzZtseMde() {
        return fzZtseMde;
    }

    public void setFzZtseMde(BigDecimal fzZtseMde) {
        this.fzZtseMde = fzZtseMde;
    }

    public BigDecimal getFzZtse() {
        return fzZtse;
    }

    public void setFzZtse(BigDecimal fzZtse) {
        this.fzZtse = fzZtse;
    }

    public BigDecimal getFzZmde() {
        return fzZmde;
    }

    public void setFzZmde(BigDecimal fzZmde) {
        this.fzZmde = fzZmde;
    }


    @Override
    public String toString() {
        return "AtfxJyqkTstjVO{" +
                "nd='" + nd + '\'' +
                ", jd='" + jd + '\'' +
                ", ny='" + ny + '\'' +
                ", fzZbgdfs=" + fzZbgdfs +
                ", fzZhwmxts=" + fzZhwmxts +
                ", fzZmylaj=" + fzZmylaj +
                ", fzZrmblaj=" + fzZrmblaj +
                ", fzZtseMde=" + fzZtseMde +
                ", fzZtse=" + fzZtse +
                ", fzZmde=" + fzZmde +
                '}';
    }

}
