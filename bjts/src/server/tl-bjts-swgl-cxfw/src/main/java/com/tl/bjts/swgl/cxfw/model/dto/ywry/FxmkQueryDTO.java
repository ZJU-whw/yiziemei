package com.tl.bjts.swgl.cxfw.model.dto.ywry;

import com.tl.common.ext.model.BaseListDTO;

/**
 * 说明：风险名库（税务端第四个菜单）列表查询入参
 * 说明：查询范围为「本机关已备案业务员」关联的全部名库记录（含异地机关录入），按证件号码归并
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class FxmkQueryDTO extends BaseListDTO {

    /**
     * 主管退税机关代码（下拉精确匹配，前缀匹配辖区）
     */
    private String swjgdm;

    /**
     * 企业分组代码（接单分组），精确匹配 tl_bjts.gs_dj_cktmsdab.zs_swjg_dm
     * 说明：由「税务机关」下拉联动带出，选择后仅展示在该分组内有备案企业的业务员；不传表示不限分组
     */
    private String qyfzdm;

    /**
     * 企业标识，模糊匹配纳税人识别号／企业名称
     */
    private String entKey;

    /**
     * 证件号码，模糊匹配，字母不区分大小写
     */
    private String zjhm;

    /**
     * 业务员姓名，模糊匹配
     */
    private String ywyxm;

    /**
     * 当前操作员辖区代码（由业务层回填，用于「本机关已备案业务员」范围过滤）
     */
    private String qxdm;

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

    public String getEntKey() {
        return entKey;
    }

    public void setEntKey(String entKey) {
        this.entKey = entKey;
    }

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

    public String getQxdm() {
        return qxdm;
    }

    public void setQxdm(String qxdm) {
        this.qxdm = qxdm;
    }

    @Override
    public String toString() {
        return "FxmkQueryDTO{" +
                "swjgdm='" + swjgdm + '\'' +
                ", qyfzdm='" + qyfzdm + '\'' +
                ", entKey='" + entKey + '\'' +
                ", zjhm='" + zjhm + '\'' +
                ", ywyxm='" + ywyxm + '\'' +
                ", qxdm='" + qxdm + '\'' +
                '}';
    }
}
