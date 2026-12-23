package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @description 投入产出情况-内销/投入-商品明细分析VO
 * @author: mamf
 * @date: 2026/10/19
 */
public class AtfxTrczNxDetailVO {

    @ExcelSetting(colTitleName = "税收分类简称")
    private String ssfljj;

    @ExcelSetting(colTitleName = "货物名称")
    private String hwmc;

    @ExcelSetting(colTitleName = "不含税金额")
    private BigDecimal bhshje;

    @ExcelSetting(colTitleName = "税额")
    private BigDecimal se;

    @ExcelSetting(colTitleName = "以重量计千克数")
    private BigDecimal zlKgsh;

    @ExcelSetting(colTitleName = "以重量计不含税金额")
    private BigDecimal zlBhshje;

    @ExcelSetting(colTitleName = "重量单价")
    private BigDecimal zlDj;

    public String getSsfljj() {
        return ssfljj;
    }

    public void setSsfljj(String ssfljj) {
        this.ssfljj = ssfljj;
    }

    public String getHwmc() {
        return hwmc;
    }

    public void setHwmc(String hwmc) {
        this.hwmc = hwmc;
    }

    public BigDecimal getBhshje() {
        return bhshje;
    }

    public void setBhshje(BigDecimal bhshje) {
        this.bhshje = bhshje;
    }

    public BigDecimal getSe() {
        return se;
    }

    public void setSe(BigDecimal se) {
        this.se = se;
    }

    public BigDecimal getZlKgsh() {
        return zlKgsh;
    }

    public void setZlKgsh(BigDecimal zlKgsh) {
        this.zlKgsh = zlKgsh;
    }

    public BigDecimal getZlBhshje() {
        return zlBhshje;
    }

    public void setZlBhshje(BigDecimal zlBhshje) {
        this.zlBhshje = zlBhshje;
    }

    public BigDecimal getZlDj() {
        return zlDj;
    }

    public void setZlDj(BigDecimal zlDj) {
        this.zlDj = zlDj;
    }
}
