package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

/**
 * @Author whg
 * @create 2023/6/9 10:34
 * @description：
 */
public class TsgzFirstEVO {

    /**
     * 指标类别：1-综合管理类，2-申报管理类，3-函调管理类，4-风险管理类
     */
    private String nkzblb;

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

    /**
     * 事后数量
     */
    private Integer shNum;

    /**
     * 事前数量
     */
    private Integer sqNum;

    /**
     * 事中数量
     */
    private Integer szNum;

    public String getNkzblb() {
        return nkzblb;
    }

    public void setNkzblb(String nkzblb) {
        this.nkzblb = nkzblb;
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

    public Integer getShNum() {
        return shNum;
    }

    public void setShNum(Integer shNum) {
        this.shNum = shNum;
    }

    public Integer getSqNum() {
        return sqNum;
    }

    public void setSqNum(Integer sqNum) {
        this.sqNum = sqNum;
    }

    public Integer getSzNum() {
        return szNum;
    }

    public void setSzNum(Integer szNum) {
        this.szNum = szNum;
    }
}
