package com.tl.bjts.swgl.cxfw.model.vo.collect;

/**
 * @Author whg
 * @create 2023/6/7 16:01
 * @description：
 */
public class CollectChEZbInfo {

    /**
     * 总数量
     */
    private Integer totalNum;

    /**
     * 无问题已完成数量
     */
    private Integer wcNum;

    /**
     * 有问题已整改数量
     */
    private Integer zgNum;

    /**
     * 未完成数量
     */
    private Integer wwcNum;

    public Integer getTotalNum() {
        return totalNum;
    }

    public void setTotalNum(Integer totalNum) {
        this.totalNum = totalNum;
    }

    public Integer getWcNum() {
        return wcNum;
    }

    public void setWcNum(Integer wcNum) {
        this.wcNum = wcNum;
    }

    public Integer getZgNum() {
        return zgNum;
    }

    public void setZgNum(Integer zgNum) {
        this.zgNum = zgNum;
    }

    public Integer getWwcNum() {
        return wwcNum;
    }

    public void setWwcNum(Integer wwcNum) {
        this.wwcNum = wwcNum;
    }
}
