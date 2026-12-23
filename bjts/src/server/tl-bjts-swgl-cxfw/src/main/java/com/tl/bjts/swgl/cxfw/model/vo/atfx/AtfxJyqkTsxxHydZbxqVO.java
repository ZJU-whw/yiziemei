package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.math.BigDecimal;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-退税信息-货源地占比详情vo
 * @date : 2025/11/5 15:27
 */
public class AtfxJyqkTsxxHydZbxqVO {

    /**
     * 税务机关代码
     */
    private String swjgDm;

    /**
     * 税务机关名称
     */
    private String swjgMc;

    /**
     * 分组总计税金额
     */
    private BigDecimal fzZjsje;

    /**
     * 分组总税额
     */
    private BigDecimal fzZtse;

    /**
     * 占比
     */
    private BigDecimal zb;


    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getSwjgMc() {
        return swjgMc;
    }

    public void setSwjgMc(String swjgMc) {
        this.swjgMc = swjgMc;
    }

    public BigDecimal getFzZjsje() {
        return fzZjsje;
    }

    public void setFzZjsje(BigDecimal fzZjsje) {
        this.fzZjsje = fzZjsje;
    }

    public BigDecimal getFzZtse() {
        return fzZtse;
    }

    public void setFzZtse(BigDecimal fzZtse) {
        this.fzZtse = fzZtse;
    }

    public BigDecimal getZb() {
        return zb;
    }

    public void setZb(BigDecimal zb) {
        this.zb = zb;
    }


    @Override
    public String toString() {
        return "AtfxJyqkTsxxHydZbxqVO{" +
                "swjgDm='" + swjgDm + '\'' +
                ", swjgMc='" + swjgMc + '\'' +
                ", fzZjsje=" + fzZjsje +
                ", fzZtse=" + fzZtse +
                ", zb=" + zb +
                '}';
    }
}
