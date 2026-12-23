package com.tl.bjts.swgl.cxfw.model.vo.collect;

import com.tl.bjts.swgl.cxfw.model.vo.tsgz.TsgzSecFKjdsVO;

import java.util.List;
import java.util.Map;

/**
 * @Author whg
 * @create 2023/6/8 18:43
 * @description：
 */
public class CollectChFInfo {

    private Map<Integer,List<CollectFSwInfo>> swMap;

    public Map<Integer, List<CollectFSwInfo>> getSwMap() {
        return swMap;
    }

    public void setSwMap(Map<Integer, List<CollectFSwInfo>> swMap) {
        this.swMap = swMap;
    }

    private List<TsgzSecFKjdsVO> swList;

    public List<TsgzSecFKjdsVO> getSwList() {
        return this.swList;

    }

    public void setSwList(List<TsgzSecFKjdsVO> swList) {
        this.swList = swList;
    }
}
