package com.tl.bjts.swgl.cxfw.model.vo.ywly;

/**
 * 说明：变更历史摘要出参对象
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyChangeHistoryVO {

    /** 变更类型 */
    private String bglx;
    /** 变更类型名称 */
    private String bglxName;
    /** 变更来源 */
    private String bgly;
    /** 变更来源名称 */
    private String bglyName;
    /** 事件发生时间 */
    private String sjsj;
    /** 经办人 */
    private String sjr;
    /** 回退原因 */
    private String htyy;
    /** 驳回原因 */
    private String bhyy;
    /** 申请状态 */
    private String sqzt;
    /** 申请状态名称 */
    private String sqztName;
    /** 处理时间（仅「企业申请回退」行有值，为税务端受理/驳回时间） */
    private String clSj;
    /** 处理人（仅「企业申请回退」行有值，为税务端受理/驳回经办人） */
    private String clr;

    public String getBglx() {
        return bglx;
    }

    public void setBglx(String bglx) {
        this.bglx = bglx;
    }

    public String getBglxName() {
        return bglxName;
    }

    public void setBglxName(String bglxName) {
        this.bglxName = bglxName;
    }

    public String getBgly() {
        return bgly;
    }

    public void setBgly(String bgly) {
        this.bgly = bgly;
    }

    public String getBglyName() {
        return bglyName;
    }

    public void setBglyName(String bglyName) {
        this.bglyName = bglyName;
    }

    public String getSjsj() {
        return sjsj;
    }

    public void setSjsj(String sjsj) {
        this.sjsj = sjsj;
    }

    public String getSjr() {
        return sjr;
    }

    public void setSjr(String sjr) {
        this.sjr = sjr;
    }

    public String getHtyy() {
        return htyy;
    }

    public void setHtyy(String htyy) {
        this.htyy = htyy;
    }

    public String getBhyy() {
        return bhyy;
    }

    public void setBhyy(String bhyy) {
        this.bhyy = bhyy;
    }

    public String getSqzt() {
        return sqzt;
    }

    public void setSqzt(String sqzt) {
        this.sqzt = sqzt;
    }

    public String getSqztName() {
        return sqztName;
    }

    public void setSqztName(String sqztName) {
        this.sqztName = sqztName;
    }

    public String getClSj() {
        return clSj;
    }

    public void setClSj(String clSj) {
        this.clSj = clSj;
    }

    public String getClr() {
        return clr;
    }

    public void setClr(String clr) {
        this.clr = clr;
    }

    @Override
    public String toString() {
        return "YwlyChangeHistoryVO{" +
                "bglx='" + bglx + '\'' +
                ", bgly='" + bgly + '\'' +
                ", sjsj='" + sjsj + '\'' +
                ", sjr='" + sjr + '\'' +
                '}';
    }
}
