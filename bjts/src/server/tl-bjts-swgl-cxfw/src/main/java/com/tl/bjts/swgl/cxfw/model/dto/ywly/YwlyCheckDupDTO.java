package com.tl.bjts.swgl.cxfw.model.dto.ywly;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * 说明：BA_CHECK_DUP 入参（证件号码判重）
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyCheckDupDTO {

    /**
     * 证件号码
     */
    @NotEmpty(msg = "【证件号码】不能为空")
    private String zjhm;

    /**
     * 证件类型
     */
    private String zjlx;

    public String getZjhm() {
        return zjhm;
    }

    public void setZjhm(String zjhm) {
        this.zjhm = zjhm;
    }

    public String getZjlx() {
        return zjlx;
    }

    public void setZjlx(String zjlx) {
        this.zjlx = zjlx;
    }

    @Override
    public String toString() {
        return "YwlyCheckDupDTO{" +
                "zjhm='" + zjhm + '\'' +
                ", zjlx='" + zjlx + '\'' +
                '}';
    }
}
