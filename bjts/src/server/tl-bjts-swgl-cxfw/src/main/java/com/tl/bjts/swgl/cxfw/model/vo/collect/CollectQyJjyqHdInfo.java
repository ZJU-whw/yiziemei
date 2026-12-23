package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/6/6 17:14
 * @description：
 */
public class CollectQyJjyqHdInfo {

    /**
     * 税务机关代码
     */
    @ExcelSetting(colTitleName = "税务机关代码",isFirst = true)
    private String swjgDm;
    /**
     * 税务机关名称
     */
    @ExcelSetting(colTitleName = "税务机关名称")
    private String swjgMc;
    /**
     * 纳税人识别号
     */
    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh;
    /**
     * 企业名称
     */
    @ExcelSetting(colTitleName = "企业名称")
    private String nsrmc;
    /**
     * 核实函签发日期
     */
    @ExcelSetting(colTitleName = "核实函签发日期",datePattern = "yyyy-MM-dd")
    private String qfrq;
    /**
     * 复核截至日期
     */
    @ExcelSetting(colTitleName = "复核截至日期",datePattern = "yyyy-MM-dd")
    private String fuhjzrq;
    /**
     * 延期日期
     */
    @ExcelSetting(colTitleName = "延期日期",datePattern = "yyyy-MM-dd")
    private String yqrq;
    /**
     * 延期复核原因
     */
    @ExcelSetting(colTitleName = "延期复核原因")
    private String yqfhyy;
    /**
     * 核实函编号
     */
    @ExcelSetting(colTitleName = "核实函编号")
    private String hshbh;
    /**
     * 剩余天数
     */
    @ExcelSetting(colTitleName = "剩余天数")
    private BigDecimal syts;

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getSwjgMc() {
        return swjgMc;
    }

    public void setSwjgMc(String swjgMc) {
        this.swjgMc = swjgMc;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getQfrq() {
        return qfrq;
    }

    public void setQfrq(String qfrq) {
        this.qfrq = qfrq;
    }

    public String getFuhjzrq() {
        return fuhjzrq;
    }

    public void setFuhjzrq(String fuhjzrq) {
        this.fuhjzrq = fuhjzrq;
    }

    public String getYqrq() {
        return yqrq;
    }

    public void setYqrq(String yqrq) {
        this.yqrq = yqrq;
    }

    public String getYqfhyy() {
        return yqfhyy;
    }

    public void setYqfhyy(String yqfhyy) {
        this.yqfhyy = yqfhyy;
    }

    public String getHshbh() {
        return hshbh;
    }

    public void setHshbh(String hshbh) {
        this.hshbh = hshbh;
    }

    public BigDecimal getSyts() {
        return syts;
    }

    public void setSyts(BigDecimal syts) {
        this.syts = syts;
    }
}
