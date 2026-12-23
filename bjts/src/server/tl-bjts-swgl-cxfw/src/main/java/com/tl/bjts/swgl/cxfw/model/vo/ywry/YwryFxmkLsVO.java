package com.tl.bjts.swgl.cxfw.model.vo.ywry;

import com.tl.bjts.swgl.general.annotation.Dict;

/**
 * 说明：风险名库操作留痕 VO（历史留痕浮窗）
 * 说明：xgqnr/xghnr 为全量快照的 JSON 串（key 为字段项代码），返回前已逐字段比对裁剪为本次实际发生变更的字段
 * 说明：recordSnapshot 为未裁剪的完整后值快照，用于渲染「记录」列的记录摘要
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class YwryFxmkLsVO {

    /**
     * 留痕ID
     */
    private String lsid;

    /**
     * 风险记录ID
     */
    private String fxmkid;

    /**
     * 证件号码
     */
    private String zjhm;

    /**
     * 操作类型（字典 YWY_CZLX）：1新增 2修改 3删除 4解除 5撤销
     */
    @Dict("YWY_CZLX")
    private String czlx;

    /**
     * 操作原因
     */
    private String czyy;

    /**
     * 操作人
     */
    private String czr;

    /**
     * 操作时间 yyyy-MM-dd HH:mm:ss
     */
    private String czsj;

    /**
     * 操作机关代码
     */
    private String cjjgdm;

    /**
     * 操作机关名称
     */
    private String cjjgmc;

    /**
     * 修改前内容 JSON
     * 说明：只含本次实际发生变更的字段，值为变更前取值；新增留痕无前值时为空对象
     */
    private String xgqnr;

    /**
     * 修改后内容 JSON
     * 说明：只含本次实际发生变更的字段，值为变更后取值
     */
    private String xghnr;

    /**
     * 记录摘要快照 JSON（未裁剪的完整后值快照）
     * 说明：xgqnr / xghnr 返回前会裁剪为「本次实际发生变更的字段」，
     *      前端「记录」列需要的是记录摘要（风险类型 / 标注期限区间 / 有效状态），
     *      裁剪后取不到，故单独返回未裁剪的完整后值快照供前端渲染记录列
     */
    private String recordSnapshot;

    public String getLsid() {
        return lsid;
    }

    public void setLsid(String lsid) {
        this.lsid = lsid;
    }

    public String getFxmkid() {
        return fxmkid;
    }

    public void setFxmkid(String fxmkid) {
        this.fxmkid = fxmkid;
    }

    public String getZjhm() {
        return zjhm;
    }

    public void setZjhm(String zjhm) {
        this.zjhm = zjhm;
    }

    public String getCzlx() {
        return czlx;
    }

    public void setCzlx(String czlx) {
        this.czlx = czlx;
    }

    public String getCzyy() {
        return czyy;
    }

    public void setCzyy(String czyy) {
        this.czyy = czyy;
    }

    public String getCzr() {
        return czr;
    }

    public void setCzr(String czr) {
        this.czr = czr;
    }

    public String getCzsj() {
        return czsj;
    }

    public void setCzsj(String czsj) {
        this.czsj = czsj;
    }

    public String getCjjgdm() {
        return cjjgdm;
    }

    public void setCjjgdm(String cjjgdm) {
        this.cjjgdm = cjjgdm;
    }

    public String getCjjgmc() {
        return cjjgmc;
    }

    public void setCjjgmc(String cjjgmc) {
        this.cjjgmc = cjjgmc;
    }

    public String getXgqnr() {
        return xgqnr;
    }

    public void setXgqnr(String xgqnr) {
        this.xgqnr = xgqnr;
    }

    public String getXghnr() {
        return xghnr;
    }

    public void setXghnr(String xghnr) {
        this.xghnr = xghnr;
    }

    public String getRecordSnapshot() {
        return recordSnapshot;
    }

    public void setRecordSnapshot(String recordSnapshot) {
        this.recordSnapshot = recordSnapshot;
    }
}
