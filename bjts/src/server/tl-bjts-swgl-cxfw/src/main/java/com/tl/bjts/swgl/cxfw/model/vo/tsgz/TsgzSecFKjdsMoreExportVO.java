package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @description 跨境电商9810态势感知数据统计视图详细信息导出模板
 * @author: Mamf
 * @date: 2025/7/15 14:40
 */
public class TsgzSecFKjdsMoreExportVO {



    @ExcelSetting(colTitleName = "单位名称",isFirst = true)
    private String swjgmc;

    @ExcelSetting(colTitleName = "企业社会信用代码",isFirst = true)
    private String swjgdm;

    // 从 CK 子查询获取的字段
    @ExcelSetting(colTitleName = "户数（出口情况）")
    private Integer ckHs;             // 出口户数
    @ExcelSetting(colTitleName = "美元离岸价（出口情况）")
    private BigDecimal ckMylaj;       // 出口美元累计
    @ExcelSetting(colTitleName = "人民币离岸价（出口情况）")
    private BigDecimal ckRmblaj;      // 出口人民币累计

    // 合并 SB_SC 和 SB_WM 的总申报字段（非预退）
    @ExcelSetting(colTitleName = "户数（申报情况总数）")
    private Integer zsbhs;             // 总申报户数（SB_SC.sbHs + SB_WM.sbHs）
    @ExcelSetting(colTitleName = "美元销售额（申报情况总数）")
    private BigDecimal sbMyxse;       // 总申报美元销售额（SB_SC.sbMyxse + SB_WM.sbMyxse）
    @ExcelSetting(colTitleName = "计税金额（申报情况总数）")
    private BigDecimal sbJsje;        // 总申报计税金额（SB_SC.sbJsje + SB_WM.sbJsje）
    @ExcelSetting(colTitleName = "退（免）税额（申报情况总数）")
    private BigDecimal sbTmse;        // 总申报退免税额（SB_SC.sbTmse + SB_WM.sbTmse）

    // 合并 SB_SC 和 SB_WM 的预退申报字段（CKTMSYWLXDMJH 以 'HWC-YT' 开头）
    @ExcelSetting(colTitleName = "户数（申报情况预退税）")
    private Integer sbHsYt;           // 预退申报户数
    @ExcelSetting(colTitleName = "美元销售额（申报情况预退税）")
    private BigDecimal sbMyxseYt;     // 预退申报美元销售额
    @ExcelSetting(colTitleName = "计税金额（申报情况预退税）")
    private BigDecimal sbJsjeYt;      // 预退申报计税金额
    @ExcelSetting(colTitleName = "退（免）税额（申报情况预退税）")
    private BigDecimal sbTmseYt;      // 预退申报退免税额

    // 合并 BL_SC 和 BL_WM 的总办理字段（非预退）
    @ExcelSetting(colTitleName = "户数(办理情况总数)")
    private Integer blHs;             // 总办理户数（BL_SC.blHs + BL_WM.blHs）
    @ExcelSetting(colTitleName = "美元销售额(办理情况总数)")
    private BigDecimal blMyxse;       // 总办理美元销售额
    @ExcelSetting(colTitleName = "计税金额(办理情况总数)")
    private BigDecimal blJsje;        // 总办理计税金额
    @ExcelSetting(colTitleName = "退（免）税额(办理情况总数)")
    private BigDecimal blTmse;        // 总办理退免税额

    // 合并 BL_SC 和 BL_WM 的预退办理字段（CKTMSYWLXDMJH 以 'HWC-YT' 开头）
    @ExcelSetting(colTitleName = "户数（办理情况预退税）")
    private Integer blHsYt;           // 预退办理户数
    @ExcelSetting(colTitleName = "美元销售额（办理情况预退税）")
    private BigDecimal blMyxseYt;     // 预退办理美元销售额
    @ExcelSetting(colTitleName = "计税金额（办理情况预退税）")
    private BigDecimal blJsjeYt;      // 预退办理计税金额
    @ExcelSetting(colTitleName = "退（免）税额（办理情况预退税）")
    private BigDecimal blTmseYt;      // 预退办理退免税额

    @ExcelSetting(colTitleName = "已核销户数")
    private Integer hxHs;
    @ExcelSetting(colTitleName = "已核销退（免）税额")
    private BigDecimal hxTmse;

    public Integer getHxHs() {
        return this.hxHs;

    }

    public void setHxHs(Integer hxHs) {
        this.hxHs = hxHs;
    }

    public BigDecimal getHxTmse() {
        return this.hxTmse;

    }

    public void setHxTmse(BigDecimal hxTmse) {
        this.hxTmse = hxTmse;
    }

    public String getSwjgdm() {
        return this.swjgdm;

    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getSwjgmc() {
        return this.swjgmc;

    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public Integer getCkHs() {
        return this.ckHs;

    }

    public void setCkHs(Integer ckHs) {
        this.ckHs = ckHs;
    }

    public BigDecimal getCkMylaj() {
        return this.ckMylaj;

    }

    public void setCkMylaj(BigDecimal ckMylaj) {
        this.ckMylaj = ckMylaj;
    }

    public BigDecimal getCkRmblaj() {
        return this.ckRmblaj;

    }

    public void setCkRmblaj(BigDecimal ckRmblaj) {
        this.ckRmblaj = ckRmblaj;
    }

    public Integer getZsbhs() {
        return this.zsbhs;

    }

    public void setZsbhs(Integer zsbhs) {
        this.zsbhs = zsbhs;
    }

    public BigDecimal getSbMyxse() {
        return this.sbMyxse;

    }

    public void setSbMyxse(BigDecimal sbMyxse) {
        this.sbMyxse = sbMyxse;
    }

    public BigDecimal getSbJsje() {
        return this.sbJsje;

    }

    public void setSbJsje(BigDecimal sbJsje) {
        this.sbJsje = sbJsje;
    }

    public BigDecimal getSbTmse() {
        return this.sbTmse;

    }

    public void setSbTmse(BigDecimal sbTmse) {
        this.sbTmse = sbTmse;
    }

    public Integer getSbHsYt() {
        return this.sbHsYt;

    }

    public void setSbHsYt(Integer sbHsYt) {
        this.sbHsYt = sbHsYt;
    }

    public BigDecimal getSbMyxseYt() {
        return this.sbMyxseYt;

    }

    public void setSbMyxseYt(BigDecimal sbMyxseYt) {
        this.sbMyxseYt = sbMyxseYt;
    }

    public BigDecimal getSbJsjeYt() {
        return this.sbJsjeYt;

    }

    public void setSbJsjeYt(BigDecimal sbJsjeYt) {
        this.sbJsjeYt = sbJsjeYt;
    }

    public BigDecimal getSbTmseYt() {
        return this.sbTmseYt;

    }

    public void setSbTmseYt(BigDecimal sbTmseYt) {
        this.sbTmseYt = sbTmseYt;
    }

    public Integer getBlHs() {
        return this.blHs;

    }

    public void setBlHs(Integer blHs) {
        this.blHs = blHs;
    }

    public BigDecimal getBlMyxse() {
        return this.blMyxse;

    }

    public void setBlMyxse(BigDecimal blMyxse) {
        this.blMyxse = blMyxse;
    }

    public BigDecimal getBlJsje() {
        return this.blJsje;

    }

    public void setBlJsje(BigDecimal blJsje) {
        this.blJsje = blJsje;
    }

    public BigDecimal getBlTmse() {
        return this.blTmse;

    }

    public void setBlTmse(BigDecimal blTmse) {
        this.blTmse = blTmse;
    }

    public Integer getBlHsYt() {
        return this.blHsYt;

    }

    public void setBlHsYt(Integer blHsYt) {
        this.blHsYt = blHsYt;
    }

    public BigDecimal getBlMyxseYt() {
        return this.blMyxseYt;

    }

    public void setBlMyxseYt(BigDecimal blMyxseYt) {
        this.blMyxseYt = blMyxseYt;
    }

    public BigDecimal getBlJsjeYt() {
        return this.blJsjeYt;

    }

    public void setBlJsjeYt(BigDecimal blJsjeYt) {
        this.blJsjeYt = blJsjeYt;
    }

    public BigDecimal getBlTmseYt() {
        return this.blTmseYt;

    }

    public void setBlTmseYt(BigDecimal blTmseYt) {
        this.blTmseYt = blTmseYt;
    }
}
