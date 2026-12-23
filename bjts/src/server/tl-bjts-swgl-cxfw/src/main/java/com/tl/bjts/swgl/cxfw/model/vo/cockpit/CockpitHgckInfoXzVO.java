package com.tl.bjts.swgl.cxfw.model.vo.cockpit;

import java.util.List;

/**
 * @Author whg
 * @create 2023/1/5 9:10
 * @description：
 */
public class CockpitHgckInfoXzVO {

    /**
     * 分商品
     */
    private List<CockpitHgckInfoSpVO> spList;

    /**
     * 分贸易方式
     */
    private List<CockpitHgckInfoMyVO> myList;

    /**
     * 分分类管理等级
     */
    //private List<CockpitHgckInfoFlVO> flList;

    /**
     * 分口岸
     */
    //private List<CockpitHgckInfoKaVO> kaList;

    /**
     * 分地区
     */
    private List<CockpitHgckInfoDqVO> dqList;

    /**
     * 分组织
     */
    private List<CockpitHgckInfoZzVO> zzList;

    /**
     * 分国别
     */
    private List<CockpitHgckInfoGbVO> gbList;

    /**
     * 分跨境电商
     */
    //private List<CockpitHgckInfoDsVO> dsList;

    public List<CockpitHgckInfoSpVO> getSpList() {
        return spList;
    }

    public void setSpList(List<CockpitHgckInfoSpVO> spList) {
        this.spList = spList;
    }

    public List<CockpitHgckInfoMyVO> getMyList() {
        return myList;
    }

    public void setMyList(List<CockpitHgckInfoMyVO> myList) {
        this.myList = myList;
    }

    public List<CockpitHgckInfoDqVO> getDqList() {
        return dqList;
    }

    public void setDqList(List<CockpitHgckInfoDqVO> dqList) {
        this.dqList = dqList;
    }

    public List<CockpitHgckInfoZzVO> getZzList() {
        return zzList;
    }

    public void setZzList(List<CockpitHgckInfoZzVO> zzList) {
        this.zzList = zzList;
    }

    public List<CockpitHgckInfoGbVO> getGbList() {
        return gbList;
    }

    public void setGbList(List<CockpitHgckInfoGbVO> gbList) {
        this.gbList = gbList;
    }
}
