package com.tl.bjts.swgl.cxfw.model.vo.nkgl;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2024/3/28 14:03
 * @description：
 */
public class NkglZbConfigVO {

    /**
     * 内控指标编号
     */
    @ExcelSetting(colTitleName = "指标编号",isFirst = true)
    private String nkzbbh;

    /**
     * 内控指标类别：综合管理类、申报管理类、函调管理类、风险管理类
     */
    @ExcelSetting(colTitleName = "指标类别")
    private String nkzblb;

    /**
     * 内控指标名称
     */
    @ExcelSetting(colTitleName = "指标名称")
    private String nkzbmc;

    /**
     * 内控风险等级：高、中、低
     */
    @ExcelSetting(colTitleName = "风险等级")
    private String nkfxdj;

    /**
     * 内控业务领域：
     * 出口税收函调管理
     * 出口退（免）税备案事项
     * 出口退（免）税调查评估
     * 出口退（免）税分类管理
     * 出口退（免）税风险管理
     * 出口退（免）税岗位设置
     * 出口退（免）税审核
     * 出口退（免）税实地核查
     */
    @ExcelSetting(colTitleName = "业务领域")
    private String nkywly;

    /**
     * 内控业务描述
     */
    @ExcelSetting(colTitleName = "业务描述")
    private String nkywms;

    /**
     * 内控数据来源
     */
    @ExcelSetting(colTitleName = "数据来源")
    private String nksjly;

    /**
     * 内控口径描述
     */
    @ExcelSetting(colTitleName = "口径说明")
    private String nkkjms;

    /**
     * 事前提醒类型：0-否、1-是
     */
    @ExcelSetting(colTitleName = "事前提醒类型")
    private String sqtxlx;

    /**
     * 事中预警类型：0-否、1-是
     */
    @ExcelSetting(colTitleName = "事中预警类型")
    private String szyjlx;

    /**
     * 事后监督类型：0-否、1-是
     */
    @ExcelSetting(colTitleName = "事后监督类型")
    private String shjdlx;

    /**
     * 开始提醒工作日
     */
    @ExcelSetting(colTitleName = "开始提醒工作日")
    private BigDecimal kstxgzr;

    /**
     * 开始监督工作日
     */
    @ExcelSetting(colTitleName = "开始监督工作日")
    private BigDecimal ksjdgzr;

    public String getNkzbbh() {
        return nkzbbh;
    }

    public void setNkzbbh(String nkzbbh) {
        this.nkzbbh = nkzbbh;
    }

    public String getNkzblb() {
        return nkzblb;
    }

    public void setNkzblb(String nkzblb) {
        this.nkzblb = nkzblb;
    }

    public String getNkzbmc() {
        return nkzbmc;
    }

    public void setNkzbmc(String nkzbmc) {
        this.nkzbmc = nkzbmc;
    }

    public String getNkfxdj() {
        return nkfxdj;
    }

    public void setNkfxdj(String nkfxdj) {
        this.nkfxdj = nkfxdj;
    }

    public String getNkywly() {
        return nkywly;
    }

    public void setNkywly(String nkywly) {
        this.nkywly = nkywly;
    }

    public String getNkywms() {
        return nkywms;
    }

    public void setNkywms(String nkywms) {
        this.nkywms = nkywms;
    }

    public String getNksjly() {
        return nksjly;
    }

    public void setNksjly(String nksjly) {
        this.nksjly = nksjly;
    }

    public String getNkkjms() {
        return nkkjms;
    }

    public void setNkkjms(String nkkjms) {
        this.nkkjms = nkkjms;
    }

    public String getSqtxlx() {
        return sqtxlx;
    }

    public void setSqtxlx(String sqtxlx) {
        this.sqtxlx = sqtxlx;
    }

    public String getSzyjlx() {
        return szyjlx;
    }

    public void setSzyjlx(String szyjlx) {
        this.szyjlx = szyjlx;
    }

    public String getShjdlx() {
        return shjdlx;
    }

    public void setShjdlx(String shjdlx) {
        this.shjdlx = shjdlx;
    }

    public BigDecimal getKstxgzr() {
        return kstxgzr;
    }

    public void setKstxgzr(BigDecimal kstxgzr) {
        this.kstxgzr = kstxgzr;
    }

    public BigDecimal getKsjdgzr() {
        return ksjdgzr;
    }

    public void setKsjdgzr(BigDecimal ksjdgzr) {
        this.ksjdgzr = ksjdgzr;
    }
}
