package com.tl.bjts.swgl.cxfw.model.dto.nkgl;

import com.tl.common.ext.model.BaseListDTO;

/**
 * @Author whg
 * @create 2024/3/28 11:15
 * @description：
 */
public class NkglZbConfigDTO extends BaseListDTO {

    /**
     * 内控指标编号
     */
    private String nkzbbh;

    /**
     * 内控指标类别：综合管理类、申报管理类、函调管理类、风险管理类
     */
    private String nkzblb;

    /**
     * 内控指标名称
     */
    private String nkzbmc;

    /**
     * 内控风险等级：高、中、低
     */
    private String nkfxdj;

    /**
     * 内控业务领域：
     * 出口税收函调管理
     * 出口退（免）税备案事项
     * 出口退（免）税调查评估
     * 出口退（免）税分类管理
     * 出口退（免）税风险管理
     * 出口退（免）税岗位设置
     * 出口退（免）税审核
     * 出口退（免）税实地核查
     */
    private String nkywly;

    /**
     * 事前提醒类型：0-否、1-是
     */
    private String sqtxlx;

    /**
     * 事中预警类型：0-否、1-是
     */
    private String szyjlx;

    /**
     * 事后监督类型：0-否、1-是
     */
    private String shjdlx;

    public String getNkzbbh() {
        return nkzbbh;
    }

    public void setNkzbbh(String nkzbbh) {
        this.nkzbbh = nkzbbh;
    }

    public String getNkzblb() {
        return nkzblb;
    }

    public void setNkzblb(String nkzblb) {
        this.nkzblb = nkzblb;
    }

    public String getNkzbmc() {
        return nkzbmc;
    }

    public void setNkzbmc(String nkzbmc) {
        this.nkzbmc = nkzbmc;
    }

    public String getNkfxdj() {
        return nkfxdj;
    }

    public void setNkfxdj(String nkfxdj) {
        this.nkfxdj = nkfxdj;
    }

    public String getNkywly() {
        return nkywly;
    }

    public void setNkywly(String nkywly) {
        this.nkywly = nkywly;
    }

    public String getSqtxlx() {
        return sqtxlx;
    }

    public void setSqtxlx(String sqtxlx) {
        this.sqtxlx = sqtxlx;
    }

    public String getSzyjlx() {
        return szyjlx;
    }

    public void setSzyjlx(String szyjlx) {
        this.szyjlx = szyjlx;
    }

    public String getShjdlx() {
        return shjdlx;
    }

    public void setShjdlx(String shjdlx) {
        this.shjdlx = shjdlx;
    }
}
