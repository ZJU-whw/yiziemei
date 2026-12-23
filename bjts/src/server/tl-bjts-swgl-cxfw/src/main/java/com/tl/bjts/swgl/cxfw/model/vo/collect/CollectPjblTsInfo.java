package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/6/6 17:19
 * @description： (一、二类)平均办理天数
 */
public class CollectPjblTsInfo {

    /**
     * 平均办理天数
     */
    @ExcelSetting(colTitleName = "平均办理天数",isFirst = true)
    private BigDecimal allDay;

    /**
     * 一、二类平均办理天数
     */
    @ExcelSetting(colTitleName = "一、二类平均办理天数",isFirst = true)
    private BigDecimal abDay;


    private BigDecimal xblDay;

    public BigDecimal getXblDay() {
        return this.xblDay;

    }

    public void setXblDay(BigDecimal xblDay) {
        this.xblDay = xblDay;
    }

    public BigDecimal getAllDay() {
        return allDay;
    }

    public void setAllDay(BigDecimal allDay) {
        this.allDay = allDay;
    }

    public BigDecimal getAbDay() {
        return abDay;
    }

    public void setAbDay(BigDecimal abDay) {
        this.abDay = abDay;
    }
}
