package com.tl.bjts.swgl.cxfw.model.dto.ywry;

import com.tl.common.ext.annotation.IsNumber;
import com.tl.common.ext.model.BaseListDTO;

/**
 * 说明：档案信息库（税务端第三个菜单）查询入参
 * 说明：列表与详情共用一份入参，由后端按接口路径决定生效的字段集
 * 说明：档案库按「一人一档」全省归并口径查询，不做辖区过滤
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class YwryArchiveDTO extends BaseListDTO {

    /**
     * 证件号码，模糊匹配，字母不区分大小写
     */
    private String zjhm;

    /**
     * 业务员姓名，模糊匹配
     */
    private String ywyxm;

    /**
     * 计数类型：1 关联企业数 / 2 三员关联数 / 3 一般关联数 / 4 风险名库计数
     */
    private String khtjType;

    /**
     * 计数下限（含）
     */
    private Integer khtjMin;

    /**
     * 计数上限（含）
     */
    private Integer khtjMax;

    /**
     * 是否跨地市备案：1 是 / 0 否，空表示全部
     */
    private String sfkcs;

    /**
     * 时间类型：1 首次备案时间 / 2 最近变更时间 / 3 最近业务日期
     */
    private String timeType;

    /**
     * 时间起 yyyy-MM-dd，含当天
     */
    private String timeQ;

    /**
     * 时间止 yyyy-MM-dd，含当天
     */
    private String timeZ;

    /**
     * 辖区代码（由业务层按当前操作员回填）
     * 说明：档案库为全省归并口径，当前不参与过滤，预留用于后续按辖区收窄
     */
    private String qxdm;

    /**
     * 企业分组代码（接单分组），精确匹配 tl_bjts.gs_dj_cktmsdab.zs_swjg_dm
     * 说明：选择后仅展示在该分组内有备案企业的业务员档案；不传表示不限分组
     */
    private String qyfzdm;

    public String getZjhm() {
        return zjhm;
    }

    public void setZjhm(String zjhm) {
        this.zjhm = zjhm;
    }

    public String getYwyxm() {
        return ywyxm;
    }

    public void setYwyxm(String ywyxm) {
        this.ywyxm = ywyxm;
    }

    public String getKhtjType() {
        return khtjType;
    }

    public void setKhtjType(String khtjType) {
        this.khtjType = khtjType;
    }

    public Integer getKhtjMin() {
        return khtjMin;
    }

    public void setKhtjMin(Integer khtjMin) {
        this.khtjMin = khtjMin;
    }

    public Integer getKhtjMax() {
        return khtjMax;
    }

    public void setKhtjMax(Integer khtjMax) {
        this.khtjMax = khtjMax;
    }

    public String getSfkcs() {
        return sfkcs;
    }

    public void setSfkcs(String sfkcs) {
        this.sfkcs = sfkcs;
    }

    public String getTimeType() {
        return timeType;
    }

    public void setTimeType(String timeType) {
        this.timeType = timeType;
    }

    public String getTimeQ() {
        return timeQ;
    }

    public void setTimeQ(String timeQ) {
        this.timeQ = timeQ;
    }

    public String getTimeZ() {
        return timeZ;
    }

    public void setTimeZ(String timeZ) {
        this.timeZ = timeZ;
    }

    public String getQxdm() {
        return qxdm;
    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    public String getQyfzdm() {
        return qyfzdm;
    }

    public void setQyfzdm(String qyfzdm) {
        this.qyfzdm = qyfzdm;
    }

    @Override
    public String toString() {
        return "YwryArchiveDTO{" +
                "zjhm='" + zjhm + '\'' +
                ", ywyxm='" + ywyxm + '\'' +
                ", khtjType='" + khtjType + '\'' +
                ", khtjMin=" + khtjMin +
                ", khtjMax=" + khtjMax +
                ", sfkcs='" + sfkcs + '\'' +
                ", timeType='" + timeType + '\'' +
                ", timeQ='" + timeQ + '\'' +
                ", timeZ='" + timeZ + '\'' +
                ", qxdm='" + qxdm + '\'' +
                ", qyfzdm='" + qyfzdm + '\'' +
                '}';
    }
}
