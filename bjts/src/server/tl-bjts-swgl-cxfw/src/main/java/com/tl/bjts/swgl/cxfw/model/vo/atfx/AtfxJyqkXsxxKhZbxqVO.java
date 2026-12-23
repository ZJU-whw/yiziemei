package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.math.BigDecimal;

/**
 * @author : sxf
 * @description : 案头分析-经营请款-销售信息-客户占比详情详情vo
 * @date : 2025/11/4 13:59
 */
public class AtfxJyqkXsxxKhZbxqVO {

    /**
     * 客户名称
     */
    private String khmc;

    /**
     * 商品和服务税收分类合并编码
     */
    private String sphfwssflhbbm;

    /**
     * 货物或应税劳务、服务名称
     */
    private String hwhyslwfwmc;

    /**
     * 分组总金额
     */
    private BigDecimal fzZje;

    /**
     * 分组总税额
     */
    private BigDecimal fzZse;

    /**
     * 金额占比
     */
    private BigDecimal jeZb;

    /**
     * 金额同比
     */
    private BigDecimal jeTb;

    /**
     * 是否境外客户（是/否）
     */
    private String sfjwkh;

    /**
     * 购买方首次开票日期
     */
    private String gmfSckprq;

    /**
     * 购买方国别地区
     */
    private String gmfGbdq;


    public String getKhmc() {
        return khmc;
    }

    public void setKhmc(String khmc) {
        this.khmc = khmc;
    }

    public String getSphfwssflhbbm() {
        return sphfwssflhbbm;
    }

    public void setSphfwssflhbbm(String sphfwssflhbbm) {
        this.sphfwssflhbbm = sphfwssflhbbm;
    }

    public String getHwhyslwfwmc() {
        return hwhyslwfwmc;
    }

    public void setHwhyslwfwmc(String hwhyslwfwmc) {
        this.hwhyslwfwmc = hwhyslwfwmc;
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

    public BigDecimal getJeZb() {
        return jeZb;
    }

    public void setJeZb(BigDecimal jeZb) {
        this.jeZb = jeZb;
    }

    public BigDecimal getJeTb() {
        return jeTb;
    }

    public void setJeTb(BigDecimal jeTb) {
        this.jeTb = jeTb;
    }

    public String getSfjwkh() {
        return sfjwkh;
    }

    public void setSfjwkh(String sfjwkh) {
        this.sfjwkh = sfjwkh;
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


    @Override
    public String toString() {
        return "AtfxJyqkXsxxKhZbxqVO{" +
                "khmc='" + khmc + '\'' +
                ", sphfwssflhbbm='" + sphfwssflhbbm + '\'' +
                ", hwhyslwfwmc='" + hwhyslwfwmc + '\'' +
                ", fzZje=" + fzZje +
                ", fzZse=" + fzZse +
                ", jeZb=" + jeZb +
                ", jeTb=" + jeTb +
                ", sfjwkh='" + sfjwkh + '\'' +
                ", gmfSckprq='" + gmfSckprq + '\'' +
                ", gmfGbdq='" + gmfGbdq + '\'' +
                '}';
    }
}
