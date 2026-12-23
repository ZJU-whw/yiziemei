package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

/**
 * @Author whg
 * @create 2023/6/9 10:34
 * @description：
 */
public class TsgzSecEVO {

    /**
     * 内控指标名称
     */
    private String nkzbmc;

    /**
     * 内控指标类别
     */
    private String nkzblb;

    /**
     * 内控指标序号
     */
    private String nkzbbh;

    /**
     * 事前数量
     */
    private Integer sqNum = 0;

    /**
     * 事中数量
     */
    private Integer szNum = 0;

    /**
     * 事后数量
     */
    private Integer shNum = 0;

    /**
     * 未核实数量
     */
    private Integer whsNum = 0;

    /**
     * 已核实数量
     */
    private Integer yhsNum = 0;

    public String getNkzbmc() {
        return nkzbmc;
    }

    public void setNkzbmc(String nkzbmc) {
        this.nkzbmc = nkzbmc;
    }

    public String getNkzblb() {
        return nkzblb;
    }

    public void setNkzblb(String nkzblb) {
        this.nkzblb = nkzblb;
    }

    public String getNkzbbh() {
        return nkzbbh;
    }

    public void setNkzbbh(String nkzbbh) {
        this.nkzbbh = nkzbbh;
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

    public Integer getShNum() {
        return shNum;
    }

    public void setShNum(Integer shNum) {
        this.shNum = shNum;
    }

    public Integer getWhsNum() {
        return whsNum;
    }

    public void setWhsNum(Integer whsNum) {
        this.whsNum = whsNum;
    }

    public Integer getYhsNum() {
        return yhsNum;
    }

    public void setYhsNum(Integer yhsNum) {
        this.yhsNum = yhsNum;
    }
}
