package com.tl.bjts.swgl.glfw.model.vo.plan;

import com.tl.common.ext.model.PageInfo;

import java.math.BigDecimal;

/**
 * 描述:用于退税计划下达的返回，包含 是否显示可分配指标余额 （Y/N表示，Y代表显示，N代表不显示）和可分配指标余额
 * 作者 likun
 * 时间 2020-12-07 16:36
 */
public class PageInfoIn4Tsjhxd<T> extends PageInfo {
    private String showYe;
    private BigDecimal byjhye;

    public String getShowYe() {
        return showYe;
    }

    public void setShowYe(String showYe) {
        this.showYe = showYe;
    }

    public BigDecimal getByjhye() {
        return byjhye;
    }

    public void setByjhye(BigDecimal byjhye) {
        this.byjhye = byjhye;
    }
}
