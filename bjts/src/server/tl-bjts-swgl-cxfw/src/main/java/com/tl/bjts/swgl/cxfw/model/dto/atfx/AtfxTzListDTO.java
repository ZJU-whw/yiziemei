package com.tl.bjts.swgl.cxfw.model.dto.atfx;

import com.tl.common.ext.model.BaseListDTO;

/**
 * @author : sxf
 * @description : 案头分析台账列表查询dto
 * @date : 2025/10/28 11:19
 */
public class AtfxTzListDTO extends BaseListDTO {

    /**
     * 税务机关代码
     */
    private String czrySwjgDm;

    /**
     * 税务机关代码like,去除00后
     */
    private String czrySwjgDmLike;

    /**
     * 纳税人识别号
     */
    private String nsrsbh;

    /**
     * 纳税人名称
     */
    private String nsrmc;

    /**
     * 退(免)税计算方法代码（下拉，空=所有；1=免抵退/生产，2=免退税/外贸）
     */
    private String ckhwtmsjsffDm;

    /**
     * 台账状态（下拉，空=所有；值见 AtfxGlsjDataTzTzztEnum）
     */
    private String tzzt;

    /**
     * 税务人员名称（输入框，匹配 申请人/共同分析人员/审批人 之一）
     */
    private String swryMc;

    public String getNsrsbh() {
        return this.nsrsbh;

    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getNsrmc() {
        return this.nsrmc;

    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getCzrySwjgDm() {
        return czrySwjgDm;
    }

    public void setCzrySwjgDm(String czrySwjgDm) {
        this.czrySwjgDm = czrySwjgDm;
    }

    public String getCzrySwjgDmLike() {
        return czrySwjgDmLike;
    }

    public void setCzrySwjgDmLike(String czrySwjgDmLike) {
        this.czrySwjgDmLike = czrySwjgDmLike;
    }

    public String getCkhwtmsjsffDm() {
        return ckhwtmsjsffDm;
    }

    public void setCkhwtmsjsffDm(String ckhwtmsjsffDm) {
        this.ckhwtmsjsffDm = ckhwtmsjsffDm;
    }

    public String getTzzt() {
        return tzzt;
    }

    public void setTzzt(String tzzt) {
        this.tzzt = tzzt;
    }

    public String getSwryMc() {
        return swryMc;
    }

    public void setSwryMc(String swryMc) {
        this.swryMc = swryMc;
    }
}
