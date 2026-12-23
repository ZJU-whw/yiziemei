package com.tl.bjts.swgl.cxfw.model.dto.ywry;

import com.tl.common.ext.model.BaseListDTO;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.List;

/**
 * 说明：备案确认管理（税务端待办工作台）查询入参
 * 说明：日期区间字段按 yyyy-MM-dd 字符串接收；orderSql 由前端列配置排序直接下传
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class YwryBadrDTO extends BaseListDTO {

    /**
     * 分组：1 待确认 / 2 待回退申请 / 3 待备任务 / 4 全部
     */
    private String group;

    /**
     * 纳税人识别号（模糊匹配）
     */
    private String nsrsbh;

    /**
     * 企业名称（模糊匹配）
     */
    private String qymc;

    /**
     * 企业类型
     */
    private String qylx;

    /**
     * 管理类别
     */
    private String gllb;

    /**
     * 主管退税机关
     */
    private String swjgdm;

    /**
     * 企业分组代码（接单分组），精确匹配 tl_bjts.gs_dj_cktmsdab.zs_swjg_dm
     * 说明：由「税务机关」下拉联动带出，选择后查询范围限定为该分组内的企业；不传表示不限分组
     * 说明：与上面的 group 字段（待办标签分组）是两个不同语义，不可混淆
     */
    private String qyfzdm;

    /**
     * 业务员姓名（模糊匹配）
     */
    private String ywyxm;

    /**
     * 证件类型
     */
    private String zjlx;

    /**
     * 证件号码（精确匹配）
     */
    private String zjhm;

    /**
     * 业务员状态
     */
    private String ywyzt;

    /**
     * 备案状态
     */
    private String bazt;

    /**
     * 是否超期 Y / N
     */
    private String yjz;

    /**
     * 备案次数（等值筛选）
     */
    private Integer bacs;

    /**
     * 回退申请状态：1 待受理 / 2 已受理（已回退）/ 3 已驳回
     * 说明：取该备案记录下最新一条「企业申请回退」的申请状态
     */
    private String sqzt;

    /**
     * 风险标识：Y 命中 / N 未命中
     * 说明：以业务员档案表 YWRY_DA.FXDJ 是否有值判定
     */
    private String fxdjHit;

    /**
     * 提交时间起 yyyy-MM-dd
     */
    private String tjSjQ;

    /**
     * 提交时间止 yyyy-MM-dd
     */
    private String tjSjZ;


    /**
     * 辖区代码（由业务层按当前操作员回填，外部传入无效）
     */
    private String qxdm;

    /**
     * 备案ID（确认弹窗详情接口用，列表查询不使用）
     */
    private BigDecimal baId;

    private List<String> ywyztList;

    public List<String> getYwyztList() {
        return this.ywyztList;

    }

    public void setYwyztList(List<String> ywyztList) {
        this.ywyztList = ywyztList;
    }

    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        this.group = group;
    }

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

    public String getQylx() {
        return qylx;
    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public String getGllb() {
        return gllb;
    }

    public void setGllb(String gllb) {
        this.gllb = gllb;
    }

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getQyfzdm() {
        return qyfzdm;
    }

    public void setQyfzdm(String qyfzdm) {
        this.qyfzdm = qyfzdm;
    }

    public String getYwyxm() {
        return ywyxm;
    }

    public void setYwyxm(String ywyxm) {
        this.ywyxm = ywyxm;
    }

    public String getZjlx() {
        return zjlx;
    }

    public void setZjlx(String zjlx) {
        this.zjlx = zjlx;
    }

    public String getZjhm() {
        return zjhm;
    }

    public void setZjhm(String zjhm) {
        this.zjhm = zjhm;
    }

    public String getYwyzt() {
        return ywyzt;
    }

    public void setYwyzt(String ywyzt) {
        this.ywyzt = ywyzt;
    }

    public String getBazt() {
        return bazt;
    }

    public void setBazt(String bazt) {
        this.bazt = bazt;
    }

    public String getYjz() {
        return yjz;
    }

    public void setYjz(String yjz) {
        this.yjz = yjz;
    }

    public Integer getBacs() {
        return bacs;
    }

    public void setBacs(Integer bacs) {
        this.bacs = bacs;
    }

    public String getSqzt() {
        return sqzt;
    }

    public void setSqzt(String sqzt) {
        this.sqzt = sqzt;
    }

    public String getFxdjHit() {
        return fxdjHit;
    }

    public void setFxdjHit(String fxdjHit) {
        this.fxdjHit = fxdjHit;
    }

    public String getTjSjQ() {
        return tjSjQ;
    }

    public void setTjSjQ(String tjSjQ) {
        this.tjSjQ = tjSjQ;
    }

    public String getTjSjZ() {
        return tjSjZ;
    }

    public void setTjSjZ(String tjSjZ) {
        this.tjSjZ = tjSjZ;
    }

    public String getQxdm() {
        return qxdm;
    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    public BigDecimal getBaId() {
        return baId;
    }

    public void setBaId(BigDecimal baId) {
        this.baId = baId;
    }

    @Override
    public String toString() {
        return "YwryBadrDTO{" +
                "group='" + group + '\'' +
                ", nsrsbh='" + nsrsbh + '\'' +
                ", qymc='" + qymc + '\'' +
                ", qylx='" + qylx + '\'' +
                ", gllb='" + gllb + '\'' +
                ", swjgdm='" + swjgdm + '\'' +
                ", qyfzdm='" + qyfzdm + '\'' +
                ", ywyxm='" + ywyxm + '\'' +
                ", zjlx='" + zjlx + '\'' +
                ", zjhm='" + zjhm + '\'' +
                ", ywyzt='" + ywyzt + '\'' +
                ", bazt='" + bazt + '\'' +
                ", yjz='" + yjz + '\'' +
                ", bacs=" + bacs +
                ", sqzt='" + sqzt + '\'' +
                ", fxdjHit='" + fxdjHit + '\'' +
                ", tjSjQ='" + tjSjQ + '\'' +
                ", tjSjZ='" + tjSjZ + '\'' +
                ", qxdm='" + qxdm + '\'' +
                '}';
    }
}
