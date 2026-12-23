package com.tl.bjts.swgl.cxfw.model.domain;

/**
 * 描述:街道乡镇
 * 作者 likun
 * 时间 2020-06-10 15:25
 */
public class DmJdxzModel {
    private String jdxzDm;
    private String jdxzMc;
    private String xzqhxzDm;//上级的行政区划乡镇代码
    private String yxbz;

    public String getJdxzDm() {
        return jdxzDm;
    }

    public void setJdxzDm(String jdxzDm) {
        this.jdxzDm = jdxzDm;
    }

    public String getJdxzMc() {
        return jdxzMc;
    }

    public void setJdxzMc(String jdxzMc) {
        this.jdxzMc = jdxzMc;
    }

    public String getXzqhxzDm() {
        return xzqhxzDm;
    }

    public void setXzqhxzDm(String xzqhxzDm) {
        this.xzqhxzDm = xzqhxzDm;
    }

    public String getYxbz() {
        return yxbz;
    }

    public void setYxbz(String yxbz) {
        this.yxbz = yxbz;
    }
}
