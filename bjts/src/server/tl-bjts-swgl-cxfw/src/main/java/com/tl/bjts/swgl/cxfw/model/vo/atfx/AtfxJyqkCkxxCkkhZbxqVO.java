package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.math.BigDecimal;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-出口信息-出口客户占比详情vo
 * @date : 2025/11/4 16:47
 */
public class AtfxJyqkCkxxCkkhZbxqVO {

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
     * 购买方首次销售日期
     */
    private String gmfSckprq;

    /**
     * 购买方国别（国内省外为省、省内为地市）
     */
    private String gmfGbdq;

    /**
     * 购买方国别（国内省外为省、省内为地市）名称
     */
    private String gmfGbdqMc;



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

    public String getGmfSckprq() {
        return gmfSckprq;
    }

    public void setGmfSckprq(String gmfSckprq) {
        this.gmfSckprq = gmfSckprq;
    }

    public String getGmfGbdq() {
        return gmfGbdq;
    }

    public void setGmfGbdq(String gmfGbdq) {
        this.gmfGbdq = gmfGbdq;
    }

    public String getGmfGbdqMc() {
        return gmfGbdqMc;
    }

    public void setGmfGbdqMc(String gmfGbdqMc) {
        this.gmfGbdqMc = gmfGbdqMc;
    }

    @Override
    public String toString() {
        return "AtfxJyqkCkxxCkkhZbxqVO{" +
                "bm='" + bm + '\'' +
                ", mc='" + mc + '\'' +
                ", fzZckeRmb=" + fzZckeRmb +
                ", fzZckeUsd=" + fzZckeUsd +
                ", ckeZb=" + ckeZb +
                ", ckeTb=" + ckeTb +
                ", gmfSckprq='" + gmfSckprq + '\'' +
                ", gmfGbdq='" + gmfGbdq + '\'' +
                ", gmfGbdqMc='" + gmfGbdqMc + '\'' +
                '}';
    }
}
