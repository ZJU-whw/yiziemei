package com.tl.bjts.swgl.cxfw.model.vo.ajxx;

import com.tl.bjts.swgl.general.annotation.Dict;

/**
 * 说明：共享库列表行（仅状态6归档案件，全省可检索）
 * 说明：pssfMc 为服务端按骗税手法 code 串翻译的名称串
 * 作者：Mamf
 * 日期：2026-11-27
 */
public class AjxxGxkListVO {

    /** 传递单主键 */
    private String jcajxxuuid;

    /** 退税税务机关名称 */
    private String tsswjgMc;

    /** 出口企业名称 */
    private String nsrmc;

    /** 社会信用代码 */
    private String shxydm;

    /** 计算方法代码 */
    private String ckhwtmsjsff;

    /** 计算方法名称（字典 AJ_TMSJSFF） */
    @Dict("AJ_TMSJSFF")
    private String ckhwtmsjsffMc;

    /** 案件名称 */
    private String ajmc;

    /** 骗税商品代码 */
    private String spdm;

    /** 商品名称 */
    private String spmc;

    /** 骗税手法 code 逗号串 */
    private String pssf;

    /** 骗税手法名称串（服务端翻译） */
    private String pssfMc;

    /** 复核日期 */
    private String fhrq;

    /** 状态代码（恒为6） */
    private String ajxxzt;

    /** 状态名称（字典 AJ_XXZT） */
    @Dict("AJ_XXZT")
    private String ajxxztMc;

    public String getJcajxxuuid() {
        return jcajxxuuid;
    }

    public void setJcajxxuuid(String jcajxxuuid) {
        this.jcajxxuuid = jcajxxuuid;
    }

    public String getTsswjgMc() {
        return tsswjgMc;
    }

    public void setTsswjgMc(String tsswjgMc) {
        this.tsswjgMc = tsswjgMc;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getShxydm() {
        return shxydm;
    }

    public void setShxydm(String shxydm) {
        this.shxydm = shxydm;
    }

    public String getCkhwtmsjsff() {
        return ckhwtmsjsff;
    }

    public void setCkhwtmsjsff(String ckhwtmsjsff) {
        this.ckhwtmsjsff = ckhwtmsjsff;
    }

    public String getCkhwtmsjsffMc() {
        return ckhwtmsjsffMc;
    }

    public void setCkhwtmsjsffMc(String ckhwtmsjsffMc) {
        this.ckhwtmsjsffMc = ckhwtmsjsffMc;
    }

    public String getAjmc() {
        return ajmc;
    }

    public void setAjmc(String ajmc) {
        this.ajmc = ajmc;
    }

    public String getSpdm() {
        return spdm;
    }

    public void setSpdm(String spdm) {
        this.spdm = spdm;
    }

    public String getSpmc() {
        return spmc;
    }

    public void setSpmc(String spmc) {
        this.spmc = spmc;
    }

    public String getPssf() {
        return pssf;
    }

    public void setPssf(String pssf) {
        this.pssf = pssf;
    }

    public String getPssfMc() {
        return pssfMc;
    }

    public void setPssfMc(String pssfMc) {
        this.pssfMc = pssfMc;
    }

    public String getFhrq() {
        return fhrq;
    }

    public void setFhrq(String fhrq) {
        this.fhrq = fhrq;
    }

    public String getAjxxzt() {
        return ajxxzt;
    }

    public void setAjxxzt(String ajxxzt) {
        this.ajxxzt = ajxxzt;
    }

    public String getAjxxztMc() {
        return ajxxztMc;
    }

    public void setAjxxztMc(String ajxxztMc) {
        this.ajxxztMc = ajxxztMc;
    }
}
