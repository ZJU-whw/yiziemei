package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.math.BigDecimal;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-退税信息-出口商品占比详情vo
 * @date : 2025/11/5 15:27
 */
public class AtfxJyqkTsxxCkspZbxqVO {

    /**
     * 出口商品代码
     */
    private String ckspDm;

    /**
     * 出口商品名称
     */
    private String ckspmc;

    /**
     * 分组总申报美元离岸价
     */
    private BigDecimal fzZmylaj;

    /**
     * 分组总计税金额
     */
    private BigDecimal fzZjsje;

    /**
     * 分组总退税额+免抵额
     */
    private BigDecimal fzZtseMde;

    /**
     * 占比
     */
    private BigDecimal zb;

    /**
     * 首次出口日期
     */
    private String scckrq;

    /**
     * 首次退税申报日期
     */
    private String sctssbrq;


    public String getCkspDm() {
        return ckspDm;
    }

    public void setCkspDm(String ckspDm) {
        this.ckspDm = ckspDm;
    }

    public String getCkspmc() {
        return ckspmc;
    }

    public void setCkspmc(String ckspmc) {
        this.ckspmc = ckspmc;
    }

    public BigDecimal getFzZmylaj() {
        return fzZmylaj;
    }

    public void setFzZmylaj(BigDecimal fzZmylaj) {
        this.fzZmylaj = fzZmylaj;
    }

    public BigDecimal getFzZjsje() {
        return fzZjsje;
    }

    public void setFzZjsje(BigDecimal fzZjsje) {
        this.fzZjsje = fzZjsje;
    }

    public BigDecimal getFzZtseMde() {
        return fzZtseMde;
    }

    public void setFzZtseMde(BigDecimal fzZtseMde) {
        this.fzZtseMde = fzZtseMde;
    }

    public BigDecimal getZb() {
        return zb;
    }

    public void setZb(BigDecimal zb) {
        this.zb = zb;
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
        return "AtfxJyqkTsxxCkspZbxqVO{" +
                "ckspDm='" + ckspDm + '\'' +
                ", ckspmc='" + ckspmc + '\'' +
                ", fzZmylaj='" + fzZmylaj + '\'' +
                ", fzZjsje='" + fzZjsje + '\'' +
                ", fzZtseMde='" + fzZtseMde + '\'' +
                ", zb='" + zb + '\'' +
                ", scckrq='" + scckrq + '\'' +
                ", sctssbrq='" + sctssbrq + '\'' +
                '}';
    }
}
