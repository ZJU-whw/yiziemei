package com.tl.bjts.swgl.cxfw.model.vo.ywly;

/**
 * 说明：跟单员出参对象（BA_DETAIL 的 gdyList 元素）
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyGdyVO {

    /**
     * 跟单员姓名
     */
    private String xm;

    /**
     * 证件类型
     */
    private String zjlx;

    /**
     * 跟单员证件号码
     */
    private String zjhm;

    /**
     * 手机号码
     */
    private String sjhm;

    public String getXm() {
        return xm;
    }

    public void setXm(String xm) {
        this.xm = xm;
    }

    public String getZjlx() {
        return zjlx;
    }

    public void setZjlx(String zjlx) {
        this.zjlx = zjlx;
    }

    public String getZjhm() {
        return zjhm;
    }

    public void setZjhm(String zjhm) {
        this.zjhm = zjhm;
    }

    public String getSjhm() {
        return sjhm;
    }

    public void setSjhm(String sjhm) {
        this.sjhm = sjhm;
    }

    @Override
    public String toString() {
        return "YwlyGdyVO{" +
                "xm='" + xm + '\'' +
                ", zjlx='" + zjlx + '\'' +
                ", zjhm='" + zjhm + '\'' +
                ", sjhm='" + sjhm + '\'' +
                '}';
    }
}
