package com.tl.bjts.swgl.cxfw.model.vo.nkgl;

import java.util.Date;

/**
 * @Author whg
 * @create 2024/4/2 14:05
 * @description：
 */
public class NkglTimeRange {

    /**
     * 区间名称
     */
    private String rangeName;

    /**
     * 区间起始时间
     */
    private Date rangeStart;

    /**
     * 区间结束时间
     */
    private Date rangeEnd;

    /**
     * 数量
     */
    private Integer number = 0;

    public String getRangeName() {
        return rangeName;
    }

    public void setRangeName(String rangeName) {
        this.rangeName = rangeName;
    }

    public Date getRangeStart() {
        return rangeStart;
    }

    public void setRangeStart(Date rangeStart) {
        this.rangeStart = rangeStart;
    }

    public Date getRangeEnd() {
        return rangeEnd;
    }

    public void setRangeEnd(Date rangeEnd) {
        this.rangeEnd = rangeEnd;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }
}
