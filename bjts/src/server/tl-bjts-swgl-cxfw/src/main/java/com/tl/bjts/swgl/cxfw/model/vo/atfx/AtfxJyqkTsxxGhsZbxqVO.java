package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.math.BigDecimal;

/**
 * @author : sxf
 * @description : 案头分析-经营情况-退税信息-供货商占比详情vo
 * @date : 2025/11/5 15:27
 */
public class AtfxJyqkTsxxGhsZbxqVO {

    /**
     * 供应商识别号
     */
    private String gyssbh;

    /**
     * 供应商名称
     */
    private String gysmc;

    /**
     * 分组总计税金额
     */
    private BigDecimal fzZjsje;

    /**
     * 分组总退税额
     */
    private BigDecimal fzZtse;

    /**
     * 占比
     */
    private BigDecimal zb;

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


    @Override
    public String toString() {
        return "AtfxJyqkTsxxGhsZbxqVO{" +
                "gyssbh='" + gyssbh + '\'' +
                ", gysmc='" + gysmc + '\'' +
                ", fzZjsje=" + fzZjsje +
                ", fzZtse=" + fzZtse +
                ", zb=" + zb +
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
                '}';
    }
}
