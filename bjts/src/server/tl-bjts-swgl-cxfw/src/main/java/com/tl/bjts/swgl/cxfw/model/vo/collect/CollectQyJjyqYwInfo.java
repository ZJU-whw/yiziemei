package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/6/6 17:10
 * @description：即将逾期业务(企业)
 */
public class CollectQyJjyqYwInfo {

    /**
     * 税务机关代码
     */
    @ExcelSetting(colTitleName = "税务机关代码",isFirst = true)
    private String swjgDm;
    /**
     * 纳税人识别号
     */
    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh;
    /**
     * 税务机关名称
     */
    @ExcelSetting(colTitleName = "税务机关名称")
    private String swjgMc;
    /**
     * 企业名称
     */
    @ExcelSetting(colTitleName = "企业名称")
    private String nsrmc;
    /**
     * 业务名称
     */
    @ExcelSetting(colTitleName = "业务名称")
    private String ywmc;
    /**
     * 所属期
     */
    @ExcelSetting(colTitleName = "所属期")
    private String ssq;
    /**
     * 申报批次
     */
    @ExcelSetting(colTitleName = "申报批次")
    private String sbpc;
    /**
     * 启动时间
     */
    @ExcelSetting(colTitleName = "启动时间",datePattern = "yyyy-MM-dd hh:mm:ss")
    private String qdsj;
    /**
     * 受理时间
     */
    @ExcelSetting(colTitleName = "受理时间",datePattern = "yyyy-MM-dd hh:mm:ss")
    private String slsj;
    /**
     * 已办理工作日
     */
    @ExcelSetting(colTitleName = "已办理工作日")
    private BigDecimal yblgzr;
    /**
     * 经办人
     */
    @ExcelSetting(colTitleName = "经办人")
    private String jbr;
    /**
     * 任务状态
     */
    @ExcelSetting(colTitleName = "任务状态")
    private String rwzt;
    /**
     * 考核截至时间
     */
    @ExcelSetting(colTitleName = "考核截至时间",datePattern = "yyyy-MM-dd hh:mm:ss")
    private String khjzsj;

    /**
     * 剩余天数
     */
    @ExcelSetting(colTitleName = "剩余天数")
    private BigDecimal syts;

    /**
     * 分类管理等级
     */
    private String flgldj;

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getSwjgMc() {
        return swjgMc;
    }

    public void setSwjgMc(String swjgMc) {
        this.swjgMc = swjgMc;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getYwmc() {
        return ywmc;
    }

    public void setYwmc(String ywmc) {
        this.ywmc = ywmc;
    }

    public String getSsq() {
        return ssq;
    }

    public void setSsq(String ssq) {
        this.ssq = ssq;
    }

    public String getSbpc() {
        return sbpc;
    }

    public void setSbpc(String sbpc) {
        this.sbpc = sbpc;
    }

    public String getQdsj() {
        return qdsj;
    }

    public void setQdsj(String qdsj) {
        this.qdsj = qdsj;
    }

    public String getSlsj() {
        return slsj;
    }

    public void setSlsj(String slsj) {
        this.slsj = slsj;
    }

    public BigDecimal getYblgzr() {
        return yblgzr;
    }

    public void setYblgzr(BigDecimal yblgzr) {
        this.yblgzr = yblgzr;
    }

    public String getJbr() {
        return jbr;
    }

    public void setJbr(String jbr) {
        this.jbr = jbr;
    }

    public String getRwzt() {
        return rwzt;
    }

    public void setRwzt(String rwzt) {
        this.rwzt = rwzt;
    }

    public String getKhjzsj() {
        return khjzsj;
    }

    public void setKhjzsj(String khjzsj) {
        this.khjzsj = khjzsj;
    }

    public BigDecimal getSyts() {
        return syts;
    }

    public void setSyts(BigDecimal syts) {
        this.syts = syts;
    }

    public String getFlgldj() {
        return flgldj;
    }

    public void setFlgldj(String flgldj) {
        this.flgldj = flgldj;
    }
}
