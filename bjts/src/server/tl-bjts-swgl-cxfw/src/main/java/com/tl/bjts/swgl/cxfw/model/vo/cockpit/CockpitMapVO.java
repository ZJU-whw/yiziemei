package com.tl.bjts.swgl.cxfw.model.vo.cockpit;

import java.util.List;

/**
 * @Author whg
 * @create 2023/2/27 17:25
 * @description：
 */
public class CockpitMapVO {

    /**
     * 地图信息
     */
    private List<CockpitMapDataVO> mapList;

    /**
     * 	标题信息
     */
    private List<CockpitTitleDataVO> titleList;

    public List<CockpitMapDataVO> getMapList() {
        return mapList;
    }

    public void setMapList(List<CockpitMapDataVO> mapList) {
        this.mapList = mapList;
    }

    public List<CockpitTitleDataVO> getTitleList() {
        return titleList;
    }

    public void setTitleList(List<CockpitTitleDataVO> titleList) {
        this.titleList = titleList;
    }
}
