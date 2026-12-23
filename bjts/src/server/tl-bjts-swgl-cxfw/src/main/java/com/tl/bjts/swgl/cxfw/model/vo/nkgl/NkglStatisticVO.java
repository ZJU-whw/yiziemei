package com.tl.bjts.swgl.cxfw.model.vo.nkgl;

import java.util.List;
import java.util.Map;

/**
 * @Author whg
 * @create 2024/4/2 9:35
 * @description：
 */
public class NkglStatisticVO {

    /**
     * 事前明细统计结果
     */
    private List<List<NkglTimeRange>> sqList;

    /**
     * 事中明细统计结果
     */
    private List<List<NkglTimeRange>> szList;

    /**
     * 事后明细统计结果
     */
    private List<List<NkglTimeRange>> shList;

    /**
     * 按环节统计的占比信息
     */
    private Map<String,Integer> hjMap;

    /**
     * 按税务机关统计的占比信息
     */
    private Map<String,Integer> swjgMap;

    /**
     * 按指标统计的占比信息
     */
    private List<NkglZbZbInfo> zbList;

    public List<List<NkglTimeRange>> getSqList() {
        return sqList;
    }

    public void setSqList(List<List<NkglTimeRange>> sqList) {
        this.sqList = sqList;
    }

    public List<List<NkglTimeRange>> getSzList() {
        return szList;
    }

    public void setSzList(List<List<NkglTimeRange>> szList) {
        this.szList = szList;
    }

    public List<List<NkglTimeRange>> getShList() {
        return shList;
    }

    public void setShList(List<List<NkglTimeRange>> shList) {
        this.shList = shList;
    }

    public Map<String, Integer> getHjMap() {
        return hjMap;
    }

    public void setHjMap(Map<String, Integer> hjMap) {
        this.hjMap = hjMap;
    }

    public Map<String, Integer> getSwjgMap() {
        return swjgMap;
    }

    public void setSwjgMap(Map<String, Integer> swjgMap) {
        this.swjgMap = swjgMap;
    }

    public List<NkglZbZbInfo> getZbList() {
        return zbList;
    }

    public void setZbList(List<NkglZbZbInfo> zbList) {
        this.zbList = zbList;
    }
}
