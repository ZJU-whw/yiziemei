package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

import com.tl.bjts.swgl.cxfw.model.vo.collect.CollectChABlqkSwInfo;

import java.util.List;

/**
 * @Author whg
 * @create 2023/6/8 11:44
 * @description：
 */
public class TsgzSecondAVo {

    /**
     * 近三年地区出口退（免）税办理趋势
     */
    private List<TsgzSecAArea> areaList;

    /**
     * 生产企业排名
     */
    private List<TsgzSecAQy> scQyList;

    /**
     * 外贸企业排名
     */
    private List<TsgzSecAQy> wmQyList;

    /**
     * 分地区出口情况
     */
    private List<TsgzSecADq> dqList;

    /**
     * 分大类商品出口情况
     */
    private List<TsgzSecADl> dlList;

    /**
     * 分国别商品出口情况
     */
    private List<TsgzSecAJj> jjList;

    /**
     * 分口岸出口情况
     */
    private List<TsgzSecAKa> kaList;

    /**
     * 分监管出口情况
     */
    private List<TsgzSecAJg> jgList;

    /**
     * 2026年以来企业出口及申报排名
     */
    private List<TsgzSecAQyckSbVO> qyckSbList;

    /**
     * 退税办理情况
     */
    private List<CollectChABlqkSwInfo> swjBlqkList;

    public List<TsgzSecAQyckSbVO> getQyckSbList() {
        return this.qyckSbList;

    }

    public void setQyckSbList(List<TsgzSecAQyckSbVO> qyckSbList) {
        this.qyckSbList = qyckSbList;
    }

    public List<CollectChABlqkSwInfo> getSwjBlqkList() {
        return this.swjBlqkList;

    }

    public void setSwjBlqkList(List<CollectChABlqkSwInfo> swjBlqkList) {
        this.swjBlqkList = swjBlqkList;
    }

    public List<TsgzSecAArea> getAreaList() {
        return areaList;
    }

    public void setAreaList(List<TsgzSecAArea> areaList) {
        this.areaList = areaList;
    }

    public List<TsgzSecAQy> getScQyList() {
        return scQyList;
    }

    public void setScQyList(List<TsgzSecAQy> scQyList) {
        this.scQyList = scQyList;
    }

    public List<TsgzSecAQy> getWmQyList() {
        return wmQyList;
    }

    public void setWmQyList(List<TsgzSecAQy> wmQyList) {
        this.wmQyList = wmQyList;
    }

    public List<TsgzSecADq> getDqList() {
        return dqList;
    }

    public void setDqList(List<TsgzSecADq> dqList) {
        this.dqList = dqList;
    }

    public List<TsgzSecADl> getDlList() {
        return dlList;
    }

    public void setDlList(List<TsgzSecADl> dlList) {
        this.dlList = dlList;
    }

    public List<TsgzSecAJj> getJjList() {
        return jjList;
    }

    public void setJjList(List<TsgzSecAJj> jjList) {
        this.jjList = jjList;
    }

    public List<TsgzSecAKa> getKaList() {
        return kaList;
    }

    public void setKaList(List<TsgzSecAKa> kaList) {
        this.kaList = kaList;
    }

    public List<TsgzSecAJg> getJgList() {
        return jgList;
    }

    public void setJgList(List<TsgzSecAJg> jgList) {
        this.jgList = jgList;
    }
}
