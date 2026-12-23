package com.tl.bjts.swgl.glfw.model.vo.shfhfz.fztsgwpl;

import com.tl.bjts.swgl.glfw.model.vo.shfhfz.sjtsgwry.CzryxxVO;

import java.util.List;

/**
 * 说明：调整人员列表
 * 作者：李坤
 * 时间：3/12/20
 */
public class TzryListVO {
    private String swjgmc;
    private List<CzryxxVO> before;
    private List<CzryxxVO> after;

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public List<CzryxxVO> getBefore() {
        return before;
    }

    public void setBefore(List<CzryxxVO> before) {
        this.before = before;
    }

    public List<CzryxxVO> getAfter() {
        return after;
    }

    public void setAfter(List<CzryxxVO> after) {
        this.after = after;
    }
}
