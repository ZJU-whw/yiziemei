package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.math.BigDecimal;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-出口信息-出口商品占比详情vo
 * @date : 2025/11/4 16:47
 */
public class AtfxJyqkCkxxCkspZbxqVO {

    /**
     * 编码
     */
    private String bm;

    /**
     * 名称
     */
    private String mc;

    /**
     * 分组总出口额人民币
     */
    private BigDecimal fzZckeRmb;

    /**
     * 分组总出口额美元
     */
    private BigDecimal fzZckeUsd;

    /**
     * 出口额占比
     */
    private BigDecimal ckeZb;

    /**
     * 出口额同比
     */
    private BigDecimal ckeTb;

    /**
     * 首次出口日期
     */
    private String scckrq;

    /**
     * 首次退税申报日期
     */
    private String sctssbrq;



    public String getBm() {
        return bm;
    }

    public void setBm(String bm) {
        this.bm = bm;
    }

    public String getMc() {
        return mc;
    }

    public void setMc(String mc) {
        this.mc = mc;
    }

    public BigDecimal getFzZckeRmb() {
        return fzZckeRmb;
    }

    public void setFzZckeRmb(BigDecimal fzZckeRmb) {
        this.fzZckeRmb = fzZckeRmb;
    }

    public BigDecimal getFzZckeUsd() {
        return fzZckeUsd;
    }

    public void setFzZckeUsd(BigDecimal fzZckeUsd) {
        this.fzZckeUsd = fzZckeUsd;
    }

    public BigDecimal getCkeZb() {
        return ckeZb;
    }

    public void setCkeZb(BigDecimal ckeZb) {
        this.ckeZb = ckeZb;
    }

    public BigDecimal getCkeTb() {
        return ckeTb;
    }

    public void setCkeTb(BigDecimal ckeTb) {
        this.ckeTb = ckeTb;
    }

    public String getScckrq() {
        return scckrq;
    }

    public void setScckrq(String scckrq) {
        this.scckrq = scckrq;
    }

    public String getSctssbrq() {
        return sctssbrq;
    }

    public void setSctssbrq(String sctssbrq) {
        this.sctssbrq = sctssbrq;
    }

    @Override
    public String toString() {
        return "AtfxJyqkCkxxCkspZbxqVO{" +
                "bm='" + bm + '\'' +
                ", mc='" + mc + '\'' +
                ", fzZckeRmb=" + fzZckeRmb +
                ", fzZckeUsd=" + fzZckeUsd +
                ", ckeZb=" + ckeZb +
                ", ckeTb=" + ckeTb +
                ", scckrq=" + scckrq +
                ", sctssbrq=" + sctssbrq +
                '}';
    }
}
