package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.bjts.swgl.general.annotation.Dict;

/**
 * @author : sxf
 * @description : 案头分析-企业基本信息-三员关联信息
 * @date : 2025/10/30 13:56
 */
public class AtfxQyjbxxSyglVO {

    /**
     * 登记序号
     */
    private String djxh;

    /**
     * 关联人员代码（1法人关联企业2财务负责人关联企业3股东关联企业）
     */
    private String glryDm;

    /**
     * 关联企业纳税人识别号
     */
    private String glqyNsrsbh;

    /**
     * 关联企业社会信用代码
     */
    private String glqyShxydm;

    /**
     * 关联企业纳税人名称
     */
    private String glqyNsrmc;

    /**
     * 关联企业登记机关代码
     */
    private String glqyDjjgDm;

    /**
     * 关联企业登记日期
     */
    private String glqyDjrq;

    /**
     * 关联企业一般纳税人认定日期
     */
    private String glqyYbnsrrdrq;

    /**
     * 关联企业备案日期
     */
    private String glqyBarq;

    /**
     * 关联企业纳税人状态代码
     */
    @Dict("nsrzt")
    private String glqyNsrztDm;

    /**
     * 关联企业备案撤回日期
     */
    private String glqyBachrq;

    /**
     * 关联企业注销日期
     */
    private String glqyZxrq;

    /**
     * 关联类型代码（1关联企业法人2关联企业财务负责人3股东）
     */
    private String gllxDm;

    /**
     * 关联企业分类管理等级
     */
    private String glqyFlgldj;


    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getGlryDm() {
        return glryDm;
    }

    public void setGlryDm(String glryDm) {
        this.glryDm = glryDm;
    }

    public String getGlqyNsrsbh() {
        return glqyNsrsbh;
    }

    public void setGlqyNsrsbh(String glqyNsrsbh) {
        this.glqyNsrsbh = glqyNsrsbh;
    }

    public String getGlqyShxydm() {
        return glqyShxydm;
    }

    public void setGlqyShxydm(String glqyShxydm) {
        this.glqyShxydm = glqyShxydm;
    }

    public String getGlqyNsrmc() {
        return glqyNsrmc;
    }

    public void setGlqyNsrmc(String glqyNsrmc) {
        this.glqyNsrmc = glqyNsrmc;
    }

    public String getGlqyDjjgDm() {
        return glqyDjjgDm;
    }

    public void setGlqyDjjgDm(String glqyDjjgDm) {
        this.glqyDjjgDm = glqyDjjgDm;
    }

    public String getGlqyDjrq() {
        return glqyDjrq;
    }

    public void setGlqyDjrq(String glqyDjrq) {
        this.glqyDjrq = glqyDjrq;
    }

    public String getGlqyYbnsrrdrq() {
        return glqyYbnsrrdrq;
    }

    public void setGlqyYbnsrrdrq(String glqyYbnsrrdrq) {
        this.glqyYbnsrrdrq = glqyYbnsrrdrq;
    }

    public String getGlqyBarq() {
        return glqyBarq;
    }

    public void setGlqyBarq(String glqyBarq) {
        this.glqyBarq = glqyBarq;
    }

    public String getGlqyNsrztDm() {
        return glqyNsrztDm;
    }

    public void setGlqyNsrztDm(String glqyNsrztDm) {
        this.glqyNsrztDm = glqyNsrztDm;
    }

    public String getGlqyBachrq() {
        return glqyBachrq;
    }

    public void setGlqyBachrq(String glqyBachrq) {
        this.glqyBachrq = glqyBachrq;
    }

    public String getGlqyZxrq() {
        return glqyZxrq;
    }

    public void setGlqyZxrq(String glqyZxrq) {
        this.glqyZxrq = glqyZxrq;
    }

    public String getGllxDm() {
        return gllxDm;
    }

    public void setGllxDm(String gllxDm) {
        this.gllxDm = gllxDm;
    }

    public String getGlqyFlgldj() {
        return glqyFlgldj;
    }

    public void setGlqyFlgldj(String glqyFlgldj) {
        this.glqyFlgldj = glqyFlgldj;
    }


    @Override
    public String toString() {
        return "AtfxQyjbxxSyglVO{" +
                "djxh='" + djxh + '\'' +
                ", glryDm='" + glryDm + '\'' +
                ", glqyNsrsbh='" + glqyNsrsbh + '\'' +
                ", glqyShxydm='" + glqyShxydm + '\'' +
                ", glqyNsrmc='" + glqyNsrmc + '\'' +
                ", glqyDjjgDm='" + glqyDjjgDm + '\'' +
                ", glqyDjrq='" + glqyDjrq + '\'' +
                ", glqyYbnsrrdrq='" + glqyYbnsrrdrq + '\'' +
                ", glqyBarq='" + glqyBarq + '\'' +
                ", glqyNsrztDm='" + glqyNsrztDm + '\'' +
                ", glqyBachrq='" + glqyBachrq + '\'' +
                ", glqyZxrq='" + glqyZxrq + '\'' +
                ", gllxDm='" + gllxDm + '\'' +
                ", glqyFlgldj='" + glqyFlgldj + '\'' +
                '}';
    }
}
