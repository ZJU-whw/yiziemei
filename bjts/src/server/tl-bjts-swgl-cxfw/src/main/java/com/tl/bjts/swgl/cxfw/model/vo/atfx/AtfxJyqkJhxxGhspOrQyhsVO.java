package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.math.BigDecimal;

/**
 * @author : sxf
 * @description : 案头分析-经营请款-进货信息-查询供货商商品/供应企业户数详情
 * @date : 2025/11/3 18:29
 */
public class AtfxJyqkJhxxGhspOrQyhsVO {

    /**
     * 供应商识别号
     */
    private String gyssbh;

    /**
     * 供应商名称
     */
    private String gysmc;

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


    public String getGyssbh() {
        return gyssbh;
    }

    public void setGyssbh(String gyssbh) {
        this.gyssbh = gyssbh;
    }

    public String getGysmc() {
        return gysmc;
    }

    public void setGysmc(String gysmc) {
        this.gysmc = gysmc;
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


    @Override
    public String toString() {
        return "AtfxJyqkJhxxGhspOrqyhsVO{" +
                "gyssbh='" + gyssbh + '\'' +
                ", gysmc='" + gysmc + '\'' +
                ", sphfwssflhbbm='" + sphfwssflhbbm + '\'' +
                ", hwhyslwfwmc='" + hwhyslwfwmc + '\'' +
                ", fzZje=" + fzZje +
                ", fzZse=" + fzZse +
                ", jeZb=" + jeZb +
                ", jeTb=" + jeTb +
                '}';
    }
}
