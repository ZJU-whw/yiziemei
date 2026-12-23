package com.tl.bjts.swgl.cxfw.model.dto.nkgl;

import com.tl.common.ext.annotation.NotEmpty;

import java.util.List;

/**
 * @Author whg
 * @create 2024/4/2 9:24
 * @description：
 */
public class NkglStatisticDTO {

    /**
     * 税务机关代码
     */
    @NotEmpty(msg = "税务机关范围不能为空")
    private List<String> swjgDm;

    /**
     * 开始时间
     */
    @NotEmpty(msg = "统计起始时间不能为空")
    private String startDate;

    /**
     * 结束时间
     */
    @NotEmpty(msg = "统计终止时间不能为空")
    private String endDate;

    /**
     * 指标编号
     */
    @NotEmpty(msg = "指标范围不能为空")
    private List<String> zbbh;

    /**
     * 内控指标类别
     */
    private List<String> nkzblb;

    /**
     * 内控指标编号
     */
    private List<String> nkzbbh;

    /**
     * 税务机关代码前缀
     */
    private List<String> swjgDmPre;

    public List<String> getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(List<String> swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public List<String> getZbbh() {
        return zbbh;
    }

    public void setZbbh(List<String> zbbh) {
        this.zbbh = zbbh;
    }

    public List<String> getNkzblb() {
        return nkzblb;
    }

    public void setNkzblb(List<String> nkzblb) {
        this.nkzblb = nkzblb;
    }

    public List<String> getNkzbbh() {
        return nkzbbh;
    }

    public void setNkzbbh(List<String> nkzbbh) {
        this.nkzbbh = nkzbbh;
    }

    public List<String> getSwjgDmPre() {
        return swjgDmPre;
    }

    public void setSwjgDmPre(List<String> swjgDmPre) {
        this.swjgDmPre = swjgDmPre;
    }
}
