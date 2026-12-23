package com.tl.bjts.swgl.cxfw.model.vo.tsgz;

/**
 * @Author whg
 * @create 2023/6/8 14:03
 * @description：
 */
public class TsgzSecADq extends TsgzSecACkqk{

    /**
     * 税务机关代码
     */
    private String swjgDm;

    /**
     * 地区
     */
    private String area;

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }
}
