package com.tl.bjts.swgl.glfw.model.vo.extra;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.tl.common.ext.annotation.BigDecimalFormat;
import com.tl.common.ext.annotation.ExcelSetting;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;

import java.math.BigDecimal;

/**
 * 描述:退税指标测算-统计-订单变动情况
 * BigDecimal保留两位小数，采用注解BigDecimalFormat的方式，在返回前端的时候一定要用@JsonSerialize(using=ToStringSerializer.class) 转换为String，否则页面显示的还是没有格式化
 * 作者 likun
 * 时间 2020-06-04 15:53
 */
public class TszbcsTjDdbdVO {
    @ExcelSetting(colTitleName = "月份",isFirst=true)
    private String tjyf;

    @ExcelSetting(colTitleName = "流失订单")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal lsdd;

    @ExcelSetting(colTitleName = "新接订单")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal xjdd;

    @ExcelSetting(colTitleName = "暂缓发货订单")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal zhfhdd;

    @ExcelSetting(colTitleName = "恢复发货订单")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal hhfhdd;

    @ExcelSetting(colTitleName = "订单总额")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal ddze;

    @ExcelSetting(colTitleName = "订单总额(去年同期)")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal sndtqdd;

    @ExcelSetting(colTitleName = "已出口订单")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal yckdd;

    @ExcelSetting(colTitleName = "实际暂缓发货订单")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal sjzhfhdd;

    @ExcelSetting(colTitleName = "预计全年增/降幅(%)",isLast = true)
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal yjqnzjf;

    public String getTjyf() {
        return tjyf;
    }

    public void setTjyf(String tjyf) {
        this.tjyf = tjyf;
    }

    public BigDecimal getLsdd() {
        return lsdd;
    }

    public void setLsdd(BigDecimal lsdd) {
        this.lsdd = lsdd;
    }

    public BigDecimal getXjdd() {
        return xjdd;
    }

    public void setXjdd(BigDecimal xjdd) {
        this.xjdd = xjdd;
    }

    public BigDecimal getZhfhdd() {
        return zhfhdd;
    }

    public void setZhfhdd(BigDecimal zhfhdd) {
        this.zhfhdd = zhfhdd;
    }

    public BigDecimal getHhfhdd() {
        return hhfhdd;
    }

    public void setHhfhdd(BigDecimal hhfhdd) {
        this.hhfhdd = hhfhdd;
    }

    public BigDecimal getDdze() {
        return ddze;
    }

    public void setDdze(BigDecimal ddze) {
        this.ddze = ddze;
    }

    public BigDecimal getSndtqdd() {
        return sndtqdd;
    }

    public void setSndtqdd(BigDecimal sndtqdd) {
        this.sndtqdd = sndtqdd;
    }

    public BigDecimal getYckdd() {
        return yckdd;
    }

    public void setYckdd(BigDecimal yckdd) {
        this.yckdd = yckdd;
    }

    public BigDecimal getSjzhfhdd() {
        return sjzhfhdd;
    }

    public void setSjzhfhdd(BigDecimal sjzhfhdd) {
        this.sjzhfhdd = sjzhfhdd;
    }

    public BigDecimal getYjqnzjf() {
        return yjqnzjf;
    }

    public void setYjqnzjf(BigDecimal yjqnzjf) {
        this.yjqnzjf = yjqnzjf;
    }
}
