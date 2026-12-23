package com.tl.bjts.swgl.cxfw.model.vo.collect;

import java.util.List;

/**
 * @Author whg
 * @create 2023/6/6 17:44
 * @description：退免税办理情况
 */
public class CollectAInfo {

    /**
     * 按下属企业统计
     */
    private List<CollectAQyInfo> qyList;

    /**
     * 按下属税局统计
     */
    private List<CollectASwInfo> swList;

    public List<CollectAQyInfo> getQyList() {
        return qyList;
    }

    public void setQyList(List<CollectAQyInfo> qyList) {
        this.qyList = qyList;
    }

    public List<CollectASwInfo> getSwList() {
        return swList;
    }

    public void setSwList(List<CollectASwInfo> swList) {
        this.swList = swList;
    }
}
