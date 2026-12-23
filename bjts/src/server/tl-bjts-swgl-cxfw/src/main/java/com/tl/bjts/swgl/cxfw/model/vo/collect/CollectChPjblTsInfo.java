package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2023/6/6 17:19
 * @description： (一 、 二类)平均办理天数
 */
public class CollectChPjblTsInfo {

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
     * 地区
     */
    @ExcelSetting(colTitleName = "地区")
    private String area;
    /**
     * 申报户数
     */
    @ExcelSetting(colTitleName = "申报户数")
    private Integer sbhs;
    /**
     * 申报批次数
     */
    @ExcelSetting(colTitleName = "申报批次数")
    private Integer sbpcs;
    /**
     * 平均办理天数
     */
    @ExcelSetting(colTitleName = "平均办理天数")
    private BigDecimal allDay;
    /**
     * 一、二类平均办理天数
     */
    @ExcelSetting(colTitleName = "一、二类平均办理天数")
    private BigDecimal abDay;

    @ExcelSetting(colTitleName = "新办类平均办理天数")
    private BigDecimal xblDay;

    public BigDecimal getXblDay() {
        return this.xblDay;

    }

    public void setXblDay(BigDecimal xblDay) {
        this.xblDay = xblDay;
    }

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

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public Integer getSbhs() {
        return sbhs;
    }

    public void setSbhs(Integer sbhs) {
        this.sbhs = sbhs;
    }

    public Integer getSbpcs() {
        return sbpcs;
    }

    public void setSbpcs(Integer sbpcs) {
        this.sbpcs = sbpcs;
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
