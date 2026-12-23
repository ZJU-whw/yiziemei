package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

import java.util.List;

/**
 * @Author whg
 * @create 2023/6/9 13:53
 * @description：
 */
public class TsgzSecFVO {

    /**
     * 按照下属税务统计
     */
    private List<TsgzSecFSw> swList;

    /**
     * 按照下属企业统计
     */
    private List<TsgzSecFQy> qyList;

    /**
     * 跨境电商980数据列表
     */
    private List<TsgzSecFKjdsVO> kjds980List;

    /**
     * 是否支持下钻查询
     */
    private Boolean supportDown;

    public List<TsgzSecFKjdsVO> getKjds980List() {
        return this.kjds980List;

    }

    public void setKjds980List(List<TsgzSecFKjdsVO> kjds980List) {
        this.kjds980List = kjds980List;
    }

    public List<TsgzSecFSw> getSwList() {
        return swList;
    }

    public void setSwList(List<TsgzSecFSw> swList) {
        this.swList = swList;
    }

    public List<TsgzSecFQy> getQyList() {
        return qyList;
    }

    public void setQyList(List<TsgzSecFQy> qyList) {
        this.qyList = qyList;
    }

    public Boolean getSupportDown() {
        return supportDown;
    }

    public void setSupportDown(Boolean supportDown) {
        this.supportDown = supportDown;
    }
}
