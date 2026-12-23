package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

import java.util.List;

/**
 * @Author whg
 * @create 2023/10/18 18:40
 * @description：
 */
public class TsgzSecETreeVO {

    /**
     * 指标名称
     */
    private String zbmc;

    /**
     * 指标编号
     */
    private String zbbh;

    /**
     * 未完成数量
     */
    private Integer ywcNum = 0;

    /**
     * 已完成数量
     */
    private Integer wwcNum = 0;

    /**
     * 总数量
     */
    private Integer totalNum = 0;

    /**
     * 子业务类型信息
     */
    private List<TsgzSecETreeVO> items;

    public String getZbmc() {
        return zbmc;
    }

    public void setZbmc(String zbmc) {
        this.zbmc = zbmc;
    }

    public String getZbbh() {
        return zbbh;
    }

    public void setZbbh(String zbbh) {
        this.zbbh = zbbh;
    }

    public Integer getYwcNum() {
        return ywcNum;
    }

    public void setYwcNum(Integer ywcNum) {
        this.ywcNum = ywcNum;
    }

    public Integer getWwcNum() {
        return wwcNum;
    }

    public void setWwcNum(Integer wwcNum) {
        this.wwcNum = wwcNum;
    }

    public Integer getTotalNum() {
        return totalNum;
    }

    public void setTotalNum(Integer totalNum) {
        this.totalNum = totalNum;
    }

    public List<TsgzSecETreeVO> getItems() {
        return items;
    }

    public void setItems(List<TsgzSecETreeVO> items) {
        this.items = items;
    }
}
