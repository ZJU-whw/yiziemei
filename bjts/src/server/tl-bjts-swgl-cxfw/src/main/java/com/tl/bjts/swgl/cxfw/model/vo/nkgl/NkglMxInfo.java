package com.tl.bjts.swgl.cxfw.model.vo.nkgl;

import java.util.Date;

/**
 * @Author whg
 * @create 2024/4/2 10:27
 * @description：
 */
public class NkglMxInfo {

    /**
     * 税务机关代码
     */
    private String swjgDm;

    /**
     * 纳税人识别号
     */
    private String nsrsbh;

    /**
     * 内控指标编号
     */
    private String nkzbbh;

    /**
     * 内控指标类别
     */
    private String nkzblb;

    /**
     * 内控指标名称
     */
    private String nkzbmc;

    /**
     * 创建时间
     */
    private Date crtime;

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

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

    public Date getCrtime() {
        return crtime;
    }

    public void setCrtime(Date crtime) {
        this.crtime = crtime;
    }
}
