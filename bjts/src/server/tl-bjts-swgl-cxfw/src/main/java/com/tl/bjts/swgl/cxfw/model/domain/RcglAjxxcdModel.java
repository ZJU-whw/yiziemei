package com.tl.bjts.swgl.cxfw.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * 说明：案件信息传递单（TL_TSSH.RCGL_AJXXCDD）
 * 说明：主键 JCAJXXUUID 取金三 HX_JC.JC_AJXX 的 UUID，本库不建序列
 * 说明：主体字段由中台定时任务从金三 HX_* 提取回填；本服务仅维护补充资料与工作流字段
 * 作者：Mamf
 * 日期：2026-11-27
 */
@Table(name = "RCGL_AJXXCDD", schema = "TL_TSSH")
public class RcglAjxxcdModel implements Serializable {

    /** 稽查案件信息UUID（主键） */
    @Id
    @Column(name = "JCAJXXUUID")
    private String jcajxxuuid;

    /** 登记序号 */
    @Column(name = "DJXH")
    private BigDecimal djxh;

    /** 出口企业名称 */
    @Column(name = "NSRMC")
    private String nsrmc;

    /** 社会信用代码 */
    @Column(name = "SHXYDM")
    private String shxydm;

    /** 退税税务机关代码 */
    @Column(name = "TSSWJG_DM")
    private String tsswjgDm;

    /** 退税税务机关名称 */
    @Column(name = "TSSWJG_MC")
    private String tsswjgMc;

    /** 出口货物退(免)税计算方法代码 */
    @Column(name = "CKHWTMSJSFF_DM")
    private String ckhwtmsjsffDm;

    /** 案件名称 */
    @Column(name = "AJMC")
    private String ajmc;

    /** 立案日期 */
    @Column(name = "LARQ")
    private Date larq;

    /** 结案日期 */
    @Column(name = "JARQ")
    private Date jarq;

    /** 检查所属期间起 */
    @Column(name = "JCSSQJQ")
    private Date jcssqjq;

    /** 检查所属期间止 */
    @Column(name = "JCSSQJZ")
    private Date jcssqjz;

    /** 检查日期起 */
    @Column(name = "JCRQQ")
    private Date jcrqq;

    /** 检查结束日期 */
    @Column(name = "JCJSRQ")
    private Date jcjsrq;

    /** 检查部门代码 */
    @Column(name = "JCBM_DM")
    private String jcbmDm;

    /** 检查部门名称 */
    @Column(name = "JCBM_MC")
    private String jcbmMc;

    /** 税务处理决定书文号 */
    @Column(name = "SWCLJDS")
    private String swcljds;

    /** 税务行政处罚决定书文号 */
    @Column(name = "SWXZCFJDS")
    private String swxzcfjds;

    /** 案件来源及企业基本情况 */
    @Column(name = "BCDXDJBQK")
    private String bcdxdjbqk;

    /** 违法事实1（税务处理决定书） */
    @Column(name = "WFSS_SWCL")
    private String wfssSwcl;

    /** 违法事实2（税务处罚决定书） */
    @Column(name = "WFSS_XZCF")
    private String wfssXzcf;

    /** 检查方法及取证要点 */
    @Column(name = "JCQKJFXWT")
    private String jcqkjfxwt;

    /** 稽查处理建议 */
    @Column(name = "CLYJJJY")
    private String clyjjjy;

    /** 定性处理及依据 */
    @Column(name = "CLJDJYJ")
    private String cljdjyj;

    /** 税务行政处罚依据 */
    @Column(name = "SWXZCFYJ")
    private String swxzcfyj;

    /** 处罚决定 */
    @Column(name = "CFJD")
    private String cfjd;

    /** 案件启发与管理建议 */
    @Column(name = "ZGJY")
    private String zgjy;

    /** 其他情况说明 */
    @Column(name = "QTQKSM")
    private String qtqksm;

    /** 创建日期 */
    @Column(name = "CJRQ")
    private Date cjrq;

    /** 商品代码集合 */
    @Column(name = "SPDM")
    private String spdm;

    /** 商品名称集合 */
    @Column(name = "SPMC")
    private String spmc;

    /** 骗税手法（code 逗号串） */
    @Column(name = "PSSF")
    private String pssf;

    /** 其他手法 */
    @Column(name = "QTSF")
    private String qtsf;

    /** 案件剖析报告附件（OSS 存储路径） */
    @Column(name = "AJPXBG")
    private String ajpxbg;

    /** 修改日期 */
    @Column(name = "XGRQ")
    private Date xgrq;

    /** 修改人代码 */
    @Column(name = "XGR_DM")
    private String xgrDm;

    /** 审核日期 */
    @Column(name = "SHRQ")
    private Date shrq;

    /** 审核人代码 */
    @Column(name = "SHR_DM")
    private String shrDm;

    /** 审核意见 */
    @Column(name = "SHYJ")
    private String shyj;

    /** 复核日期 */
    @Column(name = "FHRQ")
    private Date fhrq;

    /** 复核人代码 */
    @Column(name = "FHR_DM")
    private String fhrDm;

    /** 复核意见 */
    @Column(name = "FHYJ")
    private String fhyj;

    /** 案件信息(传递)状态 */
    @Column(name = "AJXXZT")
    private String ajxxzt;

    public String getJcajxxuuid() {
        return jcajxxuuid;
    }

    public void setJcajxxuuid(String jcajxxuuid) {
        this.jcajxxuuid = jcajxxuuid;
    }

    public BigDecimal getDjxh() {
        return this.djxh;

    }

    public void setDjxh(BigDecimal djxh) {
        this.djxh = djxh;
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

    public String getCkhwtmsjsffDm() {
        return ckhwtmsjsffDm;
    }

    public void setCkhwtmsjsffDm(String ckhwtmsjsffDm) {
        this.ckhwtmsjsffDm = ckhwtmsjsffDm;
    }

    public String getAjmc() {
        return ajmc;
    }

    public void setAjmc(String ajmc) {
        this.ajmc = ajmc;
    }

    public Date getLarq() {
        return larq;
    }

    public void setLarq(Date larq) {
        this.larq = larq;
    }

    public Date getJarq() {
        return jarq;
    }

    public void setJarq(Date jarq) {
        this.jarq = jarq;
    }

    public Date getJcssqjq() {
        return jcssqjq;
    }

    public void setJcssqjq(Date jcssqjq) {
        this.jcssqjq = jcssqjq;
    }

    public Date getJcssqjz() {
        return jcssqjz;
    }

    public void setJcssqjz(Date jcssqjz) {
        this.jcssqjz = jcssqjz;
    }

    public Date getJcrqq() {
        return jcrqq;
    }

    public void setJcrqq(Date jcrqq) {
        this.jcrqq = jcrqq;
    }

    public Date getJcjsrq() {
        return jcjsrq;
    }

    public void setJcjsrq(Date jcjsrq) {
        this.jcjsrq = jcjsrq;
    }

    public String getJcbmDm() {
        return jcbmDm;
    }

    public void setJcbmDm(String jcbmDm) {
        this.jcbmDm = jcbmDm;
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

    public Date getCjrq() {
        return cjrq;
    }

    public void setCjrq(Date cjrq) {
        this.cjrq = cjrq;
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

    public Date getXgrq() {
        return xgrq;
    }

    public void setXgrq(Date xgrq) {
        this.xgrq = xgrq;
    }

    public String getXgrDm() {
        return xgrDm;
    }

    public void setXgrDm(String xgrDm) {
        this.xgrDm = xgrDm;
    }

    public Date getShrq() {
        return shrq;
    }

    public void setShrq(Date shrq) {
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

    public Date getFhrq() {
        return fhrq;
    }

    public void setFhrq(Date fhrq) {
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

    public String getAjxxzt() {
        return ajxxzt;
    }

    public void setAjxxzt(String ajxxzt) {
        this.ajxxzt = ajxxzt;
    }
}
