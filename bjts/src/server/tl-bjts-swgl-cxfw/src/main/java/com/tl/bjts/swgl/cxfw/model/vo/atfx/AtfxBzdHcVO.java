package com.tl.bjts.swgl.cxfw.model.vo.atfx;

/**
 * @description 案头分析-疑点分析-备案单证核查情况（结构化数据，文案由前端根据标识与数值组装）
 * @author: mamf
 * @date: 2026/10/20
 */
public class AtfxBzdHcVO {

    /** 是否开通数字化备案单证（EDOC_APPLY 存在 result='2' 记录）；false 时其余字段均无意义 */
    private Boolean opened;
    /** 开通日期 yyyy-MM-dd（取最早一次成功审核的 audit_time），前端自行格式化为"yyyy年MM月" */
    private String ktsj;
    /** 企业主管税务机关代码是否以 13310 开头（台州市所属） */
    private Boolean taizhouQy;

    /** 是否存在备案任务下发数据 */
    private Boolean hasBaTask;
    /** 备案任务下发及完成统计 */
    private BzdBaTaskVO baTask;

    /** 是否存在日常审单核查完成数据 */
    private Boolean hasRcHc;
    /** 日常审单核查统计 */
    private BzdHcStatVO rcHc;

    /** 是否存在年度审单核查完成数据 */
    private Boolean hasNdHc;
    /** 年度审单核查统计 */
    private BzdHcStatVO ndHc;

    /** 日常+年度问题业务合计是否大于0 */
    private Boolean hasWtYw;
    /** 是否需要AI审单（hasWtYw 且 taizhouQy），前端据此决定是否展示AI区块 */
    private Boolean needAiReview;
    /** AI审单结果（预留，实现方案未定，当前恒为 null） */
    private Object aiSdhc;

    public Boolean getOpened() {
        return opened;
    }

    public void setOpened(Boolean opened) {
        this.opened = opened;
    }

    public String getKtsj() {
        return ktsj;
    }

    public void setKtsj(String ktsj) {
        this.ktsj = ktsj;
    }

    public Boolean getTaizhouQy() {
        return taizhouQy;
    }

    public void setTaizhouQy(Boolean taizhouQy) {
        this.taizhouQy = taizhouQy;
    }

    public Boolean getHasBaTask() {
        return hasBaTask;
    }

    public void setHasBaTask(Boolean hasBaTask) {
        this.hasBaTask = hasBaTask;
    }

    public BzdBaTaskVO getBaTask() {
        return baTask;
    }

    public void setBaTask(BzdBaTaskVO baTask) {
        this.baTask = baTask;
    }

    public Boolean getHasRcHc() {
        return hasRcHc;
    }

    public void setHasRcHc(Boolean hasRcHc) {
        this.hasRcHc = hasRcHc;
    }

    public BzdHcStatVO getRcHc() {
        return rcHc;
    }

    public void setRcHc(BzdHcStatVO rcHc) {
        this.rcHc = rcHc;
    }

    public Boolean getHasNdHc() {
        return hasNdHc;
    }

    public void setHasNdHc(Boolean hasNdHc) {
        this.hasNdHc = hasNdHc;
    }

    public BzdHcStatVO getNdHc() {
        return ndHc;
    }

    public void setNdHc(BzdHcStatVO ndHc) {
        this.ndHc = ndHc;
    }

    public Boolean getHasWtYw() {
        return hasWtYw;
    }

    public void setHasWtYw(Boolean hasWtYw) {
        this.hasWtYw = hasWtYw;
    }

    public Boolean getNeedAiReview() {
        return needAiReview;
    }

    public void setNeedAiReview(Boolean needAiReview) {
        this.needAiReview = needAiReview;
    }

    public Object getAiSdhc() {
        return aiSdhc;
    }

    public void setAiSdhc(Object aiSdhc) {
        this.aiSdhc = aiSdhc;
    }
}
