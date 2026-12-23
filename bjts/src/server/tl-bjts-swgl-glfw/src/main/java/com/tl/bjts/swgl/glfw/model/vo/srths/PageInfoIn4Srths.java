package com.tl.bjts.swgl.glfw.model.vo.srths;

import com.tl.bjts.swgl.glfw.model.PageInfoIncludeSum;

/**
 * 描述:用于退税退还书的返回，包含 指标计划余额
 * 作者 likun
 * 时间 2020-12-10 10:10
 */
public class PageInfoIn4Srths<T> extends PageInfoIncludeSum {
    private String byjhyeDesc; //指标计划余额描述

    public String getByjhyeDesc() {
        return byjhyeDesc;
    }

    public void setByjhyeDesc(String byjhyeDesc) {
        this.byjhyeDesc = byjhyeDesc;
    }
}