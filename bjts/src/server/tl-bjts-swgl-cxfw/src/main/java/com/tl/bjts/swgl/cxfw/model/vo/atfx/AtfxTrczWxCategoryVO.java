package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @description 投入产出情况-外销-商品类别分析VO
 * @author: mamf
 * @date: 2026/10/19
 */
public class AtfxTrczWxCategoryVO {

    @ExcelSetting(colTitleName = "商品编码前4位")
    private String spdm4;

    @ExcelSetting(colTitleName = "总出口美元")
    private BigDecimal mylaj;

    @ExcelSetting(colTitleName = "总出口人民币")
    private BigDecimal rmbLaj;

    public String getSpdm4() {
        return spdm4;
    }

    public void setSpdm4(String spdm4) {
        this.spdm4 = spdm4;
    }

    public BigDecimal getMylaj() {
        return mylaj;
    }

    public void setMylaj(BigDecimal mylaj) {
        this.mylaj = mylaj;
    }

    public BigDecimal getRmbLaj() {
        return rmbLaj;
    }

    public void setRmbLaj(BigDecimal rmbLaj) {
        this.rmbLaj = rmbLaj;
    }
}
