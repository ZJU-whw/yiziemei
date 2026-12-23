package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.math.BigDecimal;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-收汇信息-收汇币种占比详情vo
 * @date : 2025/11/5 17:48
 */
public class AtfxJyqkShxxShbzZbxqVO {

    /**
     * 出口收汇货币字母代码
     */
    private String ckshhbzmDm;

    /**
     * 分组总出口收汇金额（美元）
     */
    private BigDecimal fzZckshjemy;

    /**
     * 分组总出口收汇金额（人民币）
     */
    private BigDecimal fzZckshjermb;

    /**
     * 占比
     */
    private BigDecimal zb;

    /**
     * 同比
     */
    private BigDecimal tb;


    public String getCkshhbzmDm() {
        return ckshhbzmDm;
    }

    public void setCkshhbzmDm(String ckshhbzmDm) {
        this.ckshhbzmDm = ckshhbzmDm;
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
        return "AtfxJyqkShxxShbzZbxqVO{" +
                "ckshhbzmDm='" + ckshhbzmDm + '\'' +
                ", fzZckshjemy=" + fzZckshjemy +
                ", fzZckshjermb=" + fzZckshjermb +
                ", zb=" + zb +
                ", tb=" + tb +
                '}';
    }
}
