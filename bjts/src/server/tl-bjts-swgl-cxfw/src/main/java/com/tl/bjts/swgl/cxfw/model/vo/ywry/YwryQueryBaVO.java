package com.tl.bjts.swgl.cxfw.model.vo.ywry;

import java.math.BigDecimal;

import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

/**
 * 说明：备案情况查询 —— 业务员视角列表出参（一行一条备案记录）
 * 说明：本页不做列配置，导出列固定为 @ExcelSetting 标注的全部 11 列，baId 与 djxh 不参与导出
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class YwryQueryBaVO {

    @ExcelSetting(colTitleName = "企业名称", isFirst = true, nextColName = "nsrsbh")
    private String qymc;

    @ExcelSetting(colTitleName = "纳税人识别号", nextColName = "swjgmc")
    private String nsrsbh;

    @ExcelSetting(colTitleName = "主管退税机关", nextColName = "ywyxm")
    private String swjgmc;

    @ExcelSetting(colTitleName = "业务员姓名", nextColName = "zjlx")
    private String ywyxm;

    @ExcelSetting(colTitleName = "证件类型", nextColName = "zjhm")
    @Dict("YWY_ZJLX")
    private String zjlx;

    @ExcelSetting(colTitleName = "证件号码", nextColName = "bazt")
    private String zjhm;

    @ExcelSetting(colTitleName = "备案状态", nextColName = "basj")
    @Dict("YWY_BAZT")
    private String bazt;

    @ExcelSetting(colTitleName = "备案时间", nextColName = "qygllx")
    private String basj;

    @ExcelSetting(colTitleName = "关联类型", nextColName = "gzrqKs")
    @Dict("YWY_QYGLLX")
    private String qygllx;

    @ExcelSetting(colTitleName = "工作日期起", nextColName = "gzrqJz")
    private String gzrqKs;

    @ExcelSetting(colTitleName = "工作日期止", nextColName = "ywyzt")
    private String gzrqJz;

    @ExcelSetting(colTitleName = "业务员状态", isLast = true)
    @Dict("YWY_YWYZT")
    private String ywyzt;

    public String getQygllx() {
        return this.qygllx;

    }

    public void setQygllx(String qygllx) {
        this.qygllx = qygllx;
    }

    /**
     * 备案ID，调用明细接口时带入，不参与导出
     */
    private BigDecimal baId;

    /**
     * 企业登记序号，下钻用，不参与导出
     */
    private String djxh;

    public String getQymc() {
        return qymc;
    }

    public void setQymc(String qymc) {
        this.qymc = qymc;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public String getYwyxm() {
        return ywyxm;
    }

    public void setYwyxm(String ywyxm) {
        this.ywyxm = ywyxm;
    }

    public String getZjlx() {
        return zjlx;
    }

    public void setZjlx(String zjlx) {
        this.zjlx = zjlx;
    }

    public String getZjhm() {
        return zjhm;
    }

    public void setZjhm(String zjhm) {
        this.zjhm = zjhm;
    }

    public String getBazt() {
        return bazt;
    }

    public void setBazt(String bazt) {
        this.bazt = bazt;
    }

    public String getBasj() {
        return basj;
    }

    public void setBasj(String basj) {
        this.basj = basj;
    }

    public String getGzrqKs() {
        return gzrqKs;
    }

    public void setGzrqKs(String gzrqKs) {
        this.gzrqKs = gzrqKs;
    }

    public String getGzrqJz() {
        return gzrqJz;
    }

    public void setGzrqJz(String gzrqJz) {
        this.gzrqJz = gzrqJz;
    }

    public String getYwyzt() {
        return ywyzt;
    }

    public void setYwyzt(String ywyzt) {
        this.ywyzt = ywyzt;
    }

    public BigDecimal getBaId() {
        return baId;
    }

    public void setBaId(BigDecimal baId) {
        this.baId = baId;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }
}
