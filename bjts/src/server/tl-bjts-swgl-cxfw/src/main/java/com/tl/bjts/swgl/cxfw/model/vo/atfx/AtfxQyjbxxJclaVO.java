package com.tl.bjts.swgl.cxfw.model.vo.atfx;

import com.tl.bjts.swgl.general.annotation.Dict;

/**
 * @author : sxf
 * @description : 案头分析-企业基本信息-稽查立案信息
 * @date : 2025/10/30 14:03
 */
public class AtfxQyjbxxJclaVO {

    /**
     * 稽查案件信息UUID
     */
    private String jcajxxuuid;

    /**
     * 登记序号
     */
    private String djxh;

    /**
     * 纳税人识别号
     */
    private String nsrsbh;

    /**
     * 纳税人名称
     */
    private String nsrmc;

    /**
     * 稽查案件编号
     */
    private String jcajbh;

    /**
     * 案件名称
     */
    private String ajmc;

    /**
     * 立案申请日期
     */
    private String lasqrq;

    /**
     * 立案日期
     */
    private String larq;

    /**
     * 结案日期
     */
    private String jarq;

    /**
     * 检查所属期间起
     */
    private String jcssqjq;

    /**
     * 检查所属期间止
     */
    private String jcssqjz;

    /**
     * 案件稽查状态代码
     */
    @Dict("jcajzt")
    private String ajjcztDm;

    /**
     * 涉嫌税收违法行为
     */
    @Dict("sswflx")
    private String sxsswfxw;

    /**
     * 选案分析及立案依据
     */
    private String xafxjlayj;


    public String getJcajxxuuid() {
        return jcajxxuuid;
    }

    public void setJcajxxuuid(String jcajxxuuid) {
        this.jcajxxuuid = jcajxxuuid;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getJcajbh() {
        return jcajbh;
    }

    public void setJcajbh(String jcajbh) {
        this.jcajbh = jcajbh;
    }

    public String getAjmc() {
        return ajmc;
    }

    public void setAjmc(String ajmc) {
        this.ajmc = ajmc;
    }

    public String getLasqrq() {
        return lasqrq;
    }

    public void setLasqrq(String lasqrq) {
        this.lasqrq = lasqrq;
    }

    public String getLarq() {
        return larq;
    }

    public void setLarq(String larq) {
        this.larq = larq;
    }

    public String getJarq() {
        return jarq;
    }

    public void setJarq(String jarq) {
        this.jarq = jarq;
    }

    public String getJcssqjq() {
        return jcssqjq;
    }

    public void setJcssqjq(String jcssqjq) {
        this.jcssqjq = jcssqjq;
    }

    public String getJcssqjz() {
        return jcssqjz;
    }

    public void setJcssqjz(String jcssqjz) {
        this.jcssqjz = jcssqjz;
    }

    public String getAjjcztDm() {
        return ajjcztDm;
    }

    public void setAjjcztDm(String ajjcztDm) {
        this.ajjcztDm = ajjcztDm;
    }

    public String getSxsswfxw() {
        return sxsswfxw;
    }

    public void setSxsswfxw(String sxsswfxw) {
        this.sxsswfxw = sxsswfxw;
    }

    public String getXafxjlayj() {
        return xafxjlayj;
    }

    public void setXafxjlayj(String xafxjlayj) {
        this.xafxjlayj = xafxjlayj;
    }


    @Override
    public String toString() {
        return "AtfxQyjbxxJclaVO{" +
                "jcajxxuuid='" + jcajxxuuid + '\'' +
                ", djxh='" + djxh + '\'' +
                ", nsrsbh='" + nsrsbh + '\'' +
                ", nsrmc='" + nsrmc + '\'' +
                ", jcajbh='" + jcajbh + '\'' +
                ", ajmc='" + ajmc + '\'' +
                ", lasqrq='" + lasqrq + '\'' +
                ", larq='" + larq + '\'' +
                ", jarq='" + jarq + '\'' +
                ", jcssqjq='" + jcssqjq + '\'' +
                ", jcssqjz='" + jcssqjz + '\'' +
                ", ajjcztDm='" + ajjcztDm + '\'' +
                ", sxsswfxw='" + sxsswfxw + '\'' +
                ", xafxjlayj='" + xafxjlayj + '\'' +
                '}';
    }
}
