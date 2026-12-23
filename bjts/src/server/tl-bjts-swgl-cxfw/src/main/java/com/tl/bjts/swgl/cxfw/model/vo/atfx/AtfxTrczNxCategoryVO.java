package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @description 投入产出情况-内销/投入-商品类别分析VO
 * @author: mamf
 * @date: 2026/10/19
 */
public class AtfxTrczNxCategoryVO {

    @ExcelSetting(colTitleName = "税收分类简称")
    private String ssfljj;

    @ExcelSetting(colTitleName = "不含税金额")
    private BigDecimal bhshje;

    @ExcelSetting(colTitleName = "税额")
    private BigDecimal se;

    public String getSsfljj() {
        return ssfljj;
    }

    public void setSsfljj(String ssfljj) {
        this.ssfljj = ssfljj;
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
}
