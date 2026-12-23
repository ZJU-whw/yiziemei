package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

import java.util.List;

/**
 * @Author whg
 * @create 2023/9/26 14:04
 * @description：
 */
public class TsgzSecEListVO {

    /**
     * 综合管理类
     */
    private List<TsgzSecEVO> zhList;

    /**
     * 申报管理类
     */
    private List<TsgzSecEVO> sbList;

    /**
     * 函调管理类
     */
    private List<TsgzSecEVO> hdList;

    /**
     * 风险管理类
     */
    private List<TsgzSecEVO> fxList;

    public List<TsgzSecEVO> getZhList() {
        return zhList;
    }

    public void setZhList(List<TsgzSecEVO> zhList) {
        this.zhList = zhList;
    }

    public List<TsgzSecEVO> getSbList() {
        return sbList;
    }

    public void setSbList(List<TsgzSecEVO> sbList) {
        this.sbList = sbList;
    }

    public List<TsgzSecEVO> getHdList() {
        return hdList;
    }

    public void setHdList(List<TsgzSecEVO> hdList) {
        this.hdList = hdList;
    }

    public List<TsgzSecEVO> getFxList() {
        return fxList;
    }

    public void setFxList(List<TsgzSecEVO> fxList) {
        this.fxList = fxList;
    }
}
