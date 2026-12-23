package com.tl.bjts.swgl.cxfw.model.dto.ywly;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * 说明：业务跟单员对象（YWRY_BA_GDY）
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyGdyDTO {

    /**
     * 跟单员姓名
     */
    @NotEmpty(msg = "【跟单员姓名】不能为空")
    private String xm;

    /**
     * 证件类型
     */
    private String zjlx;

    /**
     * 证件号码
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
        return "YwlyGdyDTO{" +
                "xm='" + xm + '\'' +
                ", zjlx='" + zjlx + '\'' +
                ", zjhm='" + zjhm + '\'' +
                ", sjhm='" + sjhm + '\'' +
                '}';
    }
}
