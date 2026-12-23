package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/6/7 10:47
 * @description：近三年地区出口退（免）税办理趋势
 */
public class CollectAreaCktmsInfo {

    /**
     * 统计年月
     */
    @ExcelSetting(colTitleName = "统计年月",isFirst = true)
    private String tjny;

    /**
     * 退免税额
     */
    @ExcelSetting(colTitleName = "退免税额")
    private BigDecimal tmse;

    public String getTjny() {
        return tjny;
    }

    public void setTjny(String tjny) {
        this.tjny = tjny;
    }

    public BigDecimal getTmse() {
        return tmse;
    }

    public void setTmse(BigDecimal tmse) {
        this.tmse = tmse;
    }
}
