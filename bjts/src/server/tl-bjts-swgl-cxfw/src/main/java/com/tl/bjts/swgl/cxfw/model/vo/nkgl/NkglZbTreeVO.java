package com.tl.bjts.swgl.cxfw.model.vo.nkgl;

import java.util.List;

/**
 * @Author whg
 * @create 2023/10/18 18:40
 * @description：
 */
public class NkglZbTreeVO {

    /**
     * 指标名称
     */
    private String zbmc;

    /**
     * 指标编号
     */
    private String zbbh;

    /**
     * 指标类别
     */
    private String zblb;

    /**
     * 子集合
     */
    private List<NkglZbTreeVO> items;

    public String getZbmc() {
        return zbmc;
    }

    public void setZbmc(String zbmc) {
        this.zbmc = zbmc;
    }

    public String getZbbh() {
        return zbbh;
    }

    public void setZbbh(String zbbh) {
        this.zbbh = zbbh;
    }

    public String getZblb() {
        return zblb;
    }

    public void setZblb(String zblb) {
        this.zblb = zblb;
    }

    public List<NkglZbTreeVO> getItems() {
        return items;
    }

    public void setItems(List<NkglZbTreeVO> items) {
        this.items = items;
    }
}
