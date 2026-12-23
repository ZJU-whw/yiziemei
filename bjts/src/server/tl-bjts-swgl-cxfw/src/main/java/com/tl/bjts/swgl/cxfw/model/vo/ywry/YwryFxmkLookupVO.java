package com.tl.bjts.swgl.cxfw.model.vo.ywry;

import com.tl.bjts.swgl.general.annotation.Dict;

/**
 * 说明：风险名库录入弹窗「按证件号码带出」VO（一行一企业）
 * 说明：返回该证件号码在本机关辖区的全部已备案企业清单，录入时须从中选定单一企业；空列表表示不可录入
 * 说明：主管退税机关落库取录入人所属机关，与此处备案机关不同，故不返回 swjgdm
 * 作者：Mamf
 * 日期：2026-11-12
 */
public class YwryFxmkLookupVO {

    /**
     * 证件号码
     */
    private String zjhm;

    /**
     * 业务员姓名（备案库带出）
     */
    private String ywyxm;

    /**
     * 证件类型（字典 YWY_ZJLX，备案库带出）
     */
    @Dict("YWY_ZJLX")
    private String zjlx;

    /**
     * 备案企业纳税人识别号（落 BAQYBS）
     */
    private String nsrsbh;

    /**
     * 备案企业名称（落 NSRMC，冗余展示）
     */
    private String qymc;

    /**
     * 企业关联类型（字典 YWY_QYGLLX：1三员关联 2一般关联，取自该户备案记录）
     */
    @Dict("YWY_QYGLLX")
    private String qygllx;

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

    public String getZjlx() {
        return zjlx;
    }

    public void setZjlx(String zjlx) {
        this.zjlx = zjlx;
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

    public String getQygllx() {
        return qygllx;
    }

    public void setQygllx(String qygllx) {
        this.qygllx = qygllx;
    }
}
