package com.tl.bjts.swgl.cxfw.model.vo.atfx;

/**
 * @description 案头分析-疑点分析-触发异地核查疑点情况-涉及供货企业行（结构化数据，文案由前端组装）
 * @author: mamf
 * @date: 2026/10/20
 */
public class AtfxYdhcQyVO {

    /** 供货企业税号（ghfshxydm_1） */
    private String shxydm;
    /** 供货企业名称（ghfqymc_1） */
    private String qymc;
    /** 触发异地核查疑点的批次数 */
    private Long pcs;
    /** 主要涉及指标及触发次数，SQL 拼接串，形如 "指标1(次数),指标2(次数)" */
    private String hcydset;
    /** 综合得分范围，SQL 拼接串，形如 "最低分——最高分" */
    private String dffw;

    public String getShxydm() {
        return shxydm;
    }

    public void setShxydm(String shxydm) {
        this.shxydm = shxydm;
    }

    public String getQymc() {
        return qymc;
    }

    public void setQymc(String qymc) {
        this.qymc = qymc;
    }

    public Long getPcs() {
        return pcs;
    }

    public void setPcs(Long pcs) {
        this.pcs = pcs;
    }

    public String getHcydset() {
        return hcydset;
    }

    public void setHcydset(String hcydset) {
        this.hcydset = hcydset;
    }

    public String getDffw() {
        return dffw;
    }

    public void setDffw(String dffw) {
        this.dffw = dffw;
    }
}
