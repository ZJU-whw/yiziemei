package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

/**
 * @Author whg
 * @create 2023/10/18 18:40
 * @description：
 */
public class TsgzSecETreeInfo {

    /**
     * 指标名称
     */
    private String nkzblb;

    /**
     * 指标编号
     */
    private String zbbh;

    /**
     * 内控指标序号
     */
    private Integer nkzbxh;

    /**
     * 内控指标名称
     */
    private String nkzbmc;

    /**
     * 未完成
     */
    private Integer wwcNum = 0;

    /**
     * 已完成
     */
    private Integer ywcNum = 0;

    /**
     * 总数
     */
    private Integer totalNum = 0;

    public String getNkzblb() {
        return nkzblb;
    }

    public void setNkzblb(String nkzblb) {
        this.nkzblb = nkzblb;
    }

    public String getZbbh() {
        return zbbh;
    }

    public void setZbbh(String zbbh) {
        this.zbbh = zbbh;
    }

    public Integer getNkzbxh() {
        return nkzbxh;
    }

    public void setNkzbxh(Integer nkzbxh) {
        this.nkzbxh = nkzbxh;
    }

    public String getNkzbmc() {
        return nkzbmc;
    }

    public void setNkzbmc(String nkzbmc) {
        this.nkzbmc = nkzbmc;
    }

    public Integer getWwcNum() {
        return wwcNum;
    }

    public void setWwcNum(Integer wwcNum) {
        this.wwcNum = wwcNum;
    }

    public Integer getYwcNum() {
        return ywcNum;
    }

    public void setYwcNum(Integer ywcNum) {
        this.ywcNum = ywcNum;
    }

    public Integer getTotalNum() {
        return totalNum;
    }

    public void setTotalNum(Integer totalNum) {
        this.totalNum = totalNum;
    }
}
