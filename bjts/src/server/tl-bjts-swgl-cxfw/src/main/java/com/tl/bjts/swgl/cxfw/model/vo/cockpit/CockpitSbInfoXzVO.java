package com.tl.bjts.swgl.cxfw.model.vo.cockpit;

import java.util.List;

/**
 * @Author whg
 * @create 2023/1/4 17:34
 * @description：
 */
public class CockpitSbInfoXzVO {

    /**
     * 备案情况
     */
    private CockpitSbInfoBaVO baInfo;

    /**
     * 申报情况
     */
    private List<CockpitSbInfoSbVO> sbList;

    public CockpitSbInfoBaVO getBaInfo() {
        return baInfo;
    }

    public void setBaInfo(CockpitSbInfoBaVO baInfo) {
        this.baInfo = baInfo;
    }

    public List<CockpitSbInfoSbVO> getSbList() {
        return sbList;
    }

    public void setSbList(List<CockpitSbInfoSbVO> sbList) {
        this.sbList = sbList;
    }
}
