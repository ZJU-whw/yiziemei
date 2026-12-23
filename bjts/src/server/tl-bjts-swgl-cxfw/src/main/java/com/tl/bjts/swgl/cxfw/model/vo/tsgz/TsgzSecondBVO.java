package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

import com.tl.bjts.swgl.cxfw.model.vo.collect.CollectChPjblTsInfo;
import com.tl.bjts.swgl.cxfw.model.vo.collect.CollectPjblTsInfo;
import com.tl.bjts.swgl.cxfw.model.vo.collect.CollectQyJjyqHdInfo;
import com.tl.bjts.swgl.cxfw.model.vo.collect.CollectQyJjyqYwInfo;

import java.util.List;

/**
 * @Author whg
 * @create 2023/6/8 15:37
 * @description：
 */
public class TsgzSecondBVO {

    /**
     * 即将逾期业务(企业)
     */
    private List<CollectQyJjyqYwInfo> qyYwList;

    /**
     * 即将逾期函调(企业)
     */
    private List<CollectQyJjyqHdInfo> qyHdList;

    /**
     * 子屏-平均办理天数
     */
    private List<CollectChPjblTsInfo> zpPjblTsInfo;

    /**
     * 子屏-一、二类平均办理天数
     */
    private List<CollectChPjblTsInfo> zpABblTsInfo;

    /**
     * 新办类子屏列表
     */
    private List<CollectChPjblTsInfo> xblblTsInfo;

    public List<CollectChPjblTsInfo> getXblblTsInfo() {
        return this.xblblTsInfo;

    }

    public void setXblblTsInfo(List<CollectChPjblTsInfo> xblblTsInfo) {
        this.xblblTsInfo = xblblTsInfo;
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
