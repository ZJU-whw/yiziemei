package com.tl.bjts.swgl.cxfw.model.vo.ajxx;

import com.tl.bjts.swgl.general.annotation.Dict;

/**
 * 说明：案件信息传递单详情（单据弹窗八个章节，操作/审核/复核/查看四态共用）
 * 说明：日期在 SQL 层 TO_CHAR 归一为 String；pssfMc 为服务端按骗税手法 code 串翻译的名称串
 * 作者：Mamf
 * 日期：2026-11-27
 */
public class AjxxCdDetailVO {

    /** 传递单主键 */
    private String jcajxxuuid;

    private String ajmc;

    /** 出口企业名称 */
    private String nsrmc;

    /** 社会信用代码 */
    private String shxydm;

    /** 退税税务机关代码 */
    private String tsswjgDm;

    /** 退税税务机关名称 */
    private String tsswjgMc;

    /** 计算方法代码 */
    private String ckhwtmsjsff;

    /** 计算方法名称（字典 AJ_TMSJSFF） */
    @Dict("AJ_TMSJSFF")
    private String ckhwtmsjsffMc;

    /** 立案日期 */
    private String larq;

    /** 结案日期 */
    private String jarq;

    /** 检查所属期间起 */
    private String jcssqjq;

    /** 检查所属期间止 */
    private String jcssqjz;

    /** 检查日期起 */
    private String jcrqq;

    /** 检查结束日期 */
    private String jcjsrq;

    /** 检查部门名称 */
    private String jcbmMc;

    /** 税务处理决定书文号 */
    private String swcljds;

    /** 税务行政处罚决定书文号 */
    private String swxzcfjds;

    /** 案件来源及企业基本情况 */
    private String bcdxdjbqk;

    /** 违法事实1（税务处理决定书） */
    private String wfssSwcl;

    /** 违法事实2（税务处罚决定书） */
    private String wfssXzcf;

    /** 检查方法及取证要点 */
    private String jcqkjfxwt;

    /** 稽查处理建议 */
    private String clyjjjy;

    /** 定性处理及依据 */
    private String cljdjyj;

    /** 税务行政处罚依据 */
    private String swxzcfyj;

    /** 处罚决定 */
    private String cfjd;

    /** 案件启发与管理建议 */
    private String zgjy;

    /** 其他情况说明 */
    private String qtqksm;

    /** 案件信息(传递)状态代码 */
    private String ajxxzt;

    /** 状态名称（字典 AJ_XXZT） */
    @Dict("AJ_XXZT")
    private String ajxxztMc;

    /** 骗税商品代码 */
    private String spdm;

    /** 商品名称 */
    private String spmc;

    /** 骗税手法 code 逗号串 */
    private String pssf;

    /** 骗税手法名称串（服务端翻译） */
    private String pssfMc;

    /** 其他手法 */
    private String qtsf;

    /** 案件剖析报告附件 OSS 存储路径 */
    private String ajpxbg;

    /** 创建日期 */
    private String cjrq;

    /** 修改日期 */
    private String xgrq;

    /** 修改人代码 */
    private String xgrDm;

    /** 审核日期 */
    private String shrq;

    /** 审核人代码 */
    private String shrDm;

    /** 审核意见 */
    private String shyj;

    /** 复核日期 */
    private String fhrq;

    /** 复核人代码 */
    private String fhrDm;

    /** 复核意见 */
    private String fhyj;

    public String getAjmc() {
        return this.ajmc;

    }

    public void setAjmc(String ajmc) {
        this.ajmc = ajmc;
    }

    public String getJcajxxuuid() {
        return jcajxxuuid;
    }

    public void setJcajxxuuid(String jcajxxuuid) {
        this.jcajxxuuid = jcajxxuuid;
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

    public String getTsswjgDm() {
        return tsswjgDm;
    }

    public void setTsswjgDm(String tsswjgDm) {
        this.tsswjgDm = tsswjgDm;
    }

    public String getTsswjgMc() {
        return tsswjgMc;
    }

    public void setTsswjgMc(String tsswjgMc) {
        this.tsswjgMc = tsswjgMc;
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

    public String getLarq() {
        return larq;
    }

    public void setLarq(String larq) {
        this.larq = larq;
    }

    public String getJarq() {
        return jarq;
    }

    public void setJarq(String jarq) {
        this.jarq = jarq;
    }

    public String getJcssqjq() {
        return jcssqjq;
    }

    public void setJcssqjq(String jcssqjq) {
        this.jcssqjq = jcssqjq;
    }

    public String getJcssqjz() {
        return jcssqjz;
    }

    public void setJcssqjz(String jcssqjz) {
        this.jcssqjz = jcssqjz;
    }

    public String getJcrqq() {
        return jcrqq;
    }

    public void setJcrqq(String jcrqq) {
        this.jcrqq = jcrqq;
    }

    public String getJcjsrq() {
        return jcjsrq;
    }

    public void setJcjsrq(String jcjsrq) {
        this.jcjsrq = jcjsrq;
    }

    public String getJcbmMc() {
        return jcbmMc;
    }

    public void setJcbmMc(String jcbmMc) {
        this.jcbmMc = jcbmMc;
    }

    public String getSwcljds() {
        return swcljds;
    }

    public void setSwcljds(String swcljds) {
        this.swcljds = swcljds;
    }

    public String getSwxzcfjds() {
        return swxzcfjds;
    }

    public void setSwxzcfjds(String swxzcfjds) {
        this.swxzcfjds = swxzcfjds;
    }

    public String getBcdxdjbqk() {
        return bcdxdjbqk;
    }

    public void setBcdxdjbqk(String bcdxdjbqk) {
        this.bcdxdjbqk = bcdxdjbqk;
    }

    public String getWfssSwcl() {
        return wfssSwcl;
    }

    public void setWfssSwcl(String wfssSwcl) {
        this.wfssSwcl = wfssSwcl;
    }

    public String getWfssXzcf() {
        return wfssXzcf;
    }

    public void setWfssXzcf(String wfssXzcf) {
        this.wfssXzcf = wfssXzcf;
    }

    public String getJcqkjfxwt() {
        return jcqkjfxwt;
    }

    public void setJcqkjfxwt(String jcqkjfxwt) {
        this.jcqkjfxwt = jcqkjfxwt;
    }

    public String getClyjjjy() {
        return clyjjjy;
    }

    public void setClyjjjy(String clyjjjy) {
        this.clyjjjy = clyjjjy;
    }

    public String getCljdjyj() {
        return cljdjyj;
    }

    public void setCljdjyj(String cljdjyj) {
        this.cljdjyj = cljdjyj;
    }

    public String getSwxzcfyj() {
        return swxzcfyj;
    }

    public void setSwxzcfyj(String swxzcfyj) {
        this.swxzcfyj = swxzcfyj;
    }

    public String getCfjd() {
        return cfjd;
    }

    public void setCfjd(String cfjd) {
        this.cfjd = cfjd;
    }

    public String getZgjy() {
        return zgjy;
    }

    public void setZgjy(String zgjy) {
        this.zgjy = zgjy;
    }

    public String getQtqksm() {
        return qtqksm;
    }

    public void setQtqksm(String qtqksm) {
        this.qtqksm = qtqksm;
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

    public String getQtsf() {
        return qtsf;
    }

    public void setQtsf(String qtsf) {
        this.qtsf = qtsf;
    }

    public String getAjpxbg() {
        return ajpxbg;
    }

    public void setAjpxbg(String ajpxbg) {
        this.ajpxbg = ajpxbg;
    }

    public String getCjrq() {
        return cjrq;
    }

    public void setCjrq(String cjrq) {
        this.cjrq = cjrq;
    }

    public String getXgrq() {
        return xgrq;
    }

    public void setXgrq(String xgrq) {
        this.xgrq = xgrq;
    }

    public String getXgrDm() {
        return xgrDm;
    }

    public void setXgrDm(String xgrDm) {
        this.xgrDm = xgrDm;
    }

    public String getShrq() {
        return shrq;
    }

    public void setShrq(String shrq) {
        this.shrq = shrq;
    }

    public String getShrDm() {
        return shrDm;
    }

    public void setShrDm(String shrDm) {
        this.shrDm = shrDm;
    }

    public String getShyj() {
        return shyj;
    }

    public void setShyj(String shyj) {
        this.shyj = shyj;
    }

    public String getFhrq() {
        return fhrq;
    }

    public void setFhrq(String fhrq) {
        this.fhrq = fhrq;
    }

    public String getFhrDm() {
        return fhrDm;
    }

    public void setFhrDm(String fhrDm) {
        this.fhrDm = fhrDm;
    }

    public String getFhyj() {
        return fhyj;
    }

    public void setFhyj(String fhyj) {
        this.fhyj = fhyj;
    }
}
