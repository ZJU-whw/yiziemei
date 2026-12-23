package com.tl.bjts.swgl.cxfw.model.vo.ajxx;

import com.tl.bjts.swgl.general.annotation.Dict;

/**
 * 说明：案件信息传递单列表行
 * 说明：枚举字段 *Mc 为服务端字典翻译后的中文，前端直接展示；日期在 SQL 层 TO_CHAR 归一为 String
 * 作者：Mamf
 * 日期：2026-11-27
 */
public class AjxxCdListVO {

    /** 传递单主键（稽查案件UUID） */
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

    /** 复核日期 */
    private String fhrq;

    /** 复核人代码 */
    private String fhrDm;

    /** 案件信息(传递)状态代码 */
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
