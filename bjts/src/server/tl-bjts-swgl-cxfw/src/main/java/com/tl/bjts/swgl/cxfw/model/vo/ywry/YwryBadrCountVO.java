package com.tl.bjts.swgl.cxfw.model.vo.ywry;

/**
 * 说明：备案确认管理（税务端待办工作台）分组待办计数出参
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class YwryBadrCountVO {

    /**
     * 待确认数
     */
    private Integer dqr;

    /**
     * 待回退申请数
     */
    private Integer htsq;

    /**
     * 待备任务数
     */
    private Integer dbrw;

    /**
     * 全部数
     */
    private Integer allcnt;

    public Integer getDqr() {
        return dqr;
    }

    public void setDqr(Integer dqr) {
        this.dqr = dqr;
    }

    public Integer getHtsq() {
        return htsq;
    }

    public void setHtsq(Integer htsq) {
        this.htsq = htsq;
    }

    public Integer getDbrw() {
        return dbrw;
    }

    public void setDbrw(Integer dbrw) {
        this.dbrw = dbrw;
    }

    public Integer getAllcnt() {
        return allcnt;
    }

    public void setAllcnt(Integer allcnt) {
        this.allcnt = allcnt;
    }
}
