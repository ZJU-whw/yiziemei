package com.tl.bjts.swgl.dzba.model.vo.common;

/**
 * @描述: 税务机关信息
 * @作者: likun
 * @时间: 2021/7/6 16:03
 */
public class SwjgInfo {
    private String swjgDm;
    private String swjgMc;
    private String swjgJc;
    // 上级税务机关代码
    private String swjgDmSj;
    //显示缩写
    private String  swjgSx;
    // 获取权限代码
    private String qxdm;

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

    public String getSwjgJc() {
        return swjgJc;
    }

    public void setSwjgJc(String swjgJc) {
        this.swjgJc = swjgJc;
    }

    public String getSwjgSx() {
        return swjgSx;
    }

    public void setSwjgSx(String swjgSx) {
        this.swjgSx = swjgSx;
    }

    public String getSwjgDmSj() {
        return swjgDmSj;
    }

    public void setSwjgDmSj(String swjgDmSj) {
        this.swjgDmSj = swjgDmSj;
    }

    public String getQxdm() {
        return qxdm;
    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }
}
