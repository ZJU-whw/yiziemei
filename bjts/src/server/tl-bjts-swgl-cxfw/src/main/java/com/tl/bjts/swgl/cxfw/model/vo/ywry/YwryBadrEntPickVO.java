package com.tl.bjts.swgl.cxfw.model.vo.ywry;

/**
 * 说明：备案确认管理 —— 「按企业筛选」弹框出参（按企业聚合的待办计数）
 * 说明：只返回有待办的企业（待确认 + 待回退 + 待备任务 > 0）
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class YwryBadrEntPickVO {

    /**
     * 纳税人识别号
     */
    private String nsrsbh;

    /**
     * 企业名称
     */
    private String qymc;

    /**
     * 待确认数（备案状态 = 待确认）
     */
    private Integer dqr;

    /**
     * 待回退数（存在待受理的企业回退申请）
     */
    private Integer htsq;

    /**
     * 待备任务数（未备案且由税务端发起）
     */
    private Integer dbrw;

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getQymc() {
        return qymc;
    }

    public void setQymc(String qymc) {
        this.qymc = qymc;
    }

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
}
