package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import java.util.List;

/**
 * @description 案头分析-疑点分析-触发异地核查疑点情况（结构化数据，文案由前端根据标识与数值组装）
 * @author: mamf
 * @date: 2026/10/20
 */
public class AtfxYdhcVO {

    /** 是否触发异地核查疑点（触发批次数>0）；false 时前端展示"该出口企业尚未触发异地核查疑点。"，qyList 为 null */
    private Boolean hasYdhc;
    /** 触发异地核查疑点的批次数（自总局启用异地核查机制以来，按所属期+批次去重） */
    private Long ydhcPcs;
    /** 涉及供货企业列表；hasYdhc=false 时为 null */
    private List<AtfxYdhcQyVO> qyList;

    public Boolean getHasYdhc() {
        return hasYdhc;
    }

    public void setHasYdhc(Boolean hasYdhc) {
        this.hasYdhc = hasYdhc;
    }

    public Long getYdhcPcs() {
        return ydhcPcs;
    }

    public void setYdhcPcs(Long ydhcPcs) {
        this.ydhcPcs = ydhcPcs;
    }

    public List<AtfxYdhcQyVO> getQyList() {
        return qyList;
    }

    public void setQyList(List<AtfxYdhcQyVO> qyList) {
        this.qyList = qyList;
    }
}
