package com.tl.bjts.swgl.cxfw.model.vo;

/**
 * @author : sxf
 * @description : 税务机关代码vo
 * @date : 2025/11/5 17:00
 */
public class DmSwjgVO {

    /**
     * 税务机关代码
     */
    private String swjgDm;

    /**
     * 税务机关名称
     */
    private String swjgMc;


    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getSwjgMc() {
        return swjgMc;
    }

    public void setSwjgMc(String swjgMc) {
        this.swjgMc = swjgMc;
    }


    @Override
    public String toString() {
        return "DmSwjgVO{" +
                "swjgDm='" + swjgDm + '\'' +
                ", swjgMc='" + swjgMc + '\'' +
                '}';
    }
}
