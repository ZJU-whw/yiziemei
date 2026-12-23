package com.tl.bjts.swgl.cxfw.model.vo.collect;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * @Author whg
 * @create 2023/6/7 11:21
 * @description：
 */
public class CollectChAInfo {

    /**
     * 近三年地区出口退（免）税办理趋势
     */
    private List<CollectAreaCktmsInfo> areaList;

    /**
     * 生产企业排名
     */
    private List<CollectQyPmInfo> scQyList;

    /**
     * 外贸企业排名
     */
    private List<CollectQyPmInfo> wmQyList;

    /**
     * 分地区出口情况
     */
    private List<CollectADqCkqkInfo> dqList;

    /**
     * 分大类商品出口情况
     */
    private List<CollectADlCkqkInfo> dlList;

    /**
     * 分口岸出口情况
     */
    private List<CollectAKaCkqkInfo> kaList;

    /**
     * 分监管出口情况
     */
    private List<CollectAJgCkqkInfo> jgList;

    /**
     * 分经济体出口情况
     */
    private List<CollectAJjCkqkInfo> jjList;

    /**
     * 出口退（免）税办理情况
     */
    private List<CollectASwInfo> swblqkList;

    /**
     * 经济体下钻分国别出口情况
     */
    private Map<String,List<CollectAGbCkqkInfo>> gbMap;

    /**
     * 所有国家出口总额
     */
    private BigDecimal ckeTotal;

    public BigDecimal getCkeTotal() {
        return this.ckeTotal;

    }

    public void setCkeTotal(BigDecimal ckeTotal) {
        this.ckeTotal = ckeTotal;
    }

    public List<CollectASwInfo> getSwblqkList() {
        return this.swblqkList;

    }

    public void setSwblqkList(List<CollectASwInfo> swblqkList) {
        this.swblqkList = swblqkList;
    }

    public List<CollectAreaCktmsInfo> getAreaList() {
        return areaList;
    }

    public void setAreaList(List<CollectAreaCktmsInfo> areaList) {
        this.areaList = areaList;
    }

    public List<CollectQyPmInfo> getScQyList() {
        return scQyList;
    }

    public void setScQyList(List<CollectQyPmInfo> scQyList) {
        this.scQyList = scQyList;
    }

    public List<CollectQyPmInfo> getWmQyList() {
        return wmQyList;
    }

    public void setWmQyList(List<CollectQyPmInfo> wmQyList) {
        this.wmQyList = wmQyList;
    }

    public List<CollectADqCkqkInfo> getDqList() {
        return dqList;
    }

    public void setDqList(List<CollectADqCkqkInfo> dqList) {
        this.dqList = dqList;
    }

    public List<CollectADlCkqkInfo> getDlList() {
        return dlList;
    }

    public void setDlList(List<CollectADlCkqkInfo> dlList) {
        this.dlList = dlList;
    }

    public List<CollectAKaCkqkInfo> getKaList() {
        return kaList;
    }

    public void setKaList(List<CollectAKaCkqkInfo> kaList) {
        this.kaList = kaList;
    }

    public List<CollectAJgCkqkInfo> getJgList() {
        return jgList;
    }

    public void setJgList(List<CollectAJgCkqkInfo> jgList) {
        this.jgList = jgList;
    }

    public List<CollectAJjCkqkInfo> getJjList() {
        return jjList;
    }

    public void setJjList(List<CollectAJjCkqkInfo> jjList) {
        this.jjList = jjList;
    }

    public Map<String, List<CollectAGbCkqkInfo>> getGbMap() {
        return gbMap;
    }

    public void setGbMap(Map<String, List<CollectAGbCkqkInfo>> gbMap) {
        this.gbMap = gbMap;
    }
}
