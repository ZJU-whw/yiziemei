package com.tl.bjts.swgl.cxfw.model.vo.collect;

import java.util.List;

/**
 * @Author whg
 * @create 2023/6/6 17:48
 * @description：绩效管理
 */
public class CollectBInfo {

    /**
     * 即将逾期业务(税局)
     */
    private List<CollectSwJjyqInfo> swYwList;

    /**
     * 即将逾期函调(税局)
     */
    private List<CollectSwJjyqInfo> swHdList;

    /**
     * 即将逾期业务(企业)
     */
    private List<CollectQyJjyqYwInfo> qyYwList;

    /**
     * 即将逾期函调(企业)
     */
    private List<CollectQyJjyqHdInfo> qyHdList;

    /**
     * (一、二类)平均办理天数
     */
    private CollectPjblTsInfo pjblTsInfo;

    /**
     * 子屏-平均办理天数
     */
    private List<CollectChPjblTsInfo> zpPjblTsInfo;

    /**
     * 新办类子屏列表
     */
    private List<CollectChPjblTsInfo> xblblTsInfo;

    /**
     * 子屏-一、二类平均办理天数
     */
    private List<CollectChPjblTsInfo> zpABblTsInfo;

    public List<CollectChPjblTsInfo> getXblblTsInfo() {
        return this.xblblTsInfo;

    }

    public void setXblblTsInfo(List<CollectChPjblTsInfo> xblblTsInfo) {
        this.xblblTsInfo = xblblTsInfo;
    }

    public List<CollectSwJjyqInfo> getSwYwList() {
        return swYwList;
    }

    public void setSwYwList(List<CollectSwJjyqInfo> swYwList) {
        this.swYwList = swYwList;
    }

    public List<CollectSwJjyqInfo> getSwHdList() {
        return swHdList;
    }

    public void setSwHdList(List<CollectSwJjyqInfo> swHdList) {
        this.swHdList = swHdList;
    }

    public List<CollectQyJjyqYwInfo> getQyYwList() {
        return qyYwList;
    }

    public void setQyYwList(List<CollectQyJjyqYwInfo> qyYwList) {
        this.qyYwList = qyYwList;
    }

    public List<CollectQyJjyqHdInfo> getQyHdList() {
        return qyHdList;
    }

    public void setQyHdList(List<CollectQyJjyqHdInfo> qyHdList) {
        this.qyHdList = qyHdList;
    }

    public CollectPjblTsInfo getPjblTsInfo() {
        return pjblTsInfo;
    }

    public void setPjblTsInfo(CollectPjblTsInfo pjblTsInfo) {
        this.pjblTsInfo = pjblTsInfo;
    }

    public List<CollectChPjblTsInfo> getZpPjblTsInfo() {
        return zpPjblTsInfo;
    }

    public void setZpPjblTsInfo(List<CollectChPjblTsInfo> zpPjblTsInfo) {
        this.zpPjblTsInfo = zpPjblTsInfo;
    }

    public List<CollectChPjblTsInfo> getZpABblTsInfo() {
        return zpABblTsInfo;
    }

    public void setZpABblTsInfo(List<CollectChPjblTsInfo> zpABblTsInfo) {
        this.zpABblTsInfo = zpABblTsInfo;
    }
}
