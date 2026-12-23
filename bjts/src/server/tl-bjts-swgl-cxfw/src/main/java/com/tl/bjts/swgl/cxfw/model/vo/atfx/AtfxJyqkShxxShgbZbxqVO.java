package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.math.BigDecimal;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-收汇信息-收汇国别占比详情vo
 * @date : 2025/11/5 17:48
 */
public class AtfxJyqkShxxShgbZbxqVO {

    /**
     * 海关国家和地区数字代码
     */
    private String hggjhdqszDm;

    /**
     * 海关国家和地区数字名称
     */
    private String hggjhdqszMc;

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
    private BigDecimal fzZqzkjrmb;

    /**
     * 占比
     */
    private BigDecimal zb;

    /**
     * 同比
     */
    private BigDecimal tb;


    public String getHggjhdqszDm() {
        return hggjhdqszDm;
    }

    public void setHggjhdqszDm(String hggjhdqszDm) {
        this.hggjhdqszDm = hggjhdqszDm;
    }

    public String getHggjhdqszMc() {
        return hggjhdqszMc;
    }

    public void setHggjhdqszMc(String hggjhdqszMc) {
        this.hggjhdqszMc = hggjhdqszMc;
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

    public BigDecimal getFzZqzkjrmb() {
        return fzZqzkjrmb;
    }

    public void setFzZqzkjrmb(BigDecimal fzZqzkjrmb) {
        this.fzZqzkjrmb = fzZqzkjrmb;
    }

    public BigDecimal getZb() {
        return zb;
    }

    public void setZb(BigDecimal zb) {
        this.zb = zb;
    }

    public BigDecimal getTb() {
        return tb;
    }

    public void setTb(BigDecimal tb) {
        this.tb = tb;
    }


    @Override
    public String toString() {
        return "AtfxJyqkShxxShgbZbxqVO{" +
                "hggjhdqszDm='" + hggjhdqszDm + '\'' +
                "hggjhdqszMc='" + hggjhdqszMc + '\'' +
                ", fzZckshjemy=" + fzZckshjemy +
                ", fzZckshjermb=" + fzZckshjermb +
                ", fzZqzkjrmb=" + fzZqzkjrmb +
                ", zb=" + zb +
                ", tb=" + tb +
                '}';
    }
}
