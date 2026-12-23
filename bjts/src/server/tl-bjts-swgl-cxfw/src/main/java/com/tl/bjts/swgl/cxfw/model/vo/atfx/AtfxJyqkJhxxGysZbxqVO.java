package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.bjts.swgl.general.annotation.Dict;

import java.math.BigDecimal;

/**
 * @author : sxf
 * @description : 案头分析-经营请款-进货信息-供应商占比详情vo
 * @date : 2025/11/3 16:30
 */
public class AtfxJyqkJhxxGysZbxqVO {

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

    /**
     * 供应商省局代码
     */
    private String gysSjswjgDm;

    /**
     * 供应商地市局代码
     */
    private String gysDsswjgDm;

    /**
     * 供应商区县局代码
     */
    private String gysQxswjgDm;

    /**
     * 供应商省市县税务机关名称
     */
    private String gysSsxSwjgmc;

    /**
     * 供应商给本企业首次开票日期
     */
    private String gysSckprq;

    /**
     * 供应商给本企业首次退税申报日期
     */
    private String gysSctssbrq;

    /**
     * 供应商在本省开票户数
     */
    private BigDecimal gysBskphs;

    /**
     * 供应商给本省企业最早开票日期
     */
    private String gysBssckprq;

    /**
     * 供应商登记日期（仅限省内供货企业）
     */
    private String gysDjrq;

    /**
     * 供应商纳税人状态代码（仅限省内供货企业）
     */
    private String gysNsrztDm;

    /**
     * 供应商纳税人状态名称
     */
    @Dict("nsrzt")
    private String gysNsrztMc;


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

    public String getGysSjswjgDm() {
        return gysSjswjgDm;
    }

    public void setGysSjswjgDm(String gysSjswjgDm) {
        this.gysSjswjgDm = gysSjswjgDm;
    }

    public String getGysDsswjgDm() {
        return gysDsswjgDm;
    }

    public void setGysDsswjgDm(String gysDsswjgDm) {
        this.gysDsswjgDm = gysDsswjgDm;
    }

    public String getGysQxswjgDm() {
        return gysQxswjgDm;
    }

    public void setGysQxswjgDm(String gysQxswjgDm) {
        this.gysQxswjgDm = gysQxswjgDm;
    }

    public String getGysSsxSwjgmc() {
        return gysSsxSwjgmc;
    }

    public void setGysSsxSwjgmc(String gysSsxSwjgmc) {
        this.gysSsxSwjgmc = gysSsxSwjgmc;
    }

    public String getGysSckprq() {
        return gysSckprq;
    }

    public void setGysSckprq(String gysSckprq) {
        this.gysSckprq = gysSckprq;
    }

    public String getGysSctssbrq() {
        return gysSctssbrq;
    }

    public void setGysSctssbrq(String gysSctssbrq) {
        this.gysSctssbrq = gysSctssbrq;
    }

    public BigDecimal getGysBskphs() {
        return gysBskphs;
    }

    public void setGysBskphs(BigDecimal gysBskphs) {
        this.gysBskphs = gysBskphs;
    }

    public String getGysBssckprq() {
        return gysBssckprq;
    }

    public void setGysBssckprq(String gysBssckprq) {
        this.gysBssckprq = gysBssckprq;
    }

    public String getGysDjrq() {
        return gysDjrq;
    }

    public void setGysDjrq(String gysDjrq) {
        this.gysDjrq = gysDjrq;
    }

    public String getGysNsrztDm() {
        return gysNsrztDm;
    }

    public void setGysNsrztDm(String gysNsrztDm) {
        this.gysNsrztDm = gysNsrztDm;
    }

    public String getGysNsrztMc() {
        return gysNsrztMc;
    }

    public void setGysNsrztMc(String gysNsrztMc) {
        this.gysNsrztMc = gysNsrztMc;
    }

    @Override
    public String toString() {
        return "AtfxJyqkJhxxGysZbxqVO{" +
                "gyssbh='" + gyssbh + '\'' +
                ", gysmc='" + gysmc + '\'' +
                ", sphfwssflhbbm='" + sphfwssflhbbm + '\'' +
                ", hwhyslwfwmc='" + hwhyslwfwmc + '\'' +
                ", fzZje=" + fzZje +
                ", fzZse=" + fzZse +
                ", jeZb=" + jeZb +
                ", jeTb=" + jeTb +
                ", gysSjswjgDm='" + gysSjswjgDm + '\'' +
                ", gysDsswjgDm='" + gysDsswjgDm + '\'' +
                ", gysQxswjgDm='" + gysQxswjgDm + '\'' +
                ", gysSsxSwjgmc='" + gysSsxSwjgmc + '\'' +
                ", gysSckprq='" + gysSckprq + '\'' +
                ", gysSctssbrq='" + gysSctssbrq + '\'' +
                ", gysBskphs=" + gysBskphs +
                ", gysBssckprq='" + gysBssckprq + '\'' +
                ", gysDjrq='" + gysDjrq + '\'' +
                ", gysNsrztDm='" + gysNsrztDm + '\'' +
                ", gysNsrztMc='" + gysNsrztMc + '\'' +
                '}';
    }
}
