package com.tl.bjts.swgl.glfw.model.vo.shfhfz.fztsqyqd;

import java.util.List;

/**
 * 说明：分组推送企业清单维护
 * 作者：李坤
 * 时间：3/11/20
 */
public class FztsqyqdVO {
    private String swjgmc;
    private List<QyqdmxVO> mx;

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public List<QyqdmxVO> getMx() {
        return mx;
    }

    public void setMx(List<QyqdmxVO> mx) {
        this.mx = mx;
    }
}
