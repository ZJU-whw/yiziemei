package com.tl.bjts.swgl.cxfw.model.vo.atfx;

/**
 * @author : sxf
 * @description : 案头分析，共同分析人员vo
 * @date : 2025/10/28 11:44
 */
public class AtfxBaseCzryListVO {

    /**
     * 操作人员代码
     */
    private String czryDm;

    /**
     * 操作人员名称
     */
    private String czryMc;

    /**
     * 操作人员税务机关代码
     */
    private String swjgDm;


    public String getCzryDm() {
        return czryDm;
    }

    public void setCzryDm(String czryDm) {
        this.czryDm = czryDm;
    }

    public String getCzryMc() {
        return czryMc;
    }

    public void setCzryMc(String czryMc) {
        this.czryMc = czryMc;
    }

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    @Override
    public String toString() {
        return "AtfxBaseCzryListVO{" +
                "czryDm='" + czryDm + '\'' +
                ", czryMc='" + czryMc + '\'' +
                ", swjgDm='" + swjgDm + '\'' +
                '}';
    }
}
