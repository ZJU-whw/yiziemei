package com.tl.bjts.swgl.cxfw.model.vo.collect;

import java.util.List;

/**
 * @Author whg
 * @create 2023/6/7 17:42
 * @description：
 */
public class CollectChEInfo {

    /**
     * 综合管理类
     */
    private List<CollectChEZbInfo> zhList;

    /**
     * 申报管理类
     */
    private List<CollectChEZbInfo> sbList;

    /**
     * 函调管理类
     */
    private List<CollectChEZbInfo> hdList;

    /**
     * 风险管理类
     */
    private List<CollectChEZbInfo> fxList;

    public List<CollectChEZbInfo> getZhList() {
        return zhList;
    }

    public void setZhList(List<CollectChEZbInfo> zhList) {
        this.zhList = zhList;
    }

    public List<CollectChEZbInfo> getSbList() {
        return sbList;
    }

    public void setSbList(List<CollectChEZbInfo> sbList) {
        this.sbList = sbList;
    }

    public List<CollectChEZbInfo> getHdList() {
        return hdList;
    }

    public void setHdList(List<CollectChEZbInfo> hdList) {
        this.hdList = hdList;
    }

    public List<CollectChEZbInfo> getFxList() {
        return fxList;
    }

    public void setFxList(List<CollectChEZbInfo> fxList) {
        this.fxList = fxList;
    }
}
